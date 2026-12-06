package com.studentmarks.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentMarkDTO {
    private Integer studentId;
    @NotBlank(message="Student name is required")
    @Size(max=100, message="Student name must be at most 100 characters")
    private String studentName;
    @NotBlank(message="Subject is required")
    @Size(max=50, message="Subject must be at most 50 characters")
    private String subject;
    @NotNull(message="Marks are required")
    @Min(value=0, message="Marks cannot be less than 0")
    @Max(value=100, message="Marks cannot exceed 100")
    private Integer marks;
    @NotNull(message="Exam date is required")
    private LocalDate examDate;
    public StudentMarkDTO() {}
    public Integer getStudentId(){return studentId;} public void setStudentId(Integer v){studentId=v;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
    public String getSubject(){return subject;} public void setSubject(String v){subject=v;}
    public Integer getMarks(){return marks;} public void setMarks(Integer v){marks=v;}
    public LocalDate getExamDate(){return examDate;} public void setExamDate(LocalDate v){examDate=v;}
}
