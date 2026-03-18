package tests;

import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import src.Calculator;

import static org.junit.Assert.assertEquals;


public class NextDayCalculator {
    @Test
    @DisplayName("NGAY TIEP THEO")
    public void testDate(){
        int ngay = 1;
        int thang = 1;
        int nam = 2018;
        String ketqua = Calculator.Dmm(ngay,thang,nam);
        System.out.println("ngay tiep theo la:"+ketqua);
        assertEquals("2,1,2018",ketqua);
    }
    @Test
    public void testDate2(){
        int ngay = 31;
        int thang = 1 ;
        int nam = 2018;
     String ketqua = Calculator.NGON(ngay,thang,nam);
     System.out.println("ngay tiep theo la:"+ketqua);
     assertEquals("1,2,2018",ketqua);

    }
    @Test
    public void testDate3(){
        int ngay = 30;
        int thang = 4;
        int nam = 2018;
    String ketqua = Calculator.NGOT(ngay,thang,nam);
    System.out.println("ngay thang tiep theo "+ketqua);
    assertEquals("1,5,2018",ketqua);
    }
    @Test
    public void testDate4(){
        int ngay = 28;
        int thang = 2;
        int nam = 2018;
        String ketqua = Calculator.NGOT(ngay,thang,nam);
        System.out.println("ngay thang tiep theo"+ketqua);
        assertEquals("1,3,2018",ketqua);
    }
    @Test
    public void testDate5(){
        int ngay = 29;
        int thang = 2;
        int nam = 2018;
        String ketqua = Calculator.NGOT(ngay,thang,nam);
        System.out.println("ngay thang tiep theo"+ketqua);
        assertEquals(("1,3,2020"),ketqua);
    }
}
