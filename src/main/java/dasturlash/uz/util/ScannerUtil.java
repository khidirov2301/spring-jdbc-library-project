package dasturlash.uz.util;

import dasturlash.uz.container.ComponentContainer;
import dasturlash.uz.service.ScannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Scanner;
@Component
public class ScannerUtil {
    @Autowired
    private  ScannerService scannerService;
    public  int getAction() {
        System.out.print("Enter action: ");
        try {
            return scannerService.getScannerNumber().nextInt();
        } catch (InputMismatchException e) {
            scannerService.getScannerNumber().nextLine();
            System.out.println("\nPlease enter number.\n");
            return -1;
        }
    }
}
