package com.studentmarks.service;

import com.studentmarks.dto.StudentMarkDTO;
import java.util.List;

public interface MarkService {
    StudentMarkDTO add(StudentMarkDTO dto);
    List<StudentMarkDTO> getAll();
    StudentMarkDTO getById(Integer id);
    StudentMarkDTO update(Integer id, StudentMarkDTO dto);
    void delete(Integer id);
    List<StudentMarkDTO> findByMinimumMarks(Integer minMarks);
    List<StudentMarkDTO> findBySubject(String subject);
    List<StudentMarkDTO> getTopScorers(Integer limit);
}
