package com.example.ledger.service;

import com.example.ledger.domain.Direction;
import com.example.ledger.domain.Txn;
import com.example.ledger.repo.TxnRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExcelReportService {
    private final TxnRepository txnRepository;

    public String createMonthReport(int year, int month, LocalDate from, LocalDate to){
        try (Workbook wb = new XSSFWorkbook()) {
            Sheet summary = wb.createSheet("Summary");
            Sheet entries = wb.createSheet("Entries");

            // 스타일 (얇게만 추가)
            Font bold = wb.createFont();
            bold.setBold(true);
            CellStyle headerStyle = wb.createCellStyle();
            headerStyle.setFont(bold);

            CellStyle moneyStyle = wb.createCellStyle();
            DataFormat df = wb.createDataFormat();
            moneyStyle.setDataFormat(df.getFormat("#,##0.00"));

            CellStyle dateStyle = wb.createCellStyle();
            dateStyle.setDataFormat(df.getFormat("yyyy-mm-dd"));

            List<Txn> txns = txnRepository.findByTxnDateBetween(from, to);
            BigDecimal totalIn = txns.stream()
                    .filter(t -> t.getDirection() == Direction.IN)
                    .map(Txn::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal totalOut = txns.stream()
                    .filter(t -> t.getDirection() == Direction.OUT)
                    .map(Txn::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            Row h1 = summary.createRow(0);
            h1.createCell(0).setCellValue("Year");
            h1.createCell(1).setCellValue("Month");
            h1.createCell(2).setCellValue("Total IN");
            h1.createCell(3).setCellValue("Total OUT");
            for (int i = 0; i <= 3; i++) h1.getCell(i).setCellStyle(headerStyle);

            Row r1 = summary.createRow(1);
            r1.createCell(0).setCellValue(year);
            r1.createCell(1).setCellValue(month);
            r1.createCell(2).setCellValue(totalIn.doubleValue());
            r1.getCell(2).setCellStyle(moneyStyle);
            r1.createCell(3).setCellValue(totalOut.doubleValue());
            r1.getCell(3).setCellStyle(moneyStyle);

            Row he = entries.createRow(0);
            he.createCell(0).setCellValue("Date");
            he.createCell(1).setCellValue("Account");
            he.createCell(2).setCellValue("Direction");
            he.createCell(3).setCellValue("Amount");
            he.createCell(4).setCellValue("Counterparty");
            he.createCell(5).setCellValue("Memo");
            for (int i = 0; i <= 5; i++) he.getCell(i).setCellStyle(headerStyle);

            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            int row = 1;
            for (Txn t : txns) {
                Row r = entries.createRow(row++);
                Cell c0 = r.createCell(0);
                c0.setCellValue(t.getTxnDate().format(f));
                c0.setCellStyle(dateStyle);

                r.createCell(1).setCellValue(t.getAccount().getName());
                r.createCell(2).setCellValue(t.getDirection().name());

                Cell c3 = r.createCell(3);
                c3.setCellValue(t.getAmount().doubleValue());
                c3.setCellStyle(moneyStyle);

                r.createCell(4).setCellValue(t.getCounterparty() == null ? "" : t.getCounterparty());
                r.createCell(5).setCellValue(t.getMemo() == null ? "" : t.getMemo());
            }

            // 열 너비 자동
            for (int i = 0; i <= 5; i++) entries.autoSizeColumn(i);
            for (int i = 0; i <= 3; i++) summary.autoSizeColumn(i);

            Path dir = Path.of(System.getProperty("user.home"), "church-ledger-reports", String.valueOf(year));
            Files.createDirectories(dir);
            String filename = String.format("%02d-ledger.xlsx", month);
            Path file = dir.resolve(filename);

            try (FileOutputStream out = new FileOutputStream(file.toFile())) {
                wb.write(out);
            }
            log.info("엑셀 리포트 생성: {}", file);
            return file.toString();
        } catch (Exception e) {
            throw new RuntimeException("엑셀 리포트 생성 실패", e);
        }
    }
}
