package com.example.crud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "修改用户请求参数")
public class UserUpdateDTO {

    @Schema(description = "姓名", example = "张三修改版")
    private String name;

    @Schema(description = "年龄", example = "25")
    private Integer age;

    @Schema(description = "性别：1男，2女", example = "1")
    private Integer gender;

    @Schema(description = "手机号", example = "13900000001")
    private String phone;
}

