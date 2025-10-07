package service;

import com.learning.StudentApp.service.Add5Class;
import com.learning.StudentApp.service.AdditionClass;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AdditionClassTest {

    @InjectMocks
    AdditionClass additionClass;

    @Mock
    Add5Class add5Class;

    @Test
    void addTwoNumnbersValidTest() {
        Mockito.when(add5Class.add5(Mockito.anyInt())).thenReturn(13);
       int result =  additionClass.addTwoNumbers(5, 4);
       assertEquals(13, result);
    }

    @Test
    void whyTest(){
        assertEquals(987654321, 98765432l);
    }

}
