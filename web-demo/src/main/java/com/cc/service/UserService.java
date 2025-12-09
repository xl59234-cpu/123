package com.cc.service;

import com.cc.pojo.User;
import org.springframework.stereotype.Component;

import java.util.List;

public interface UserService {
    public List<User> findAll() throws  Exception;
}
