import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException{
        // Scanner s = new Scanner(System.in);
        // System.out.println("Enter a name and score");

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " Scored a " + score);
        s.close();
    }
    public static void printAllLines(String filename) throws IOException{

        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            System.out.println(s.nextLine());
        }
        s.close();
    }
    /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */
    public static boolean fileContains(String filesname, String target) throws IOException {
        Scanner s = new Scanner(new File(filesname));
        boolean found = false;

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            }
            else {
                found = false;
            }
        }
        s.close();
        return found; 
    }
    public static int countLines(String filename) throws IOException{
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while(s.hasNext()) {
            s.nextLine(); // reads line and doesn't return anything.
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }
    public static int countTokens(String filename) throws IOException{
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while(s.hasNext()) {
            s.next(); // reads Tokens and moves cursor. 
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }
    public static int countTokensLongerThan(String filename, int minLength) throws IOException{
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while(s.hasNext()) {
            String token = s.next(); 
            if (token.length() > minLength) {
                count++;
            }
         s.close();
        System.out.println(count);
        
    }
    return count;
    }

    /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * 
    */
public static String topStudent(String filename) throws IOException{
    Scanner s = new Scanner(new File(filename));
    String best = "";
    int max = Integer.MIN_VALUE;
    while (s.hasNext()) {
        String name = s.next();
        int score = s.nextInt();
        if(score > max) {
            max = score;
            best = name;
        }
    }
    s.close();
    return best;
   }
   public static void printRecords(String filename) throws IOException{
    Scanner s = new Scanner(new File(filename));

    while (s.hasNext()) {
        String line = s.nextLine();
        String[] parts = line.split(" ");

        String name = parts[0];
        int score = Integer.parseInt(parts[1]);
        System.out.println(name + " -> " + score + 3 + " with Curve");
    }
    s.close();
   }
   public static ArrayList<Integer> readScores(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));

        ArrayList<Integer> scores = new ArrayList<>();

    while (s.hasNext()) {
        s.next();
        scores.add(s.nextInt());
    }
    s.close();
    System.out.println(scores);
    return scores;
   }
//    public static double averageScore(ArrayList<Integer> scores) {
//     int sum = 0;

//     for (int score : scores) {
//         sum += scores;
//     }
//     System.out.println((double) sum / scores.size());
    
//    }
   public static ArrayList<String> passing(String filename, int cutoff) throws IOException{
    Scanner s = new Scanner(new File(filename));
    ArrayList<String> passed = new ArrayList<>();

    while (s.hasNext()) {
        String line = s.nextLine();
        String[] part = line.split(" ");
        String name = part[0];
        int score = Integer.parseInt(part[1]);

        if ( score >= cutoff) {
            passed.add(name);
        }
       }
    s.close();
    System.out.println(passed);
    return passed;
   }
   public static double receiptTotal(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    double total = 0.0;

    while (s.hasNext()) {
        String item = s.next();
        double cost = s.nextDouble();
        int quant = s.nextInt();
        
        total += (quant * cost);
    }
    s.close();
    System.out.println("Total = " + total);
    return total;
   }

   public static ArrayList<String> deadParts(String filename, String category) throws IOException {
    Scanner s = new Scanner(new File(filename));
    ArrayList<String> parts = new ArrayList<>();

    while (s.hasNext()) {
        String item = s.next();
        String type = s.next();
        boolean status = s.nextBoolean();

        if (status = true) {
            System.out.println(item + " [ " + type + " ] " + "ok");
        }
        else {
            System.out.println(item + " [ " + type + " ] " + "Dead");
            parts.add(item);
        }
    }

    s.close();
    System.out.println(parts);
    return parts;
   }

}