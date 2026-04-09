package com.sqs.springboot.controller;

import com.sqs.springboot.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Cookie;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Spring 通过 @Controller 来指定该类就是控制器
@Controller
//@Controller 对控制层类进行标注，职责是使控制层可以处理 HTTP 请求，简单可以理解为，使控制层能接受请求，处理请求并响应。
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    //Spring 通过 @RequestMapping 来指定访问控制器方法来转向页面
    //@RequestMapping 对控制层类的方法进行标注，职责是标明方法对应的 HTTP 请求路由的关系映射。
    //参数 value 主要请求映射地址，可接受多个地址。
    //参数 method 标注 HTTP 方法,默认是 GET HTTP 方法
    @RequestMapping(value = "/api/hello", method = RequestMethod.GET)
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response){
        StringBuffer url=request.getRequestURL();
        Map parameter=request.getParameterMap();
        Cookie[] cookies=request.getCookies();
        HttpSession hs=request.getSession();
        String path=request.getContextPath();
        ModelAndView mv = new ModelAndView("hello");
        mv.addObject("Message", "Hello Spring Maven!");
        return mv;
    }

    @RequestMapping(value = "/api/queryUser", method = RequestMethod.GET)
    public String queryUser(Model model) {
        return "queryUser";
    }

    @RequestMapping(value = "/api/userList", method = RequestMethod.GET)
    public String userList(Model model) {
        List userList = userService.queryUserList();
        model.addAttribute("UserList",userList);
        return "userList";
    }

    @RequestMapping(value = "/api/userList1", method = RequestMethod.GET)
    @ResponseBody
    public List userList1(Model model) {
        List userList = userService.queryUserList();
        return userList;
    }

    @RequestMapping(value = "/api/addUserPre", method = RequestMethod.GET)
    public String addUserPre(Model model) {
        return "addUserPre";
    }

    @RequestMapping(value = "/api/addUserResult", method = RequestMethod.POST)
    public String addUserResult(Model model,
           @RequestParam("UserSeq") Long UserSeq,@RequestParam("Name") String Name,
           @RequestParam("IdNo") String IdNo,@RequestParam("IdType") String IdType,
           @RequestParam("Mobile") String Mobile,@RequestParam("State") String State) {
        Map map=new HashMap();
        map.put("UserSeq",UserSeq);
        map.put("Name",Name);
        map.put("IdNo",IdNo);
        map.put("IdType",IdType);
        map.put("Mobile",Mobile);
        map.put("State",State);
        map.put("State",State);
        userService.insertUser(map);
        model.addAllAttributes(map);
        return "addUserResult";
    }

    @RequestMapping(value = "/api/addUserResult1", method = RequestMethod.POST)
    public String addUserResult1(Model model,@RequestBody Map map) {
        userService.insertUser(map);
        model.addAllAttributes(map);
        return "addUserResult";
    }
}
