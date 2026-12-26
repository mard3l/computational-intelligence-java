import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class SDT3 {

    public static void main(String[] args) {

        ArrayList<Point> trainPoints = new ArrayList<Point>();
        ArrayList<Point> testPoints = new ArrayList<Point>();

        read(trainPoints, testPoints);

		int H1 = 20;                       
		int H2 = 20;                       
		int H3 = 20;                       
		int B = trainPoints.size() / 20;   

		int typeH1 = 1;                    
		int typeH2 = 1;                    
		int typeH3 = 1;                    

        MLP3 mlp = new MLP3(
            H1, H2, H3, B,
            trainPoints, testPoints,
            typeH1, typeH2, typeH3
        );

        mlp.mlp();   
    }   

    private static void read(ArrayList<Point> trainPoints,
                             ArrayList<Point> testPoints) {

        int i = 0;

        try {
            Scanner scanner = new Scanner(new FileInputStream("sdtPoints.txt"));
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                String[] toks = line.split(" ");

                int[] category = new int[4];
                for (int j = 0; j < 4; j++) {
                    category[j] = Integer.parseInt(toks[j + 2]);
                }

                Point p = new Point(
                        Float.parseFloat(toks[0]),
                        Float.parseFloat(toks[1]),
                        category
                );

                if (i % 2 == 0)
                    trainPoints.add(p);
                else
                    testPoints.add(p);

                i++;
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }   

}       

