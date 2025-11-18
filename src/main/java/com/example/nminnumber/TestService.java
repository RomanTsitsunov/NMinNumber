package com.example.nminnumber;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.PriorityQueue;
import java.util.Queue;

@Service
public class TestService {

    /**
     * @param filePath путь к файлу, из которого будем считывать числа
     * @return N-ое минимальное число из файла
     */
    public String getNMinNumber(String filePath, int n) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            if (sheet.getPhysicalNumberOfRows() < n) {
                return String.format("Не удалось получить %d минимальное число, так как в файле всего %d чисел", n, sheet.getPhysicalNumberOfRows());
            }
            Queue<Double> queue = new PriorityQueue<>(n, (a, b) -> Double.compare(b, a));
            for (int i = 0; i < n; i++) {
                double value = sheet.getRow(i).getCell(0).getNumericCellValue();
                queue.add(value);
            }
            for (int i = n; i < sheet.getPhysicalNumberOfRows(); i++) {
                double value = sheet.getRow(i).getCell(0).getNumericCellValue();
                if (value < queue.peek()) {
                    queue.poll();
                    queue.add(value);
                }
            }
            return String.format("%d минимальное число: %d", n, queue.peek().intValue());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
