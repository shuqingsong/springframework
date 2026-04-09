package com.sqs.controller;

import com.sqs.entity.User;
import com.sqs.entity.UserList;
import com.sqs.entity.UserMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

//@RestController=@Controller+@ResponseBody
//@ResponseBody不会进行视图解析，直接将结果返回，如果不加该注解(@ResponseBody)会去找1.jsp这个视图
@RestController
@RequestMapping("/data")
public class DataBindController {

    @RequestMapping("/baseType")
    public String baseType(int id){
        return id + "";
    }

    @RequestMapping("/packageType")
    public String packageType(@RequestParam(value = "num",defaultValue = "0") Integer id){
        return id + "";
    }

    @RequestMapping("/arr")
    public String arr(String[] name){
        return Arrays.toString(name);
    }

    @RequestMapping("/list")
    public String list(UserList userList){
        StringBuilder sb = new StringBuilder();
        for(User user : userList.getUserList())
            sb.append(user).append(",");
        return sb.toString();
    }

    @RequestMapping("/map")
    public String map(UserMap userMap){
        StringBuilder sb = new StringBuilder();
        for(String key : userMap.getUserMap().keySet()){
            sb.append(userMap.getUserMap().get(key)).append(",");
        }
        return sb.toString();
    }

    @RequestMapping("/json")
    public User json(@RequestBody User user){
        user.setId(24);
        user.setName("2020GetGoodOffer");
        return user;
    }

}


