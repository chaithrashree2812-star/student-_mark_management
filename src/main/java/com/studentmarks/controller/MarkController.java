package com.studentmarks.controller;

import com.studentmarks.dto.StudentMarkDTO;
import com.studentmarks.service.MarkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/marks")
@CrossOrigin
public class MarkController {
    private final MarkService service;
    public MarkController(MarkService service){this.service=service;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public StudentMarkDTO add(@Valid @RequestBody StudentMarkDTO dto){return service.add(dto);}
    @GetMapping public List<StudentMarkDTO> getAll(){return service.getAll();}
    @GetMapping("/{studentId}") public StudentMarkDTO getById(@PathVariable Integer studentId){return service.getById(studentId);}
    @PutMapping("/{studentId}") public StudentMarkDTO update(@PathVariable Integer studentId,@Valid @RequestBody StudentMarkDTO dto){return service.update(studentId,dto);}
    @DeleteMapping("/{studentId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Integer studentId){service.delete(studentId);}
    @GetMapping("/reports/threshold") public List<StudentMarkDTO> threshold(@RequestParam Integer minMarks){return service.findByMinimumMarks(minMarks);}
    @GetMapping("/reports/subject") public List<StudentMarkDTO> subject(@RequestParam String subject){return service.findBySubject(subject);}
    @GetMapping("/reports/top") public List<StudentMarkDTO> top(@RequestParam(defaultValue="3") Integer limit){return service.getTopScorers(limit);}
}
