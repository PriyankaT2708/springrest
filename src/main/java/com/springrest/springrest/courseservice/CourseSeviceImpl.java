package com.springrest.springrest.courseservice;

import com.springrest.springrest.entities.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseSeviceImpl implements  CourseService{
  List<Course> list;
  public CourseSeviceImpl()
  {
      list= new ArrayList<>();
      list.add(new Course(145,"java", "basic of java contains "));
      list.add(new Course(146,"python", "basic of python contains "));
  }
    @Override
    public List<Course> getCourses() {
        return List.of();
    }
}
