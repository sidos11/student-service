package com.universite.student_service.service;

import com.universite.student_service.entity.Student;
import com.universite.student_service.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant introuvable : " + id));
    }

    public Student create(Student student) {
        if (repository.existsByEmail(student.getEmail()))
            throw new RuntimeException("Email deja utilise !");
        if (repository.existsByMatricule(student.getMatricule()))
            throw new RuntimeException("Matricule deja utilise !");
        return repository.save(student);
    }

    public Student update(Long id, Student data) {
        Student existing = getById(id);
        existing.setNom(data.getNom());
        existing.setPrenom(data.getPrenom());
        existing.setFiliere(data.getFiliere());
        existing.setAnnee(data.getAnnee());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id))
            throw new RuntimeException("Etudiant introuvable : " + id);
        repository.deleteById(id);
    }
}