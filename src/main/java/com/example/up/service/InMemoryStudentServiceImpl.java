package com.example.up.service;

import com.example.up.entity.StudentEntity;
import com.example.up.model.StudentModel;
import com.example.up.repository.InMemoryStudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
public class InMemoryStudentServiceImpl implements StudentService {

    private final InMemoryStudentRepository studentRepository;

    public InMemoryStudentServiceImpl(InMemoryStudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return studentRepository.findAllStudents();
    }

    @Override
    public StudentModel findStudentById(int id) {
        return studentRepository.findStudentById(id);
    }

    @Override
    public StudentModel addStudent(StudentModel student) {
        return studentRepository.addStudent(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.updateStudent(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteStudent(id);
    }

    @Override
    public void logicalDeleteStudent(int id) {
        studentRepository.logicalDeleteStudent(id);
    }

    @Override
    public void deleteStudents(List<Integer> ids, boolean logical) {
        if (ids == null) {
            return;
        }
        for (Integer id : ids) {
            if (id == null) continue;
            if (logical) {
                studentRepository.logicalDeleteStudent(id);
            } else {
                studentRepository.deleteStudent(id);
            }
        }
    }

    @Override
    public List<StudentModel> findByFilters(String name, String lastName, String firstName, Boolean includeDeleted) {
        return studentRepository.findAllStudents().stream()
                .filter(s -> isLike(s.getName(), name))
                .filter(s -> isLike(s.getLastName(), lastName))
                .filter(s -> isLike(s.getFirstName(), firstName))
                .filter(s -> includeDeleted != null && includeDeleted ? true : !s.isDeleted())
                .collect(Collectors.toList());
    }

    private boolean isLike(String field, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }
        return field != null && field.toLowerCase().contains(filter.toLowerCase());
    }
}
