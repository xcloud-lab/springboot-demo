package xcloud.lab.springboot_demo.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import xcloud.lab.springboot_demo.model.entity.UserEntity;

@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {
}
