package com.example;

import com.example.model.ScriptItem;
import com.example.ui.MenuEngine;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ScriptItem> scripts = Arrays.asList(
            new ScriptItem("磁盘空间巡检", "disk_check.sh"),
            new ScriptItem("网络连通监控", "network_info.sh"),
            new ScriptItem("服务自愈扫描", "service_autofix.sh"),
            new ScriptItem("安全合规审计", "security_audit.sh"),
            new ScriptItem("智能日志分析", "log_expert.sh"),
            new ScriptItem("资源负载优化", "resource_cleaner.sh"),
            new ScriptItem("退出系统", "")
        );

        try (Screen screen = new DefaultTerminalFactory().createScreen()) {
            screen.startScreen();
            new MenuEngine(scripts).start(screen);
            screen.stopScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




//cd ~/linux-management-tools/demo
//mvn clean package
//mvn exec:java -Dexec.mainClass="com.example.Main"