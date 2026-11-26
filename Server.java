import java.io.*;
import java.net.*;
import java.nio.file.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6789);
        Socket s = ss.accept();

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        String usn = in.readUTF();
        String result = "USN not found";

        for (String line : Files.readAllLines(Paths.get("marks.txt"))) {
            String[] p = line.split(" ");

            if (p[0].equals(usn)) {
                int total = 0;
                int points = 0;
                boolean pass = true;
                int subjects = p.length - 2;

                for (int i = 2; i < p.length; i++) {
                    int x = Integer.parseInt(p[i]);
                    total += x;
                    points += gradePoint(x);
                    if (x < 40) pass = false;
                }

                double percent = (double) total / subjects;
                double sgpa = (double) points / subjects;

                result = "Name: " + p[1]
                        + "\nTotal: " + total + "/" + (subjects * 100)
                        + "\nPercentage: " + String.format("%.2f", percent) + "%"
                        + "\nSGPA: " + String.format("%.2f", sgpa)
                        + "\nResult: " + (pass ? "PASS" : "FAIL");
            }
        }

        out.writeUTF(result);

        s.close();
        ss.close();
    }

    static int gradePoint(int m) {
        if (m >= 90) return 10;
        if (m >= 80) return 9;
        if (m >= 70) return 8;
        if (m >= 60) return 7;
        if (m >= 50) return 6;
        if (m >= 40) return 5;
        return 0;
    }
}
