package com.qsn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qsn.entity.PaperModelEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ModelMapper extends BaseMapper<PaperModelEntity> {
}
