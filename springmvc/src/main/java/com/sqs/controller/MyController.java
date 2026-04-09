package com.sqs.controller;


import com.sqs.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller//控制器标识
public class MyController {

    @RequestMapping(value = "/index")//请求URL
    public String index(){
        return "index";//返回index.jsp
    }

    @RequestMapping(value = "/index1")//请求URL
    public String index(@RequestParam("str") String name){
        System.out.println(name);
        return "index";//返回index.jsp
    }

    @RequestMapping(value = "/rest/{name}")
    public String rest(@PathVariable("name") String name){
        System.out.println(name);
        return "index";
    }

    @RequestMapping(value = "/cookie")
    public String cookie(@CookieValue(value = "JSESSIONID") String id){
        System.out.println(id);
        return "index";
    }

    @RequestMapping(value = "/save",method = RequestMethod.POST)
    public String save(User user){
        System.out.println(user);
        return "redirect:/index.jsp";//使用redirect前缀重定向
    }
}
