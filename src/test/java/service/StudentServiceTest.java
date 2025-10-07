package service;

import com.learning.StudentApp.model.Student;
import com.learning.StudentApp.repo.StudentRepo;
import com.learning.StudentApp.service.StudentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(value = MockitoExtension.class)
 class StudentServiceTest {

    @Mock
    StudentRepo repo;

    @InjectMocks
    StudentService service;

    @Test
    void addStudentTest(){
        Student student = new Student();
        student.setId(1);
        student.setName("kireeti");
        student.setAge(24);

        Mockito.when(service.addStudent(student)).thenReturn(student);
        Student addedStudent = service.addStudent(student);

        Assertions.assertEquals(student.getId(),addedStudent.getId());
        Assertions.assertEquals(student.getName(),addedStudent.getName());
        Assertions.assertEquals(student.getAge(),addedStudent.getAge());
    }

    @Test
    void findStudentByIdTest(){
        Student student = new Student();
        student.setId(1);
        student.setName("kireeti");
        student.setAge(24);

        Mockito.when(service.findByStudentId(1)).thenReturn(Optional.of(student));
        Optional<Student> result = service.findByStudentId(1);

        Assertions.assertEquals(student,result.get());
    }

    @Test
    void getStudentsTest(){
        Student student1 = new Student();
        student1.setId(1);
        student1.setName("Kireeti");
        student1.setAge(24);

        Student student2 = new Student();
        student2.setId(2);
        student2.setName("John");
        student2.setAge(25);

        List<Student> list = Arrays.asList(student1,student2);

        Mockito.when(service.getStudents()).thenReturn(list);
        List<Student> result = service.getStudents();

        Assertions.assertEquals(list.size(),result.size());
    }
}
