package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public student createstudent(student studentReq){
        studentReq.setDeleted(false);
       student studentRes = studentRepository.save(studentReq);
           return studentRes;
    }
    public student getstudent(Long id){
       Optional<student> studentRes =  studentRepository.findByIdAndDeletedIsFalse(id);

       if(studentRes.isPresent()){
           return studentRes.get();
       }
       return null;
    }

    // findbyidanddeletdfalse

    public List<student> getAllstudent(){
      List<student>  studentList =  studentRepository.findByDeletedIsFalse();

      return studentList;
    }

    public student updatestudent(Long id , student studentReq){
        Optional<student> existingstudent =  studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingstudent.isEmpty()){
            return null;
        }
        student studentToSave = existingstudent.get();
           studentToSave.setName(studentReq.getName());
           studentToSave.setRollno(studentReq.getRollno());
           studentToSave.setAge(studentReq.getAge());
            studentToSave.setDeleted(false);

          return studentRepository.save(studentToSave);
    }

    public Boolean deletestudent(Long id) {
         Boolean isstudent = studentRepository.existsById(id);

         if(!isstudent){
             return false;
         }
         studentRepository.deleteById(id);
         return true;
    }
    public Boolean deleteStudentSoftly(Long id){
       // get
        // delete = 1
        // save
        Optional<student> existingstudent  =
                studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingstudent.isEmpty()){
            return false;
        }
       student studentToSave = existingstudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }
}


// business
// store to db
// 1. End point listen (/app/students post)

// 2.  Business logic

// 3. Interact with db

// 4. response back to client(postman)


// postman -> studentService -> db

// postman -> studentController(http req) ->student service  ->
// student repository
// (controller service repository
// Poso class