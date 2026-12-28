package com.ydj.web.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ydj.web.model.entity.Generator;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 *
 */
public interface GeneratorMapper extends BaseMapper<Generator> {

    @Select("SELECT id, distPath FROM generator WHERE isDelete = 1")
    List<Generator> listDeletedGenerator();

}




