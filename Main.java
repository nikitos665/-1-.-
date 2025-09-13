package com.company;
import java.io.IOException;
import java.lang.ProcessBuilder;
import java.util.Scanner;

public class Main {
//gbcxrf
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner p = new Scanner(System.in);
        System.out.println("Введите название программы \n ------------------ \nnotepad.exe - Блокнот \ncalc - Калькулятор\nmspaint.exe - Paintdf");
        String h = p.nextLine();
        ProcessBuilder a = new ProcessBuilder(h);
        a.command();
        Process pro = a.start();
        ProcessHandle tui = pro.toHandle();
        System.out.println( "\n----------Информация о процессе-----------\nPID: "+ tui.pid());
        System.out.println("Состояние процесса: "+ tui.isAlive());
        System.out.println("Дополнительная информация о процессе : "+ tui.info()+"\n ----------------------------------");

        boolean y = true;
        while(y == true) {
            System.out.println("Завершить процесс? да/нет");
            String g = p.nextLine();
            if (g.equals("да")){
                y = false;
                pro.destroy();
            }
        }
}
}
