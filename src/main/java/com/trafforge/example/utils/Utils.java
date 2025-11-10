package com.trafforge.example.utils;

import java.util.List;
import java.util.Map;

public interface Utils {
    <T> Map<String, String> checkIfParametersAreDif(T obj1, T obj2, List<String> fieldsToCompare) throws IllegalAccessException;
}
