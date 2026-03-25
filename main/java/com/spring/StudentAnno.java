package com.spring;

import org.springframework.stereotype.Component;

@Component
public class StudentAnno {

private int studentId=102;
private String name="Althaf";
private String course="Spring";
private int year=3;

public void display(){
System.out.println(studentId+" "+name+" "+course+" "+year);
}
}
