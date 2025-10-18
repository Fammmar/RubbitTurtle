
                                           // Класс AnimalThread расширяет Thread и моделирует животное в "догонялках"
class AnimalThread extends Thread {
    public String animal;  // Имя животного / потока
    public int distance;       // Пройденное расстояние в метрах

    // Конструктор принимает имя и приоритет потока
    public AnimalThread(String name, int priority) {
        animal = name;
        distance = 0;
        setName(name);          // Устанавливаем имя потока
        setPriority(priority);  // Устанавливаем приоритет потока
    }
    // Метод run описывает поведение потока
    public void run() {
        while (distance < 10) {  // Пока не достигли 1000 метров
            distance++;           // Увеличиваем пройденное расстояние на 1 метр
            System.out.println(animal+"\t"+" прошёл " + distance + " метров."+ "\n\n");

            // Немного приостанавливаем поток, чтобы позволить другим работать
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("\u001B[33m"+animal+ " Финиш!\t"+ getDistance()+" metrow"+"\n");
    }
    // Геттер для текущего пройденного расстояния
    public int getDistance() {
        return distance;
    }
}
public class RabbitAndTurtle {// Главный класс для запуска "догонялок"
    public static void main(String[] args) {
        // Создаем потоки для Кролика и Черепахи с разными начальными приоритетами
        AnimalThread rabbit = new AnimalThread("RUBBIT", Thread.MAX_PRIORITY);  // Приоритет муксимум
        AnimalThread turtle = new AnimalThread("TURTLE", Thread.MIN_PRIORITY); // Приоритет мунимум
        // на старт ... внимаеие .... марш
        rabbit.start(); turtle.start();
        while (rabbit.isAlive() && turtle.isAlive() ){  // Основной поток следит за ходом и динамически меняет приоритеты
            if (rabbit.getDistance() - turtle.getDistance() > 2) { // растоянние если менее этого значения тогдааа
                // Если кролик слишком далеко впереди, увеличиваем приоритет Черепахи и снижаем Кролика
                turtle.setPriority(Thread.MAX_PRIORITY);
                rabbit.setPriority(Thread.MIN_PRIORITY);
            } else if (turtle.getDistance() >= rabbit.getDistance()) {
                // Если Черепаха догнала/перегнала Кролика, вернуть приоритеты обратно
                turtle.setPriority(Thread.MIN_PRIORITY);
                rabbit.setPriority(Thread.MAX_PRIORITY);}
            try {
                Thread.sleep(5); // Проверяем каждые 1000 мс
            } catch (InterruptedException e) {
                e.printStackTrace();
            }}}}

// при раскладке в задержке потока на 150 миллисекунд и приоретете на 2. кролик выигрывает в соотношении 2 к 1
// при раскладе в задержке потока в 250 миллисекунд и проверке каждые 5 миллисекунд с приоритетом в 2 единицы кролик выигрвыает в соотношении 1 из 5

 /*                                          Джава Доки
                                       автоматически момментирует
                                 привинтить к аккаунту Банковского счета



  */