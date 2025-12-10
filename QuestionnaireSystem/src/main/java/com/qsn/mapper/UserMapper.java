package com.qsn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qsn.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {
}
