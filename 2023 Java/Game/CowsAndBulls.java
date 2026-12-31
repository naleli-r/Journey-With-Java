//Naleli Ramashamole
//Cows and Bulls class
//20 September 2023


import java.util.*;
public class CowsAndBulls {
 

 public final static int NUM_DIGITS = 4;
 public final static int MAX_VALUE = 9876;
 public final static int MIN_VALUE = 1234;
 public final static int MAX_GUESSES = 10;
 private final static int[] mysTNumber = new int[NUM_DIGITS];
 private int[] guess = new int[NUM_DIGITS];
 private int guesses = MAX_GUESSES;
 private int cows;
 private int bulls; 
 private int num; 
 
 // CONSTRUCTORS
 public CowsAndBulls(int seed) {
   NumberPicker rng = new NumberPicker(seed, 1, 9);
   for (int i=0; i<4; i++) {
   mysTNumber[i] = rng.nextInt(); 
 
   } 
 }
 
 public int guessesRemaining() {
   return guesses;
 }
 
 public Result guess(int guessNumber) {
   cows = 0;
   bulls = 0;
 
   for (int i=3; i>=0; i--) {
   guess[i] = guessNumber%10;
   guessNumber = guessNumber/10;
 }
   for (int i=0; i<4; i++) {
   if (guess[i] == mysTNumber[i]) {
   bulls++;
   }
 }
 
   for (int i=0; i<4; i++) {
   for (int k=0; k<4; k++) {
   if (guess[k] == mysTNumber[i]) {
   cows++;
   }
  }
 }
   cows = cows - bulls;
   guesses--;
 
   Result r = new Result(cows, bulls);
   return r;
 }
 
 public int giveUp() {
   num = (mysTNumber[0]*1000) + (mysTNumber[1]*100) + (mysTNumber[2]*10) +  (mysTNumber[3]*1);

   return num;
 }
 
 public boolean gameOver() {
   if ((guesses==0) || (bulls==4) || (guess==mysTNumber)) {
   return true;
 }
   else {
   return false;
 }
 }
} 