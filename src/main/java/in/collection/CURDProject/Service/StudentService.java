package in.collection.CURDProject.Service;

import in.collection.CURDProject.Entity.Student;
import in.collection.CURDProject.Repository.StudentRepository;
import org.springframework.stereotype.Service;


@Service
public class StudentService {

        private StudentRepository studentRepository;

        public StudentService(StudentRepository studentRepository)
        {
            this.studentRepository = studentRepository;
        }
        public Student createStudent(Student studentReq)
        {
            Student studentReqs = studentRepository.saveStudent(studentReq);
            return studentReqs;
        }
}
