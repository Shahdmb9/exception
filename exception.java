import java.util.InputMismatchException;
import java.util.Scanner;

public class excptien {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            //Q1
//        1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//        two numbers , takes two numbers as input
//
//        System.out.println("Please enter two number");
//        System.out.println("First number");
//        try {
//            int num1 = scanner.nextInt();
//            System.out.println("Second number");
//            int num2 = scanner.nextInt();
//            System.out.println("The sum of " + num1 + " and " + num2 + " " + (num1 + num2));
//            System.out.println("The multiply of " + num1 + " and " + num2 + " " + num1 * num2);
//            System.out.println("The subtract of " + num1 + " and " + num2 + " " + (num1 - num2));
//            System.out.println("The divide of " + num1 + " and " + num2 + " " + num1 / num2);
//            System.out.println("The reminder of " + num1 + " and " + num2 + " " + num1 % num2);
//        }catch (ArithmeticException e){
//            System.out.println(e.getMessage());
//        }catch (InputMismatchException e){
//            System.out.println(e.getMessage());
//        }finally {
//            System.out.println("Thank you see you later");
//        }
            //Q2----------------------
//        Write a Java program that takes a number as input and prints its multiplication table up to
//        10.
//        try {
//            System.out.println("Please enter a number");
//            int num1= scanner.nextInt();
//            System.out.println("The multiplication table of "+ num1);
//            for (int i = 1; i <=10; i++) {
//                System.out.println(num1+" * "+ i +" = "+(num1*i));
//            }
//        } catch (IndexOutOfBoundsException e) {
//            System.out.println(e.getMessage());
//        }catch (InputMismatchException e ){
//            System.out.println(e.getMessage());
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }


            //Q3----------------------
//        Write a Java program to print the area and perimeter of a circle
//
//        double radiaus=7.5;
//        double area= Math.PI*Math.pow(radiaus,2);
//        double perimeter= 2*Math.PI*radiaus;
//        System.out.println("The area is "+ area+ "\nThe perimeter "+perimeter );

            //Q4----------------------
            //Java program to find out the average of a set of integers

//        System.out.println("Enter the count of numbers: ");
//            double avg=0;
//        try {
//            int count=scanner.nextInt();
//                avg=foundAvg(count, scanner);
//        }catch (InputMismatchException e){
//            System.out.println("Please Enter number");
//        }catch (ArithmeticException e){
//            System.out.println("There is 0 numbers");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//            System.out.println(avg);


            //Q5----------------------
//        Write a Java program that accepts three integers as input, adds the first two integers
//        together, and then determines whether the sum is equal to the third integer

//        try {
//            System.out.println("Please enter three number");
//            System.out.println("First number");
//            int num1 = scanner.nextInt();
//            System.out.println("Second number");
//            int num2 = scanner.nextInt();
//            System.out.println("third number");
//            int num3 = scanner.nextInt();
//            System.out.println("The Result is " + (num1 + num2 == num3));
//        }catch (InputMismatchException e){
//            System.out.println("Please Enter number");
//        }catch (Exception e){
//            System.out.println("Something went wrong");
//        }finally {
//            System.out.println("Thank you");
//        }

            //Q6----------------------
//        Write a Java program to reverse a word.
//        Sample Output:
//        Input a word: dsaf
//        Reverse word: fasd
//        try {
//            String s = "dsaf";
//            String reversed = "";
//            for (int i = s.length() - 1; i >= 0; i--) {
//                reversed += s.charAt(i);
//            }
//            System.out.println(reversed);
//        }catch (StringIndexOutOfBoundsException e){
//            System.out.println(e.getMessage());
//        }catch (Exception e){
//            System.out.println("Something went wrong");
//        }

            //Q7----------------------
//        Java program to check whether the given number is even or odd

//        System.out.println("Enter a number");
//        int num= scanner.nextInt();
//        evenOrOdd(num);

            //Q8----------------------
//        Java program to convert the temperature in Centigrade to Fahrenheit
//        Enter temperature in Centigrade:
//        try {
//            System.out.println("Enter temperature in Centigrade:");
//            double centigradeT = scanner.nextDouble();
//            double fahrenheitT = centigradeT * 1.8 + 32;
//            System.out.println("Temperature in Fahrenheit is: " + fahrenheitT);
//        }catch (InputMismatchException e){
//            System.out.println("Enter a number");
//        }
            //Q9----------------------
//        Write a Java program that takes a string and a number from the user,then prints the
//        character in the given index

//        System.out.println("Please enter a word");
//        try {
//            charAtPos(scanner);
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }

            //Q10----------------------
//        Write a Java program to print the area and perimeter of a rectangle.

//        double width=5.6;
//        double height=8.5;
//        double area=width*height;
//        double perimeter=2*(width+height);
//        System.out.println("Area is "+ width +" * "+ height+ " = " + area+" \nPerimeter is 2 * ("+width +" + "+ height+") = "+
//        perimeter);

            //Q11----------------------
//        Write a Java program to compare two numbers.

//         try {
//             System.out.print("Enter first number: ");
//             int num1 = scanner.nextInt();
//             System.out.print("Enter second number: ");
//             int num2 = scanner.nextInt();
//             if (num1 > num2) {
//                 System.out.println(num1 + " > " + num2);
//             }
//             if (num1 < num2) {
//                 System.out.println(num1 + " < " + num2);
//             }
//             if (num1 == num2) {
//                 System.out.println(num1 + " == " + num2);
//             }
//             if (num1 != num2) {
//                 System.out.println(num1 + " != " + num2);
//             }
//             if (num1 >= num2) {
//                 System.out.println(num1 + " >= " + num2);
//             }
//             if (num1 <= num2) {
//                 System.out.println(num1 + " <= " + num2);
//             }
//         }catch (InputMismatchException e){
//             System.out.println("Enter a number");
//         }catch (Exception e){
//             System.out.println(e.getMessage());
//         }

            //Q12----------------------
//        Write a Java program to convert seconds to hours, minutes and seconds.

//        int fullSeconds=86399;
//        int hours = fullSeconds / 3600;
//        int minutes = (fullSeconds % 3600) / 60;
//        int seconds = fullSeconds % 60;
//        System.out.println(hours+":"+minutes+":"+seconds);

            //Q13----------------------
//        Write a Java program that accepts four integers from the user and prints equal if all
//        four are equal, and not equal otherwise.

//        System.out.println("Enter four numbers");
//        int num1;
//        int num2;
//        int num3;
//        int num4;
//        try{
//         num1= scanner.nextInt();
//         num2= scanner.nextInt();
//         num3= scanner.nextInt();
//         num4= scanner.nextInt();
//         checkEqually(num1, num2, num3, num4);
//        }
//        catch (InputMismatchException e){
//            System.out.println("Enter number");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }


            //Q14. ----------------------
//         Write a Java program that reads an integer and check whether it is negative, zero, or
//        positive.

//        System.out.println("Enter a number");
//        try {
//            int num = scanner.nextInt();
//            if (num < 0)
//                System.out.println("negative");
//            else if (num == 0)
//                System.out.println("it is zero");
//            else
//                System.out.println("positive");
//        } catch (InputMismatchException e){
//            System.out.println("Enter number");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
            //Q15.----------------------
//        Write a program to enter the numbers till the user wants and at the end it
//        should display the count of positive, negative and zeros entered (End loop use -1 ,
//        Don’t count -1)

//        int number;
//        int sumPositive=0;
//        int sumNegative=0;
//        int zerosEntered=0;
//        System.out.println("please Enter numbers and if you finshed press -1");
//        try {
//            do {
//                number = scanner.nextInt();
//                if (number < 0 && number != -1)
//                    sumNegative += 1;
//                else if (number > 0)
//                    sumPositive += 1;
//                else if (number == 0)
//                    zerosEntered += 1;
//
//            } while (number != -1);
//        }catch (InputMismatchException e){
//            System.out.println("Please Enter number");
//        }catch (Exception e){
//            System.out.println(e);
//        }
//        System.out.println(sumPositive+" Positive\n"+zerosEntered+" Zeros\n"+sumNegative+" Negative");

            //Q16 -----------------------
//         Write a program that prompts the user to input an integer and then outputs the
//        number with the digits reversed.
//
//            try {
//                System.out.println("Please enter a number");
//                int num = scanner.nextInt();
////        Converting number to string
//                String numtoString = num + "";
//                String reversed = "";
//                for (int i = numtoString.length() - 1; i >= 0; i--) {
//                    reversed += numtoString.charAt(i);
//                }
//                num = Integer.parseInt(reversed);
//                System.out.println(num);
//            }catch (NumberFormatException e){
//                System.out.println("Enter a number");
//            }catch (InputMismatchException e){
//                System.out.println("\"Enter a number\"");
//            }catch (StringIndexOutOfBoundsException e){
//                System.out.println(e.getMessage());
//            }catch (Exception e){
//                System.out.println(e.getMessage());
//            }

            //Q17 -----------------------
//         Write a program to enter the numbers till the user wants and at the end the
//        program should display the largest and smallest numbers entered.
//
//        System.out.println("please Enter numbers and if you finshed press -1");
//        int number;
//        int minNum=0;
//        int largeNum=0;
//        char ch;
//        try {
//            extractLargestSmallest(scanner, minNum, largeNum);
//        }catch (InputMismatchException e){
//            System.out.println("Enter number");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }

            //Q18 -----------------------
//         Determine and print the number of times the character ‘a’ appears in the input
//        entered by the user

//        System.out.println("Please Enter a word");
//        countChar(scanner);


        }

    private static void countChar(Scanner scanner) {
        int count = 0;
            try {
                String word = scanner.nextLine();
                if(word.length()==0)
                    throw new Exception("No word enterd");

                char ch = 'a';
                for (int i = 0; i < word.length(); i++) {
                    if (word.toLowerCase().charAt(i) == 'a')
                        count++;
                }

            }catch (StringIndexOutOfBoundsException e){
                System.out.println(e.getMessage());
            }
            catch (Exception e){
                System.out.println(e.getMessage());
            }finally {
                System.out.println("Number of a's: " + count);
            }
    }

    private static void extractLargestSmallest(Scanner scanner, int minNum, int largeNum) throws Exception {
        int number;
        char ch;
        do {

            number= scanner.nextInt();
            if(number < minNum)
                minNum =number;
            else if (number> largeNum)
                largeNum =number;

            System.out.print("Do you want to exit? (y/n): ");
            ch = scanner.next().charAt(0);
            if(Character.isDigit(ch))
                throw new Exception("Enter y/n only");

        }while (Character.toLowerCase(ch)!='y');

        System.out.println("largest: "+ largeNum);
        System.out.println("Min: "+ minNum);
    }

    private static void checkEqually(int num1, int num2, int num3, int num4) throws Exception {

        if (num1 == num2 && num2 == num3 && num3 == num4) {
            System.out.println("Numbers are equal");
        } else {
            throw new Exception("Numbers are not equal");
        }
    }

    private static void charAtPos(Scanner scanner) throws Exception {
        String word= scanner.nextLine();
        System.out.println("Please enter a number");
        int num= scanner.nextInt();
        if(num<word.length() && num>=0)
            System.out.println("The charcter in the position "+ num +" is "+ word.charAt(num));
        else
            throw new Exception("The number is bigger then string length");
    }

    private static void evenOrOdd(int num) {
            try {
                if (num < 0)
                    throw new Exception("Enter positive number");
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        if(num %2==0)
            System.out.println("The number is even");
        else
            System.out.println("The number is odd");
    }

    private static double foundAvg(int count, Scanner scanner) throws Exception {
            if (count == 0)
                throw new ArithmeticException();
        double sum=0;
        for (int i = 1; i <= count; i++) {
            System.out.println("Please enter a number ");
            double num= scanner.nextDouble();
            sum+=num;
        }
        double avg=sum/ count;
        return avg;

    }
}