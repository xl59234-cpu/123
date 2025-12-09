//package com.cc.controller;
//
//import cn.hutool.core.io.IoUtil;
//import com.cc.pojo.User;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.io.FileInputStream;
//import java.io.InputStream;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
//import static java.time.format.DateTimeFormatter.ofPattern;
//
//@RestController
//public class UseController {
//    @RequestMapping("/list")
//    public String list() throws Exception{
////加载并读取user.txt文件，获取用户数据
//        InputStream in=new FileInputStream("D:\\BaiduNetdiskDownload\\user.txt");
//        ArrayList<String> lines= IoUtil.readLines(in, "utf-8",new ArrayList<>());
////解析用户信息，封装user对象-》list集合
//        List<User> userList=lines.stream().map(line->{
//            String[] parts=line.split(",");
//            Integer id=Integer.parseInt(parts[0]);
//            String username=parts[1];
//            String password=parts[2];
//            String name=parts[3];
//            Integer age=Integer.parseInt( parts[4]);
//            LocalDateTime updateTime=LocalDateTime.parse(parts[5], ofPattern("yyyy-MM-dd HH:mm:ss"));
//            return userList;
//        }).collect(Collectors.toList());
//        //返回数据
//        return userList;
//    }
//}
package com.cc.controller;

import com.cc.pojo.User;
import com.cc.service.UserService;
import com.cc.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static java.time.format.DateTimeFormatter.ofPattern;
@Controller
@RestController
public class UseController {
    @Autowired
    UserService userService ;
    @RequestMapping("/list")
    public List<User> list() throws Exception{


        List<User> userList = userService.findAll();

        // 返回数据
        return userList;
    }
}