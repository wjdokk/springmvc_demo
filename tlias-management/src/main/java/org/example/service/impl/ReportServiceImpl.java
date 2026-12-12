package org.example.service.impl;

import org.example.mapper.EmpMapper;
import org.example.mapper.StudentMapper;
import org.example.pojo.ClazzOption;
import org.example.pojo.JobOption;
import org.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    /**
     * 员工职位统计
     */
    @Override
    public JobOption getEmpJobData() {
        //1. 调用mapper接口，获取统计数据
        List<Map<String,Object>> list = empMapper.countEmpJobData();
        //2. 组装数据并返回
        List<Object> jobList =  list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList =  list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
    }

    /**
     * 班级人数统计
     */
    @Override
    public ClazzOption getStudentCountData() {
        //1. 调用mapper接口，获取统计数据
        List<Map<String,Object>> list = studentMapper.countStudentData();
        //2. 组装数据并返回
        List<Object> clazzList =  list.stream().map(dataMap -> dataMap.get("clazz")).toList();
        List<Object> dataList =  list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new ClazzOption(clazzList, dataList);
    }
    /**
     * 学员学历统计
     */
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegree();
    }
}
