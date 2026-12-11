import java.util.Scanner;
void main() {
    Scanner sc = new Scanner(System.in);

    String[] words = {"APPLE", "HAMBURGER", "BREAD", "HONEY", "NOODLES"};
    int i = (int) (Math.random() * words.length);
    String word = words[i];
    int score = 0;
    int attempts = 6;
    String guessed = "";

    boolean[] revealed = new boolean[word.length()];
   while(true) {
       for (int u = 0; u < word.length(); u++) {
           if (revealed[u]) {
               System.out.print(word.charAt(u) + " ");
           } else {
               System.out.print("_ ");
           }
       }
       System.out.println();

       System.out.print("Guess:");
       String input = sc.nextLine();
       if (input.length() != 1 ) {
           System.out.println("Try again");
           continue;
       }
       char letter = input.charAt(0);
       if(letter < 'A' || letter > 'Z'){
           System.out.println("Try again");
           continue;
       }

       if(guessed.indexOf(letter) != -1){
           System.out.println("Repeated letter");
           continue;
       } else{
           guessed += letter;
       }
       System.out.println();

       int found = 0;
       for(int u = 0; u < word.length(); u++){
           if(word.charAt(u) == letter){
               revealed[u] = true;
               found++;
           }
       }
       if(found > 0 ){
           score += 10 * found;
       } else {
           attempts--;
       }
       System.out.println("Found: " + found);
       System.out.println("Scores: " + score);
       System.out.println("Attempts: " + attempts);

       boolean allRevealed = true;
       for(int u = 0; u < revealed.length; u++) {
           if (!revealed[u]) {
               allRevealed = false;
           }
       }
           if(allRevealed){
               System.out.println("You win");
               System.out.println("Scores: " + score);
               System.out.println("Word was: " + word);
               break;
           }

       if(attempts == 0){
           System.out.println("You lost");
           System.out.println("Scores: " + score);
           System.out.println("Word was: " + word);
           break;
       }
   }
    sc.close();
}
