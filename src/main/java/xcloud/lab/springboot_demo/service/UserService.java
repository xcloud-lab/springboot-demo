package xcloud.lab.springboot_demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import xcloud.lab.springboot_demo.model.entity.UserEntity;

public interface UserService extends IService<UserEntity> {
    /**
     * 业务需求：把 id1 的年龄 +1、id2 的年龄 -1（要求两步要么都成功、要么都失败）
     */
    boolean exchangeAge(Long id1, Long id2);
}
