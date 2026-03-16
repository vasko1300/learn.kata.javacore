package ru.vasko1300.CoreModules;

import java.util.logging.Logger;

public class K4_4_8_logging {
    public static void main(String[] args) {
        logging();
    }
    public static void logging() {
        Logger logger = Logger.getLogger("com.javamentor.logging.Test");
        logger.info("Все хорошо");
        logger.warning("Произошла ошибка");
    }
}
