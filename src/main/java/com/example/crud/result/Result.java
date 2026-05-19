package com.example.crud.result;

import lombok.Data;

@Data
public class Result <T>{
    private int code;

    private String msg;

    private T data;

    public static <T> Result<T> success(){  //无参返回
        Result<T> result =new Result<>();
        result.code=1;
        result.msg="success";

        return result;
    }

    public static <T> Result<T> success(T data) //带参返回
    {
        Result<T> result =new Result<>();
        result.code=1;
        result.msg="success";
        result.data=data;

        return result;
    }

    public static <T> Result<T> error(String msg)
    {
        Result<T> result =new Result<>();
        result.code=0;
        result.msg=msg;

        return result;
    }


}
