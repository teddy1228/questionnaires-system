package com.qsn.controller;

import com.qsn.entity.UserEntity;
import com.qsn.entity.vo.UserLoginVo;
import com.qsn.entity.vo.UserRegisterVo;
import com.qsn.exception.QsnException;
import com.qsn.service.UserService;
import com.qsn.util.JWTUtils;
import com.qsn.util.QsnEnum;
import com.qsn.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JWTUtils jwt;

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public R login(UserLoginVo userVo) {
        // 1.Check the user's information
        UserEntity user = userService.getUserByUserNameOrNumber(userVo.getAccount());
        if (user == null)
            throw new QsnException(QsnEnum.LOGIN_USER_UNEXIST_OR_UNAUTHORIZED.getMsg());
        if (!user.getPassword().equals(userVo.getPassword()))
            throw new QsnException(QsnEnum.LOGIN_PASSWORD_ERROR.getMsg());

        // 2.Generate token
        String token = jwt.generateToken(user.getId(), user.getUsername());
        return R.ok(QsnEnum.LOGIN_SUCCESS.getMsg()).put("token", token).put("user", user.getUsername()).put("id", user.getId());
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public R register(UserRegisterVo userVo) {
        // 1.Check the user's information
        UserEntity used = userService.getUserByUserName(userVo.getUser());
        if (used != null)
            throw new QsnException(QsnEnum.REGISTER_USER_EXIST.getMsg());

        // 2.Add the user
        UserEntity user = new UserEntity();
        user.setUsername(userVo.getUser());
        user.setPassword(userVo.getPwd());
        user.setCreateTime(new Date());
        userService.addOneUser(user);
        return R.ok(QsnEnum.REGISTER_SUCCESS.getMsg());
    }

    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public R list() {
        List<UserEntity> users = userService.getUsers();
        return R.ok().put("users", users);
    }

    @RequestMapping(value = "/count", method = RequestMethod.GET)
    public R getUserCount() {
        List<UserEntity> users = userService.getUsers();
        return R.ok().put("data", users.size());
    }

}
