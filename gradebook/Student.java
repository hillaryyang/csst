package gradebook;

import java.util.Arrays;

public class Student {
	private String name;
	private int[] scores;

    public Student(String n, int[] s) {
        name = n;
        scores = new int[s.length];
        for (int i = 0; i < s.length; i++) {
            scores[i] = s[i];
        }
    }

    public double getAverage() {
        int sum = 0, n = scores.length;
        for (int i : scores) sum += i;
        return (double) sum / n;
    }

    public String getGrade() {
        double avg =  getAverage();
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    public int[] getScores() {
        return scores;
    }

    public String toString() {
        String ans = "";
        ans += name + "\n";
        ans += "Scores: " + Arrays.toString(scores) + "\n";
        ans += "Average: " + getAverage() + "\n";
        ans += "Letter Grade: " + getGrade();
        return ans;
    }
}