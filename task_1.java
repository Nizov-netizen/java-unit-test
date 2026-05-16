import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProgramTest {

@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);
	assertEquals("Пользователь старше 18 лет должно вернуть true",true,isAdult);// Напиши код здесь
}
}
