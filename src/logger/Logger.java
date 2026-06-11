package logger;

/**
 * Интерфейс Logger, описывающий объекты, умеющие логировать,
 * т.е. вести запись сообщения из программы. В нашем случае журналом будет консоль:
 */

public interface Logger {
    void log(String msg);
}
