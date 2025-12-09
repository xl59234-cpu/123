package com.cc.dao;

import cn.hutool.core.io.IoUtil;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
@Repository
public class UserDaoImpl implements UserDao {


    @Override
    public List<String> findAll() throws Exception{
        // 加载并读取user.txt文件，获取用户数据
        InputStream in = new FileInputStream("D:\\BaiduNetdiskDownload\\user.txt");
        ArrayList<String> lines = IoUtil.readLines(in, "utf-8", new ArrayList<>());
        return lines;
    }
}
