package com.iamsrahimi.pamirkababkitchen;

import com.iamsrahimi.pamirkababkitchen.ui.ConsoleMenu;
import com.iamsrahimi.pamirkababkitchen.ui.MainFrame;

import javax.swing.SwingUtilities;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        showStartupMenu();

    }

    private static void showStartupMenu() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n====================================");
            System.out.println("       PAMIR KABAB KITCHEN POS");
            System.out.println("====================================");
            System.out.println("1) Open graphical application");
            System.out.println("2) Open command-line application");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    startGui();
                    return;
                case "2":
                    startCli();
                    return;
                case "0":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Please enter 1, 2, or 0.");
            }
        }
    }

    private static void startGui() {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }

    private static void startCli() {
        Scanner input = new Scanner(System.in);
        new ConsoleMenu(input).run();
    }
}