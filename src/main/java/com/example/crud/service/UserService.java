package com.example.crud.service;

import com.example.crud.dto.UserAddDTO;
import com.example.crud.dto.UserPageQueryDTO;
import com.example.crud.dto.UserUpdateDTO;
import com.example.crud.entity.User;
import com.example.crud.result.PageResult;

import java.util.List;

public interface UserService {

    User getById(long id);

    //增加用户
    void add(UserAddDTO userAddDTO);

    //返回所有用户
    List<User> list();

    //修改用户
    void update(long id,UserUpdateDTO userUpdateDTO);

    //根据id删除用户
    int deleteById(long id);

    //普通分页查询
  /*  PageResult<User> page(Integer page,Integer pageSize);*/

    //条件分页查询
    PageResult<User> page(UserPageQueryDTO pageQueryDTO);
}
