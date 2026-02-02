public class Main {
    public static void main(String[] args) {

        calculator cal = new calculator();

        //Ex1

        //Calculate 3 * 4
        int result1 = cal.multiply(3, 4);
        System.out.println("3 * 4 : " + result1);

        //Calculate 5 * 7
        int result2 = cal.multiply(5, 7);
        System.out.println("5 * 7 : " + result2);

        //Calculate result1 + result2
        int result3 = cal.add(result1, result2);
        System.out.println("3 * 4 + 5 * 7 : " + result3);

        //Square part
        int result4 = cal.square(result3);
        System.out.println("(3 * 4 + 5 * 7)² : " + result4);

        System.out.println(" ");


        //Ex2;

        //Calculate 4 + 7
        int answer1 =cal.add(4,7);
        System.out.println("4 * 7 : " + answer1);

        //Calculate square (4 + 7 )
        int answer2 = cal.square(answer1);
        System.out.println("4 * 7 : " + answer2);

        //Calculate 8 + 3
        int answer3 = cal.add(8,3);
        System.out.println("8 * 3 : " + answer3);

        //Calculate square (8 + 3)

        int answer4 = cal.square(answer3);
        System.out.println("8 * 3 : " + answer4);

        //Final
        int answer5 = cal.add(answer2,answer4);
        System.out.println("(4 + 7 )² + (8 + 3 )² : " + answer5 );

    }

}