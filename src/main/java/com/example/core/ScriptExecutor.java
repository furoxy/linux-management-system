package com.example.core;

import java.io.IOException;
import java.util.Scanner;

public class ScriptExecutor {
    public static void run(String scriptPath) {
        try {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("正在执行: " + scriptPath);
            System.out.println("=".repeat(50) + "\n");

            ProcessBuilder pb = new ProcessBuilder("bash", scriptPath);
            pb.inheritIO();
            Process process = pb.start();
            int exitCode = process.waitFor();

            System.out.println("\n" + "-".repeat(50));
            System.out.println("结束 (退出码: " + exitCode + ")");
            System.out.print("请按 [Enter] 键返回...");

            System.in.skip(System.in.available());
            new Scanner(System.in).nextLine();
        } catch (Exception e) {
            System.err.println("执行失败: " + e.getMessage());
        }
    }
}