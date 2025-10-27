package ru.kostyushin.xlsxminfinder.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import ru.kostyushin.xlsxminfinder.utill.QuickSelect;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class NumberService {

    public Integer findNthMin(String filePath, int n) throws Exception {
        List<Integer> numbers = readNumbersFromXlsx(filePath);
        if (n < 1 || n > numbers.size()) {
            throw new IllegalArgumentException("N вне диапазона");
        }
        int[] arr = numbers.stream().mapToInt(Integer::intValue).toArray();
        return QuickSelect.select(arr, 0, arr.length - 1, n - 1);
    }

    private List<Integer> readNumbersFromXlsx(String path) throws Exception {
        List<Integer> numbers = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(path);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                Cell cell = row.getCell(0);
                if (cell != null && cell.getCellType() == CellType.NUMERIC) {
                    numbers.add((int) cell.getNumericCellValue());
                }
            }
        }
        return numbers;
    }
}