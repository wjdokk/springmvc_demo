package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.EmpExpMapper;
import org.example.mapper.EmpMapper;
import org.example.pojo.*;
import org.example.service.EmpLogService;
import org.example.service.EmpService;
import org.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExpMapper empExpMapper;

    @Autowired
    private EmpLogService empLogService;
/*    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //1. 查询总记录数
        Long total = empMapper.count();
        //2. 查询结果记录
        List<Emp> rows = empMapper.list((page-1)*pageSize, pageSize);
        return new PageResult<Emp>(total,rows);
    }*/
      @Override
      public PageResult<Emp> page(EmpQueryParam empQueryParam) {
          //仅仅对其后的第一个查询生效
          PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
          List<Emp> empList = empMapper.list(empQueryParam);
          Page<Emp> p = (Page<Emp>)empList;
          return new PageResult<Emp>(p.getTotal(), p.getResult());

      }

    @Transactional
    @Override
    public void save(Emp emp){
        try {
            //1. 保存基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);
            //2. 保存工作信息
            List<EmpExpr> exprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                exprList.forEach(expr->{
                    expr.setEmpId(emp.getId());
                });
                empExpMapper.insertBatch(exprList);
            }
        } finally {
            //3. 记录操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工："+ emp);
            empLogService.insertLog(empLog);
        }

    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {

          //1. 删除员工基本信息
        empMapper.deleteByIds(ids);
        //2. 删除员工工作信息
        empExpMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
          //1. 根据id修改员工的基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
         //2. 根据id修改员工的工作经历信息——先删除后添加
        empExpMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(expr->{
                expr.setEmpId(emp.getId());
            });
            empExpMapper.insertBatch(exprList);
        }

    }
    /**
     * 查询全部员工信息
     */
    @Override
    public List<Emp> list() {
        return empMapper.listName();
    }
    /**
     * 员工登录
     */
    @Override
    public LoginResult login(Emp emp) {
        Emp emp1 = empMapper.selectByUsernameAndPassword(emp);
        if(emp1==null)
            return null;
        log.info("登录成功：{}",emp1);
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",emp1.getId());
        claims.put("username",emp1.getUsername());
        String jwt = JwtUtils.generateJwt(claims);
        return new LoginResult(emp1.getId(), emp1.getUsername(), emp1.getName(), jwt);
    }
}
