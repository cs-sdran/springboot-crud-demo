package com.example.crud.mapper;


import com.example.crud.dto.UserPageQueryDTO;
import com.example.crud.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("select id, name, age, gender, phone, create_time, update_time from user where id=#{id}")
    User getById(long id);

    @Insert("insert into user (name,age,gender,phone,create_time,update_time) values (#{name}, #{age}, #{gender}, #{phone}, #{createTime}, #{updateTime})")
    void insert(User user);

    @Select("select id,name,age,gender,phone,create_time,update_time from user order by id desc ")
    List<User> list();

    @Update("update user set name=#{name},age=#{age},gender = #{gender}, phone = #{phone}, update_time = #{updateTime} where id = #{id}")
    void update(User user);

    @Delete("delete from user where id=#{id}")
    int deleteById(long id);

    List<User> pageQuery(UserPageQueryDTO pageQueryDTO);
}
