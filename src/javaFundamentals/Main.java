package javaFundamentals;

import java.util.Scanner;

public class Main {

    Scanner inputReader = new Scanner(System.in);

    void main(){
//        Two Sum Method Call
        twoSum();

//        Is Palindrome Method Call
        System.out.println(isPalindrome());

//        Single Number in Array by use XOR Call
        System.out.println(singleNumberByXOR());

//    Fizz & Buzz Call
        fizzAndBuzz();

//        Reverse an Array Call
        reverseArray();

//        Max And Min Number In Array
        maxMinNumber();


    }

    public void twoSum(){
        int [] arrayInput = {4,1,2,5};
        int target = 9;

        for (int i=0; i<arrayInput.length; i++){
            for (int j=i+1; j<arrayInput.length; j++){
                if (arrayInput[i] + arrayInput[j] == target){
                    System.out.println("["+i+", "+j+"]");
                }
            }
        }

    }

    public boolean isPalindrome() {
        int inputNumber = inputReader.nextInt();
        int reverseNumber=0,temp=inputNumber;
        while (temp>0){
            reverseNumber=reverseNumber*10 + temp%10;
            temp /=10;
        }
        if (reverseNumber == inputNumber){
            return true;
        }else {
            return false;
        }
    }

    public static int singleNumberByXOR(){
        int [] inputArray = {4,1,2,1,2};
        int expectedNumber=0;

        for (int i=0; i<inputArray.length; i++){
            expectedNumber ^= inputArray[i];
        }
        return expectedNumber;
    }

    public void fizzAndBuzz(){
        int boundaryNumber = inputReader.nextInt();

        for (int i=1; i<=boundaryNumber; i++){
            if (i % 3==0 && i % 5 ==0){
                System.out.print("FizzBuzz ");
            } else if (i % 3==0) {
                System.out.print("Fizz ");
            }else if (i % 5==0) {
                System.out.print("Buzz ");
            }else{
                System.out.print(i + " ");
            }
        }

    }

    public void reverseArray(){
        int sizeOfInputArray = inputReader.nextInt();
        int [] inputArray = new int[sizeOfInputArray];

        for (int i=0; i<sizeOfInputArray; i++){
            inputArray[i] = inputReader.nextInt();
        }

        int [] reversedArray = new int[sizeOfInputArray];

        for (int i=0; i<sizeOfInputArray; i++){
            reversedArray[i] = inputArray[sizeOfInputArray-1-i];
        }

        System.out.print("[");
        for (int i=0; i<reversedArray.length; i++){
            System.out.print(reversedArray[i]);
            if (i < reversedArray.length-1){
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    public void maxMinNumber(){
        int sizeOfInputArray = inputReader.nextInt();
        int [] inputArray = new int[sizeOfInputArray];

        for (int i=0; i<sizeOfInputArray; i++){
            inputArray[i] = inputReader.nextInt();
        }

        int maxNumber = inputArray[0], indexOfMax=0;
        int minNumber = inputArray[0], indexOfMin=0;

        for (int i=0; i<sizeOfInputArray; i++){
            if (maxNumber < inputArray[i]){
                maxNumber = inputArray[i];
                indexOfMax = i;
            }
            if (minNumber > inputArray[i]){
                minNumber = inputArray[i];
                indexOfMin = i;
            }
        }

        System.out.println("Max: " + maxNumber + " at index: " + indexOfMax);
        System.out.println("Min: " + minNumber + " at index: " + indexOfMin);

    }




}
