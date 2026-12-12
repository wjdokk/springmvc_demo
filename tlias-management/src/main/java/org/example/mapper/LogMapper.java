package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.OperateLog;

import java.util.List;


public interface LogMapper {
    List<OperateLog> list(Integer page,Integer pageSize);
}
