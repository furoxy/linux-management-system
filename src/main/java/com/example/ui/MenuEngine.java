package com.example.ui;

import com.example.core.ScriptExecutor;
import com.example.model.ScriptItem;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import java.io.IOException;
import java.util.List;

public class MenuEngine {
    private final List<ScriptItem> items;
    private int selectedIndex = 0;

    public MenuEngine(List<ScriptItem> items) {
        this.items = items;
    }

    public void start(Screen screen) throws IOException {
        while (true) {
            draw(screen);
            KeyStroke ks = screen.readInput();
            KeyType type = ks.getKeyType();

            if (type == KeyType.ArrowUp) selectedIndex = (selectedIndex > 0) ? selectedIndex - 1 : items.size() - 1;
            else if (type == KeyType.ArrowDown) selectedIndex = (selectedIndex < items.size() - 1) ? selectedIndex + 1 : 0;
            else if (type == KeyType.Enter) {
                if (selectedIndex == items.size() - 1) return; // 退出
                screen.stopScreen();
                ScriptExecutor.run("scripts/" + items.get(selectedIndex).getFileName());
                screen.startScreen();
            } else if (type == KeyType.Escape) return;
        }
    }

    private void draw(Screen screen) throws IOException {
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.ANSI.CYAN);
        tg.putString(2, 1, "=== 模块化 Linux 运维工作站 ===", SGR.BOLD);

        for (int i = 0; i < items.size(); i++) {
            if (i == selectedIndex) {
                tg.setBackgroundColor(TextColor.ANSI.WHITE);
                tg.setForegroundColor(TextColor.ANSI.BLACK);
                tg.putString(4, 4 + i, "> " + items.get(i).getTitle(), SGR.BOLD);
            } else {
                tg.setBackgroundColor(TextColor.ANSI.DEFAULT);
                tg.setForegroundColor(TextColor.ANSI.DEFAULT);
                tg.putString(4, 4 + i, "  " + items.get(i).getTitle());
            }
        }
        screen.refresh();
    }
}