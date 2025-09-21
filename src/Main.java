public class Main {
    public static void main(String[] args) throws InterruptedException {

        Logger logger = new SmartLogger();
        Thread.sleep(1000);
        logger.log("Проснулся");
        Thread.sleep(1000);
        logger.log("Позавтракал");
        Thread.sleep(1000);
        logger.log("Поехал на работу");
        logger.log("Забыл пропуск. Ошибка");
        Thread.sleep(1000);
        logger.log("Вернулся домой за ппропуском");
        Thread.sleep(1000);
        logger.log("Снова поехал на работу");
        Thread.sleep(1000);
        logger.log("Вурнулся с работы");
        Thread.sleep(1000);
        logger.log("Поужинал");
        Thread.sleep(1000);
        logger.log("Посмотрел фильм");
        Thread.sleep(1000);
        logger.log("Принял душ");
        Thread.sleep(1000);
        logger.log("Лег спать");
        Thread.sleep(1000);

        }
    }