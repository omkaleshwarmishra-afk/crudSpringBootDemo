package in.strikes.crudSpringBootDemo.controller;

import in.strikes.crudSpringBootDemo.entity.student;
import in.strikes.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // createStudent
    @PostMapping("/create")
    public ResponseEntity<student> createstudent(@RequestBody student s1) {

        student createdstudent = studentService.createstudent(s1);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdstudent);
    }

        // read one student
    @GetMapping("/get/{id}")
    public ResponseEntity<student>  getstudent(@PathVariable Long id){
      student  studentRes =  studentService.getstudent(id);

      if(studentRes == null){
          return ResponseEntity.notFound().build();
      }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentRes);

    }

    @GetMapping("/getAll")
    public ResponseEntity<List<student>>  getAllstudent(){
        List<student>  studentList =  studentService.getAllstudent();

        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentList);

    }
        // update student
        @PutMapping("/update/{id}")
        public ResponseEntity<student>  updatestudent(@PathVariable Long id , @RequestBody student studentReq){
            student  studentRes =  studentService.updatestudent(id , studentReq);

            if(studentRes == null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(studentRes);

        }
        // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletestudent(@PathVariable Long id){
        Boolean isDeleted =  studentService.deletestudent(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("record deleted");

    }
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudentSoftly(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("record deleted");

    }
}

// Create --> Post --> /api/students
//Read one --> Get --> /api/students/{id}
// Read All --> Get --> /api/students
//Update --> put --> /api/students/{id}
// Delete --> Delete --> /api/students/{id}
// patch --> soft delete --> /api/students/delete-soft
// responseEntity<Student>
//  responseEntity.status(201).body(createdstudent);
// status(HttpStatus.CREATED)