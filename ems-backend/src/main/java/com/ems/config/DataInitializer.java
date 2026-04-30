package com.ems.config;

import com.ems.entity.Role;
import com.ems.entity.User;
import com.ems.service.RoleService;
import com.ems.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        initRoles();
        initAdminUser();
    }

    private void initRoles() {
        if (roleService.count() == 0) {
            Role superAdmin = new Role();
            superAdmin.setRoleName("超级管理员");
            superAdmin.setRoleCode("SUPER_ADMIN");
            superAdmin.setDescription("系统最高权限管理员");
            superAdmin.setStatus(1);
            roleService.save(superAdmin);

            Role admin = new Role();
            admin.setRoleName("管理员");
            admin.setRoleCode("ADMIN");
            admin.setDescription("系统管理员");
            admin.setStatus(1);
            roleService.save(admin);

            Role user = new Role();
            user.setRoleName("普通用户");
            user.setRoleCode("USER");
            user.setDescription("普通用户");
            user.setStatus(1);
            roleService.save(user);

            System.out.println("角色数据初始化完成");
        }
    }

    private void initAdminUser() {
        User admin = userService.getByUsername("admin");
        if (admin == null) {
            User user = new User();
            user.setUsername("admin");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setNickname("管理员");
            user.setPhone("13800138000");
            user.setEmail("admin@ems.com");
            user.setStatus(1);
            userService.save(user);
            System.out.println("管理员账号初始化完成 - 用户名: admin, 密码: 123456");
        }
    }
}
