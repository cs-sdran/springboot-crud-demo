package com.example.crud.service.Impl;

import com.example.crud.dto.UserAddDTO;
import com.example.crud.dto.UserUpdateDTO;
import com.example.crud.entity.User;
import com.example.crud.mapper.UserMapper;
import com.example.crud.result.PageResult;
import com.example.crud.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User getById(long id) {
        return userMapper.getById(id);
    }

    @Override
    public void add(UserAddDTO userAddDTO) {  //新增用户
        User user=new User();
        BeanUtils.copyProperties(userAddDTO,user);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
    }

    @Override
    public List<User> list() {
        return userMapper.list();

    }

    @Override
    public void update(long id, UserUpdateDTO userUpdateDTO) {

        User user = new User();
        BeanUtils.copyProperties(userUpdateDTO,user);
        user.setId(id);

        user.setUpdateTime(LocalDateTime.now());
        userMapper.update(user);
    }

    @Override
    public int deleteById(long id) {
        return userMapper.deleteById(id);
    }

    @Override
    public PageResult<User> page(Integer page, Integer pageSize) {
        PageHelper.startPage(page,pageSize);
        List<User> list = userMapper.list();
        PageInfo<User> pageInfo= new PageInfo<User>(list);

        return new PageResult<>(pageInfo.getTotal(),pageInfo.getList());
    }
}
