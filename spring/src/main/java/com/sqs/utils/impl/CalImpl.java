package com.sqs.utils.impl;

import com.sqs.utils.Cal;
import org.springframework.stereotype.Component;

@Component
public class CalImpl implements Cal {

    @Override
    public int add(int a, int b) {
        System.out.println("add方法的参数是："+a+","+b);
        int res = a + b;
        System.out.println("add方法的结果是："+res);
        return res;
    }

    @Override
    public int sub(int a, int b) {
        System.out.println("sub方法的参数是："+a+","+b);
        int res = a - b;
        System.out.println("sub方法的结果是："+res);
        return res;
    }

    @Override
    public int mul(int a, int b) {
        System.out.println("mul方法的参数是："+a+","+b);
        int res = a * b;
        System.out.println("mul方法的结果是："+res);
        return res;
    }

    @Override
    public int div(int a, int b) {
        System.out.println("div方法的参数是："+a+","+b);
        int res = a / b;
        System.out.println("div方法的结果是："+res);
        return res;
    }

    @Override
    public int add2(int a, int b) {
        int res = a + b;
        return res;
    }

    @Override
    public int sub2(int a, int b) {
        int res = a - b;
        return res;
    }

    @Override
    public int mul2(int a, int b) {
        int res = a * b;
        return res;
    }

    @Override
    public int div2(int a, int b) {
        int res = a / b;
        return res;
    }
}
