//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Task 1
        byte a = 1;
        System.out.println("Значение переменной a " + "с типом byte " + "равно " + a);
        short b = 2;
        System.out.println("Значение переменной b " + "с типом short " + "равно " + b);
        int c = 3;
        System.out.println("Значение переменной c " + "с типом int " + "равно " + c);
        long d = 4;
        System.out.println("Значение переменной d " + "с типом long " + "равно " + d);
        float i = 5.6f;
        System.out.println("Значение переменной i " + "с типом float " + "равно " + i);
        double f = 6.142;
        System.out.println("Значение переменной f " + "с типом double " + "равно " + f);

        //Task 2
        float f1 = 27.12f;
        long l1 = 987678965549L;
        float f2 = 2.786f;
        short s1 = 569;
        short s2 = -159;
        short s3 = 27897;
        byte b1 = 67;

        //Task 3
        byte class1 = 23;
        byte class2 = 27;
        byte class3 = 30;
        byte totalStudents = (byte)(class1 + class2 + class3);
        short sheetsPaper = 480;
        short oneStudents = (short) (sheetsPaper / totalStudents);
        System.out.println("На каждого ученика рассчитано  по " + oneStudents + "листов бумаги");

        //Task 4
        byte speed = 16 / 2; //количество бутылок в минуту
        short minutes20 = (short) (20 * speed);
        System.out.println( "За 20 минут машина произвела " + minutes20 + " штук бутылок");

        byte day = 24; // количество часов в сутки
        short workTime = (short) (day * 60);
        short totalBottles = (short) (workTime * speed);
        System.out.println("За сутки машина произвела " + totalBottles + " штук бутылок");

        byte workDays = 3;
        short workTime2 = (short)(workDays * workTime);
        int totalBottles2 = (int) (workTime2 *speed);
        System.out.println("За 3 дня машина произвела " + totalBottles2 + " штук бутылок");

        byte month = 30;
        int workTime3 = (int) (month * workTime);
        int totalBottles3 = (int) (workTime3 *speed);
        System.out.println("За месяц машина произвела " + totalBottles3 + " штук бутылок");


        //Task 5
        byte totalCans = 120;
        byte oneClass = 2 + 4;
        short totalClasses = (short) (totalCans / oneClass);
        byte whitePaint = (byte) (totalClasses * 2);
        byte brownPaint = (byte) (totalClasses * 4);
        System.out.println("В школе, где " + totalClasses + " классов, нужно " + whitePaint + " банок белой краски и" + brownPaint + " банок коричневой краски");

        //Task 6
        byte weightBanana = 80;
        byte qtyBananana = 5;
        short totalBanana = (short) (qtyBananana * weightBanana);
        byte weightMilk = 105;
        byte qtyMilk = 2;
        short totalMilk = (short) (weightMilk * qtyMilk);
        byte weightIceCream = 100;
        byte qtyIceCream = 2;
        short totaIceCream = (short) (weightIceCream * qtyIceCream);
        byte weightEgg = 70;
        byte qtyEgg = 4;
        short totaEgg = (short) (weightEgg * qtyEgg);
        short weightGr = (short) (totalBanana + totalMilk + totaIceCream + totaEgg);
        System.out.println("Общий вес завтрака в граммах : " + weightGr + " грамм");
        int grPerKg = 1000;
        float weightKg = weightGr/(float)grPerKg;
        System.out.println("Общий вес завтрака в килограммах:  " + weightKg + " килограмм");

        //Task 7
        int kgPerGr = 1000;
        short loseWeight = (short) (7 * kgPerGr);
        short daysRequired = (short) (loseWeight / 250);
        System.out.println("Нужно " + daysRequired + " дней, чтобы сбросить 7 килограмм сбрасывая по 250 грамм в день");
        short daysRequired2 = (short) (loseWeight / 500);
        System.out.println("Нужно " + daysRequired2 + " дней, чтобы сбросить 7 килограмм сбрасывая по 500 грамм в день");

        //Task 8
        int currentSalaryMasha = 67760;
        int currentSalaryDenis = 83690;
        int currentSalaryChristina = 76230;
        byte year = 12;
        float annualSalaryMasha = currentSalaryMasha * year;
        float annualSalaryDenis = currentSalaryDenis * year;
        float annualSalaryChristina = currentSalaryChristina * year;

        float percentage = 10 / 100f;
        float newSalaryMasha = currentSalaryMasha + (currentSalaryMasha * percentage);
        float newSalaryDenis = currentSalaryDenis + (currentSalaryDenis * percentage);
        float newSalaryChristina = currentSalaryChristina + (currentSalaryChristina * percentage);

        float newAnnualSalaryMasha = newSalaryMasha * year;
        float newAnnualSalaryDenis = newSalaryDenis * year;
        float newAnnualSalaryChristina = newSalaryChristina * year;

        float salaryDifferenceMasha = newAnnualSalaryMasha - annualSalaryMasha;
        System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + salaryDifferenceMasha + " рублей" );
        float salaryDifferenceDenis = newAnnualSalaryDenis - annualSalaryDenis;
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + salaryDifferenceDenis + " рублей" );
        float salaryDifferenceChristina = annualSalaryDenis - annualSalaryChristina;
        System.out.println("Кристина теперь получает " + newSalaryChristina + " рублей. Годовой доход вырос на " + salaryDifferenceChristina + " рублей" );









    }
}