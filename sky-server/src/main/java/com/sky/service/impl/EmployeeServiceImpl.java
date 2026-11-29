package com.sky.service.impl;

import com.sky.dto.EmployeeLoginDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.BaseException;
import com.sky.mapper.EmployeeMapper;
import com.sky.result.ResultCode;
import com.sky.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Override
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        Employee employee = employeeMapper.getByUsername(username);
        if (employee == null) {
            throw new BaseException("账号不存在");
        }

        // 密码对比
        // TODO 后期需要进行md5加密, 然后再进行对比
        if (!employee.getPassword().equals(password)) {
            throw new BaseException("账号或密码错误");
        }

        if (employee.getStatus() == 0) {
            throw new BaseException("账号被锁定");
        }

        return employee;
    }
}
