package in.collection.CURDProject.Controller;

import in.collection.CURDProject.Entity.Student;
import in.collection.CURDProject.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student)
    {
        Student createdStudent = studentService.createStudent(student);
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(createdStudent);
    }
    
    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam("id") Long id)
    {
    	Student studentResp = studentService.getStudent(id);
        if(studentResp == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent()
    {
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);

    }
    @PutMapping("/update")
    public Student updateStudent(
            @RequestParam("id") long id,
            @RequestBody Student student)
    {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam("id") long id)
    {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    @PatchMapping("/delete-soft")
    public ResponseEntity<String>  deleteStudentSoftly(@RequestParam Long id)
    {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record deleted");
    }


}