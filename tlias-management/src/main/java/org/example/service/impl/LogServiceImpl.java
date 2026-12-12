package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.LogMapper;
import org.example.pojo.Emp;
import org.example.pojo.OperateLog;
import org.example.pojo.PageResult;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {
    @Autowired
    private LogMapper logMapper;
    @Override
    public PageResult<OperateLog> page(Integer page, Integer pageSize) {
        //仅仅对其后的第一个查询生效
        PageHelper.startPage(page, pageSize);
        List<OperateLog> operateLogList = logMapper.list(page,pageSize);
        Page<OperateLog> p = (Page<OperateLog>)operateLogList;
        return new PageResult<OperateLog>(p.getTotal(), p.getResult());
    }
}
