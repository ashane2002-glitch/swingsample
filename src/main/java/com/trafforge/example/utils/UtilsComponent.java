package com.trafforge.example.utils;

import com.trafforge.example.exception.FieldNotFoundException;
import com.trafforge.example.exception.NoFieldsToUpdateException;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component
public class UtilsComponent implements Utils {

    public  <T> Map<String, String>  checkIfParametersAreDif(T obj, T objRecord, List<String> fieldsToCompare) throws IllegalAccessException {

        Map<String, String> differences = new HashMap<>();

        if (obj == null || objRecord == null) {
            differences.put("null_check", "One or both objects are null");
            return differences;
        }

//        if (!obj1.getClass().equals(obj2.getClass())) {
//            differences.put("type_mismatch", "Objects are of different types");
//            return differences;
//        }

        Class<?> clazz = obj.getClass();

        for (String fieldName : fieldsToCompare) {
            try {
                //Field field = clazz.getDeclaredField(fieldName) this didnt work after inheritance;
                Field field =  getFieldIncludingInherited(clazz,fieldName );
                Field fieldR = objRecord.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                fieldR.setAccessible(true);
                Object value1 = field.get(obj);
                Object value2 = fieldR.get(objRecord);

                if (!Objects.equals(value1, value2)) {
                    differences.put(fieldName, "Different values: " + value1 + " vs " + value2);
                }

            } catch (NoSuchFieldException e) {
                throw new FieldNotFoundException("Field not found on class " + clazz.getSimpleName());
                //differences.put(fieldName, "Field not found on class " + clazz.getSimpleName());
            }
        }

        if(differences.isEmpty()){
            throw new NoFieldsToUpdateException("No fields to update");
        }
        return differences;
    }

    private static Field getFieldIncludingInherited(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> currentClass = clazz;
        while (currentClass != null) {
            try {
                return currentClass.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                // Field not found in the current class, try its superclass
                currentClass = currentClass.getSuperclass();
            }
        }
        throw new NoSuchFieldException("Field " + fieldName + " not found in class " + clazz.getName() + " or its superclasses.");
    }
}
