package com.qsn.service;

import com.qsn.entity.UserEntity;

import java.util.List;

public interface UserService {

    List<UserEntity> getUsers();

    UserEntity getUserByUserNameOrNumber(String account);

    UserEntity getUserByUserName(String user);

    void addOneUser(UserEntity user);
}
