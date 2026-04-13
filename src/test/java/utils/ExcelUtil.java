package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

public class ExcelUtil {

public static void readExcel(){

    try{

        File file = new File("src/test/resources/TestData.xlsx");
        FileInputStream fis = new FileInputStream(file);

        Workbook workbook = WorkbookFactory.create(fis);
        Sheet sheet = workbook.getSheetAt(0);

        for(Row row : sheet){
            for(Cell cell : row){
                System.out.print(cell.toString()+"  ");
            }
            System.out.println();
        }

    }
    catch(Exception e){
        e.printStackTrace();
    }
}
}