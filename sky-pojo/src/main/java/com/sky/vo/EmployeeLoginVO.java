package com.sky.vo;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class EmployeeLoginVO implements Serializable {
    private Long id;
    private String name;
    private String username;
    private String token;
}
