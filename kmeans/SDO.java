import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.io.*;

public class SDO {
	public static void main(String[] args) {
		HashSet<Point> points = readSDO();
    int K[] = {3, 5, 7, 9, 11, 13};
		ArrayList<KMeans> kmeansBestAll = new ArrayList<KMeans>();
		for(int k = 0; k < K.length; k++) {
			System.out.println("K = " + K[k]);
			KMeans kmeansBest = null;
			for(int i = 0; i < 50; i++) {
				KMeans kmeans = new KMeans(points, K[k]);
				kmeans.kmeans();
				if(kmeansBest == null || kmeans.getError() < kmeansBest.getError()) {
					kmeansBest = kmeans;
				}
				System.out.println("\t" + i + ": " + kmeans.getError());
			}
			kmeansBestAll.add(kmeansBest);
			System.out.println("\t" +"Best: " + kmeansBest.getError());
		}
		writeSDO(kmeansBestAll);
	}

	private static void writeSDO(ArrayList<KMeans> kmeansBestAll) {

    for (int i = 0; i < kmeansBestAll.size(); i++) {

        KMeans kmeans = kmeansBestAll.get(i);
        int K = kmeans.getK();
        Point[] centers = kmeans.getCenters();

        try {
            PrintWriter writer =
                    new PrintWriter(new FileOutputStream(K + "_centers.txt"));

            // Αποθήκευση σφάλματος για το καλύτερο run
            writer.println("error = " + kmeans.getError());

            // Αποθήκευση κέντρων
            for (Point p : centers) {
                writer.println(p.getX() + " " + p.getY());
            }

            writer.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}


	private static HashSet<Point> readSDO() {
		HashSet<Point> points = new HashSet<Point>();
		
		try {
			Scanner scanner = new Scanner(new FileInputStream("sdoPoints.txt"));
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] tokens = line.split(" ");
				float x = Float.parseFloat(tokens[0]);
				float y = Float.parseFloat(tokens[1]);
				Point p = new Point(x, y);
				points.add(p);
			}
			scanner.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return points;
	}
	

}
