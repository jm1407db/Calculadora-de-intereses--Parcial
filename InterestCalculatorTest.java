import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;
public class InterestCalculatorTest {
    InterestCalculator interestCalculator= new InterestCalculator();
    //Casos correctos
    @Test
    public void testCalculateCompoundCorrect() {
        assertEquals(1600, interestCalculator.calculateCompound(100, 1, 4),0.01);
    }
    @Test
    public void testMonthlyPaymentCorrect() {
        assertEquals(1.083333333333334, interestCalculator.monthlyPayment(1, 1, 1),0.01);
    }
    @Test
    public void testMonthlyPaymentCorrectWorking(){
        // A mas meses menos cuota
        assertEquals(0.5633333333333338, interestCalculator.monthlyPayment(1, 1, 2),0.01);
    }
    //Casos erroneos
    @Test
    public void testCalculateCompoundNegativePrincipal(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.calculateCompound(-100, 1, 4);
        });
    }
    @Test
    public void testCalculateCompoundNegativeRate(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.calculateCompound(100, -1, 4);
        });
    }
    @Test
    public void testCalculateCompoundNegativeYears(){
        Exception exception= assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.calculateCompound(100, 1, -4);
        });
    }
    @Test
    public void testMonthlyPaymentNegativePrincipal(){
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.monthlyPayment(-100, 1, 1);
        });
        Exception exception2 = assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.monthlyPayment(0, 1, 1);
        });
    }
    @Test
    public void testMonthlyPaymentNegativeRate(){
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.monthlyPayment(100, -1, 1);
        });
    }
    @Test
    public void testMonthlyPaymentNegativeMonths(){
        Exception exception = assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.monthlyPayment(100, 1, -1);
        });
        Exception exception2 = assertThrows(IllegalArgumentException.class, ()->{
            interestCalculator.monthlyPayment(100, 1, 0);
        });
    }

}
