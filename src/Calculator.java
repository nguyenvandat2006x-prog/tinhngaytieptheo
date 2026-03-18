package src;

import java.util.Date;

public class Calculator {
    public static String Dmm(int ngay,int thang,int nam){

        int Date = ngay+1;
        return Date+","+thang+","+nam;
    }
    public static String NGON(int ngay,int thang , int nam){
        if(ngay >28){
             ngay = 1;
        } int Month = thang+1;
        return ngay+","+Month+","+nam;
        }
    public static String NGOT(int ngay,int thang,int nam ) {
        int Month = 0;
      if(ngay == 29 && thang == 2 && nam == 2018) {
        ngay = 1;
        Month = thang +1;
        nam = 2020;
        return ngay+","+Month+","+nam;
        }   else if (ngay >= 28 && thang == 2) {
          ngay = 1;
          Month = thang + 1;
          return ngay + "," + Month + "," + nam;


      }else if (ngay == 30) {
              ngay = 1;
              Month = thang+1;
              return ngay+","+Month+","+nam;
        }
        return "";
    }
    }
