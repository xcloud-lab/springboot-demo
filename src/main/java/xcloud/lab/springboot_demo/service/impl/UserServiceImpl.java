package xcloud.lab.springboot_demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import xcloud.lab.springboot_demo.dao.UserMapper;
import xcloud.lab.springboot_demo.model.entity.UserEntity;
import xcloud.lab.springboot_demo.service.UserService;

public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {
}
