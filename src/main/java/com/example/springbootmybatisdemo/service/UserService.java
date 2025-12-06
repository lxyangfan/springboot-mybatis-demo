package com.example.springbootmybatisdemo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springbootmybatisdemo.dto.UserDTO;
import com.example.springbootmybatisdemo.entity.User;

import java.util.List;

public interface UserService extends IService<User> {

    IPage<User> getUserPage(Page<User> page, String username);

    User getUserByUsername(String username);


    void upsertUserV1(List<UserDTO> userList);
}