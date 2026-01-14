package com.sample.springbootdemo.model;

public class StudentModel {
    private Integer studentId;
    private String studentName;
    private Integer studentAge;
    private String studentPlace;

    public StudentModel() {

    }

    public StudentModel(Integer studentId, String studentName, Integer studentAge, String studentPlace) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.studentPlace = studentPlace;
    }

    @Override
    public String toString() {
        return "StudentModel{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", studentAge=" + studentAge +
                ", studentPlace='" + studentPlace + '\'' +
                '}';
    }
}
