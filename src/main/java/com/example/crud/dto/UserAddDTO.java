package com.example.crud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "新增用户请求参数")
public class UserAddDTO {

    @Schema(description = "姓名", example = "陈七")
    private String name;

    @Schema(description = "年龄", example = "23")
    private Integer age;

    @Schema(description = "性别：1男，2女", example = "1")
    private Integer gender;

    @Schema(description = "手机号", example = "13800000006")
    private String phone;
}
