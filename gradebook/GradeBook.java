package gradebook;
import java.io.*;
import java.util.*;

public class GradeBook {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("grade_data.txt");
        Scanner r = new Scanner(f);
        int n = r.nextInt();
        r.nextLine();

        Student stus[] = new Student[15];
        int idx = 0;

        while (n-- > 0) {
            String line = r.nextLine();
            String[] w = line.split("\\s+");
            String name = w[0];

            int scores[] = new int[5];
            for (int i = 1; i < w.length; i++) scores[i - 1] =  Integer.parseInt(w[i]);

            Student s = new Student(name, scores);
            stus[idx] = s; idx++;
        }

        int totalSum = 0, totalCt = 0;
        for (Student s : stus) {
            for (int score : s.getScores()) {
                totalSum += score;
                totalCt++;
            }
        }
        double courseAvg = totalSum/totalCt;

        try {
            FileWriter o = new FileWriter("gradebook.txt");
            for (int i = 0; i < stus.length; i++) o.write(stus[i].toString() + "\n");
            o.write("Course Average: " + courseAvg);
            o.close();
        } catch (IOException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
        }
    }
}