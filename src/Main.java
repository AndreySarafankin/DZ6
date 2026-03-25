public class Main {
    public static void main(String[] args) {
        //Задание1
        int firstFriday = 5;
        for (int day = firstFriday; day <= 31; day = day + 7) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        }
        //Задание2.1
        int distance = 0;
        int distanceAll = 42195;
        do {
            System.out.println("Держитесь! осталось " + (distanceAll - distance) + " метров");
            distance = distance + 500;
        }
        while (distance <= 42195);
        //Задание2.2
        int distanceTwo = 0;
        int fullDistance = 42195;
        for (int i = distanceTwo; i <= 42195; i = i + 500) {
            System.out.println("Держитесь! осталось " + (fullDistance - i) + " метров");
        }
        //Задание3.1
        int priceParking = 100;
        int dayParking = 1;
        int meCash = 700;

        while (meCash >= priceParking) {
            if (dayParking % 5 == 0) {
                dayParking++;
                System.out.println("У вас бесплатная парковка");
                continue;
            }
            meCash = meCash - priceParking;
            System.out.println("День " + dayParking + ", осталось " + meCash + " рублей");
            dayParking++;
        }
        //Задание3.2
        int priceParkingTwo = 100;
        int dayParkingTwo = 1;
        int meCashTwo = 700;

        for (; meCashTwo >= priceParkingTwo; dayParkingTwo++) {
            if (dayParkingTwo % 5 == 0) {
                System.out.println("У вас бесплатная парковка");
                continue;
            }
            meCashTwo = meCashTwo - priceParkingTwo;
            System.out.println("День " + dayParkingTwo + ", осталось " + meCashTwo + " рублей");
        }
        //Задание4
        int month = 0;
        int total = 0;

        while (true) {
            total = total + 15000;
            month++;
            if (month % 6 == 0) {
                total = total + (total * 7 / 100);
            }
            System.out.println("Месяц " + month + ", Текущая сумма " + total + " р.");
            if (total >= 12_000_000) {
                System.out.println("Вы накопили нужную сумму");
                break;
            }
        }
        //Задание5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <=3){
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев телефона " + overheats);
                if (overheats == 3) {
                    System.out.println("Прекращение зарядки. Текущий заряд " + charge + "%");
                    break;
                }
                minute = minute + 2;
                continue;
            }
            charge = charge + 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}