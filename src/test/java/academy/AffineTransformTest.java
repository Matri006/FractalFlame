package academy;

import academy.config.AffineTransform;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AffineTransformTest {
    @Test
    @DisplayName("Афинное преобразование, которое не изменяет точку")
    void Test1(){
        //Arrange
        AffineTransform transform = new AffineTransform(1, 0, 0, 0, 1, 0);

        //Act
        double[] res = transform.apply(2.0, 3.0);

        //Assert
        assertArrayEquals(new double[]{2.0, 3.0}, res, 0.001);
    }

    @Test
    @DisplayName("Преобразование сдвига")
    void Test2(){
        //Arrange
        AffineTransform transform = new AffineTransform(1, 0, 5, 0, 1, 10);

        //Act
        double[] res = transform.apply(2.0, 3.0);

        //Assert
        assertArrayEquals(new double[]{7.0, 13.0}, res, 0.001);
    }

    @Test
    @DisplayName("Комбинированное преобразование вращения и масштабирования")
    void Test3(){
        //Arrange
        AffineTransform transform = new AffineTransform(2, -1, 0, 1, 2, 0);

        //Act
        double[] res = transform.apply(1.0, 1.0);

        //Assert
        assertArrayEquals(new double[]{1.0, 3.0}, res, 0.001);
    }
}
