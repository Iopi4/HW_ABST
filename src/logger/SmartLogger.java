package logger;

import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    @Override
    public void log(String msg) {
        //Получим текущее время
        LocalDateTime t = LocalDateTime.now();
        //Сформируем вывод согласно заданию
        System.out.println("[" + t + "] " + msg);
    }
}
