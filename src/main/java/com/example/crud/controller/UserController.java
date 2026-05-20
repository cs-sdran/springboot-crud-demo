package com.example.crud.controller;

import com.example.crud.dto.UserAddDTO;
import com.example.crud.dto.UserPageQueryDTO;
import com.example.crud.dto.UserUpdateDTO;
import com.example.crud.entity.User;
import com.example.crud.result.PageResult;
import com.example.crud.result.Result;
import com.example.crud.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.InsertProvider;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "用户管理接口")
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    @Operation(summary = "根据ID查询用户")
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable long id)
    {
        User user=userService.getById(id);
        return Result.success(user);
    }

    @Operation(summary = "新增用户")
    @PutMapping
    public Result<Void> add(@RequestBody UserAddDTO userAddDTO)
    {
        userService.add(userAddDTO);
        return Result.success();
    }

    @Operation(summary = "查询所有用户")
    @GetMapping
    public Result<List<User>> list()
    {
        List<User> userList=userService.list();
        return Result.success(userList);
    }

    @Operation(summary = "根据id修改用户信息")
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable long id, @RequestBody UserUpdateDTO userUpdateDTO){
        userService.update(id,userUpdateDTO);
        return Result.success();
    }

    @Operation(summary = "根据id删除用户")
    @DeleteMapping("/{id}")
    public Result<Void> deleteById(@PathVariable long id)
    {
        int code=userService.deleteById(id);
        if(code==1)
            return Result.success();
        else
            return Result.error("用户不存在");
    }

    //普通分页查询
    /*@Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageResult<User>> page(@RequestParam(defaultValue = "1") Integer Page,
                                         @RequestParam(defaultValue = "10") Integer pageSize)
    {

        PageResult<User> pageResult=userService.page(Page,pageSize);
        return Result.success(pageResult);
    }*/

    @Operation(summary = "条件分页查询")
    @GetMapping("/page")
    public Result<PageResult<User>> page(@ParameterObject UserPageQueryDTO pageQueryDTO)
    {
        System.out.println("接收到的查询参数：" + pageQueryDTO);
        PageResult<User> pageResult=userService.page(pageQueryDTO);
        return Result.success(pageResult);
    }
}
