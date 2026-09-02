package xcloud.lab.springboot_demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import xcloud.lab.springboot_demo.dao.UserMapper;
import xcloud.lab.springboot_demo.model.entity.UserEntity;
import xcloud.lab.springboot_demo.service.UserService;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {
}
