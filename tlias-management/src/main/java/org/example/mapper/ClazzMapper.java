package org.example.mapper;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.*;
import org.example.pojo.Clazz;
import org.example.pojo.ClazzQueryParam;

import java.util.List;


public interface ClazzMapper {
   //分页查询班级
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

   //添加班级
   @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,update_time) values(#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{updateTime})")
    void insert(Clazz clazz);

    @Select("select * from clazz where id = #{id}")
    Clazz selectById(Integer id);

    void updateById(Clazz clazz);

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    @Select("select * from clazz")
    List<Clazz> selectAll();
}
