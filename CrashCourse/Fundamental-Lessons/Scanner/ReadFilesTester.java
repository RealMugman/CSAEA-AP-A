import java.io.IOException;
public class ReadFilesTester {
    public static void main(String[] args) throws IOException{

        // ReadFiles.printFirstRecord("grades.txt");
        // ReadFiles.printAllLines("grades.txt");

        // ReadFiles.fileContains("lorem.txt", "dolore");

        // ReadFiles.countLines("grades.txt");
        // ReadFiles.countTokens("lorem.txt");
        // ReadFiles.countTokensLongerThan("lorem.txt", 3);
        
        // ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");

        // ReadFiles.averageScore(scores);
        ReadFiles.receiptTotal("microcenter.txt");
        ReadFiles.deadParts("bench.txt", "motor");

    }
}
