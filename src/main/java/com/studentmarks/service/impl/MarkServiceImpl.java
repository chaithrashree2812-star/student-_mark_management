package com.studentmarks.service.impl;

import com.studentmarks.dto.StudentMarkDTO;
import com.studentmarks.entity.StudentMark;
import com.studentmarks.exception.ResourceNotFoundException;
import com.studentmarks.repository.MarkRepository;
import com.studentmarks.service.MarkService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarkServiceImpl implements MarkService {
    private final MarkRepository repository;
    public MarkServiceImpl(MarkRepository repository){this.repository=repository;}
    private StudentMarkDTO toDto(StudentMark e){StudentMarkDTO d=new StudentMarkDTO(); d.setStudentId(e.getStudentId()); d.setStudentName(e.getStudentName()); d.setSubject(e.getSubject()); d.setMarks(e.getMarks()); d.setExamDate(e.getExamDate()); return d;}
    private StudentMark toEntity(StudentMarkDTO d){StudentMark e=new StudentMark(); e.setStudentName(d.getStudentName().trim()); e.setSubject(d.getSubject().trim()); e.setMarks(d.getMarks()); e.setExamDate(d.getExamDate()); return e;}
    private List<StudentMarkDTO> map(List<StudentMark> list){return list.stream().map(this::toDto).toList();}
    public StudentMarkDTO add(StudentMarkDTO dto){return toDto(repository.save(toEntity(dto)));}
    public List<StudentMarkDTO> getAll(){return map(repository.findAll());}
    public StudentMarkDTO getById(Integer id){return toDto(repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student mark record not found: "+id)));}
    public StudentMarkDTO update(Integer id, StudentMarkDTO dto){StudentMark e=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Student mark record not found: "+id)); e.setStudentName(dto.getStudentName().trim()); e.setSubject(dto.getSubject().trim()); e.setMarks(dto.getMarks()); e.setExamDate(dto.getExamDate()); return toDto(repository.save(e));}
    public void delete(Integer id){if(!repository.existsById(id)) throw new ResourceNotFoundException("Student mark record not found: "+id); repository.deleteById(id);}
    public List<StudentMarkDTO> findByMinimumMarks(Integer minMarks){if(minMarks<0||minMarks>100) throw new IllegalArgumentException("minMarks must be between 0 and 100"); return map(repository.findByMarksGreaterThanEqual(minMarks));}
    public List<StudentMarkDTO> findBySubject(String subject){if(subject==null||subject.isBlank()) throw new IllegalArgumentException("subject must not be blank"); return map(repository.findBySubjectIgnoreCase(subject.trim()));}
    public List<StudentMarkDTO> getTopScorers(Integer limit){if(limit==null||limit<1||limit>100) throw new IllegalArgumentException("limit must be between 1 and 100"); return map(repository.findByOrderByMarksDesc(PageRequest.of(0,limit)));}
}
