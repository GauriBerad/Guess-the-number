/*
     Create a class game , which allow user to play "guess the number"
     suppose the number is 10, and user has to guess the number
     if the user guesses the number, then print "you guessed it right"
     if the user guesses the number less than 10, then print "guess a higher number"
     if the user guesses the number greater than 10, then print "guess a lower number"
    Game should have the following methods:
        1. Constructor to generate the random number
        2. takeUser Input() to take a user input of number
        3. isCorrectNumber() to detect whether the number entered by the user is true
        4. getter and setter for noofGuesses
        Use properties such as noofGuesses(int), etc to get this task done!
        */
package company;
import java.util.Scanner;
import java.util.Random;
class game{
    int num;
    int input;
    int noofGuesses=0;
    public int getnoofGuess(){
        return  noofGuesses;
    }
    public void setnoofGuess(int noofGuesses ){
        this.noofGuesses=noofGuesses;
    }
    
    game(){
        Random rand=new Random();
        this.num=rand.nextInt(100);
    }
    
    private static Scanner sc = new Scanner(System.in);
    public void takeUserInput(){
        System.out.println("Guess the number ");
        input = sc.nextInt();
    }
    
    public boolean IsCorrectNumber(){
        noofGuesses++;
        if(input==num){
            System.out.format("Yes you guessed it right, it was %d\nYou guessed it in %d attempts \n",num,noofGuesses);
            return true;
        }
        else if(input<num){
            System.out.println("too less..");
        }
        else if(input>num){
            System.out.println("too big..");
        }
        return false;
        }
    }

    

public class guess_no {
    public static void main(String[] args) {
        game g = new game();
        boolean b = false;
        while (!b) {
            g.takeUserInput();
            b = g.IsCorrectNumber();
            System.out.println(b);
        }
    }
}
   