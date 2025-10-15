package com.example.testcalculator.controller;




import com.example.testcalculator.service.ServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculator")
public class Controller {
    private final ServiceImpl serviceimpl;

    public Controller(ServiceImpl serviceimpl) {
        this.serviceimpl = serviceimpl;
    }


    @GetMapping()
    public String hello() {
        return serviceimpl.hello();
    }

    @GetMapping(path = "/plus")
    public int plus(@RequestParam(required = false) int num1,
                    @RequestParam(required = false) int num2) {
        return serviceimpl.plus(num1, num2);
    }

    @GetMapping(path = "/minus")
    public int minus(@RequestParam(required = false) int num1,
                     @RequestParam(required = false) int num2) {
        return serviceimpl.minus(num1, num2);
    }

    @GetMapping(path = "/multiply")
    public int multiply(@RequestParam(required = false) int num1,
                        @RequestParam(required = false) int num2) {
        return serviceimpl.multiply(num1, num2);
    }

    @GetMapping(path = "/divide")
    public int divide(@RequestParam(required = false) int num1,
                      @RequestParam(required = false) int num2) {
        return serviceimpl.divide(num1, num2);
    }

}
