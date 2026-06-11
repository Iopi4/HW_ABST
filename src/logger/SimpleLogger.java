package logger;

import java.time.LocalDateTime;

public class SimpleLogger implements Logger{
    private int count = 0; //Счетчик вызовов данного метода

    @Override
    public void log(String msg) {
        ++count; //Увеличиваем счетчик вызовов
        LocalDateTime t = LocalDateTime.now(); //Получаем текущее время
        //проверяем есть ли в mdg слово error
        if (msg.toLowerCase().contains("error")){
            System.out.println("ERROR#" + count + " [" + t + "] " + msg);
        }
        else {
            System.out.println("INFO#" + count + " [" + t + "] " + msg);
        }

    }

}
