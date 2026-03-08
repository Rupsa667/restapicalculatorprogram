package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CalculatorController {

    @GetMapping("/")
    public String dashboard() {
        return "SIMPLE CALCULATOR DASHBOARD";
    }

    @GetMapping("/calculate/{no1}/{op}/{no2}")
    public Object calculate(@PathVariable double no1,@PathVariable String op, @PathVariable double no2) {
        double result = 0;
        switch (op) {
            case "sum"-> result = no1 + no2;
            case "sub"-> result = no1 - no2;
            case "multi"-> result = no1 * no2;
            case "div" -> {
                if(no2 == 0)
                    return "Cannot divide by zero";
                result = no1 / no2;
            }
            default -> { return "Invalid operator"; }
        }
        return specialCheck(no1,no2,result);
    }
    //SPECIAL METHOD
    public Object specialCheck(double a,double b,double sum) {
        if(sum>100){
            Double[] ar = {a,b,sum};
            return ar;
        }
        return "Result : "+sum;
    }
}
