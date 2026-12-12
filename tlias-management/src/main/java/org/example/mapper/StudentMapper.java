package org.example.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.pojo.Student;
import org.example.pojo.StudentQueryParam;

import java.util.List;
import java.util.Map;


public interface StudentMapper {
    //查询班级是否有学生
    @Select("SELECT COUNT(*) FROM student WHERE clazz_id = #{clazzId}")
    Long countByClazzId(Integer clazzId);

    List<Student> list(StudentQueryParam studentQueryParam);

    @Insert("INSERT INTO student (name,no,gender,phone,degree,clazz_id,id_card,is_college,address,graduation_date) "+
            "VALUES (#{name}, #{no}, #{gender}, #{phone}, #{degree}, #{clazzId}, #{idCard}, #{isCollege}, #{address}, #{graduationDate})")
    void add(Student student);

    @Select("select * from student where id = #{id}")
    Student selectById(Integer id);

    void update(Student student);

    void deleteBatch(List<Integer> ids);

    List<Map<String, Object>> countStudentData();

    List<Map<String, Object>> countStudentDegree();
}
