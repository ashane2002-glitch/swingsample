package com.trafforge.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.sql.SQLOutput;

@SpringBootApplication
public class ExampleApplication {

	public static void main(String[] args) {
        var ctx = SpringApplication.run(ExampleApplication.class, args);


	}


    //binary search. this has a logarithemic runtime
    //in binary search values need to be sorted in accesinding Order
//    public static  int Index(int[] list, int targetValue ){
//        int first = 0;
//        int last = list.length-1;
//
//        while(first <= last){
//            int midpoint = (first + last)/2;
//            if(list[midpoint] == targetValue){
//                return midpoint;
//            } else if (list[midpoint] < targetValue ) {
//                first = midpoint + 1;
//            }else if (list[midpoint]>targetValue){
//                last = midpoint - 1;
//            }
//        }
//        return -1;
//    }
}
