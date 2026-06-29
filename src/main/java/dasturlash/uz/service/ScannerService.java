package dasturlash.uz.service;

import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class ScannerService {
    public Scanner scannerText;
    public Scanner scannerNumber;

    public ScannerService() {
        scannerText = new Scanner(System.in);
        scannerNumber = new Scanner(System.in);
    }

    public Scanner getScannerText() {
        return scannerText;
    }

    public Scanner getScannerNumber() {
        return scannerNumber;
    }
}


