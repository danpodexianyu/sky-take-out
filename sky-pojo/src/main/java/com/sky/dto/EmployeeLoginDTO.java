package com.sky.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class EmployeeLoginDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 7818048581325052429L;
    private String username;
    private String password;
}
