import java.io.*;

public class CreateFiles {

	public static void main(String[] args) {
		RandomPoints randomPoints = new RandomPoints();
		
		
		pointsForSDT(randomPoints);
		writeSDT(randomPoints);
		

		
		randomPoints.clear();
		pointsForSDO(randomPoints);
		writeSDO(randomPoints);
		
	}

	private static void writeSDO(RandomPoints randomPoints) {
		try {
			PrintWriter writer = new PrintWriter(new FileOutputStream("sdoPoints.txt"));
			for(Point p : randomPoints.getPoints()) {
				writer.println(p.getX() + " " + p.getY());
			}
			writer.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	private static void writeSDT(RandomPoints randomPoints) {
    try {
        PrintWriter writer = new PrintWriter(new FileOutputStream("sdtPoints.txt"));

        for (Point p : randomPoints.getPoints()) {

            double x = p.getX();
            double y = p.getY();

            int c1 = 0, c2 = 0, c3 = 0, c4 = 0;

            // Κύκλος με κέντρο (0.5, 0.5)
            if ((x - 0.5)*(x - 0.5) + (y - 0.5)*(y - 0.5) < 0.2) {
                if (x > 0.5 && y > 0.5) c1 = 1;
                else if (x < 0.5 && y > 0.5) c2 = 1;
                else if (x > 0.5 && y < 0.5) c2 = 1;
                else c1 = 1;
            }

            // Κύκλος με κέντρο (1.5, 0.5)
            else if ((x - 1.5)*(x - 1.5) + (y - 0.5)*(y - 0.5) < 0.2) {
                if (x > 1.5 && y > 0.5) c1 = 1;
                else if (x < 1.5 && y > 0.5) c2 = 1;
                else if (x > 1.5 && y < 0.5) c2 = 1;
                else c1 = 1;
            }

            // Κύκλος με κέντρο (0.5, 1.5)
            else if ((x - 0.5)*(x - 0.5) + (y - 1.5)*(y - 1.5) < 0.2) {
                if (x > 0.5 && y > 1.5) c1 = 1;
                else if (x < 0.5 && y > 1.5) c2 = 1;
                else if (x > 0.5 && y < 1.5) c2 = 1;
                else c1 = 1;
            }

            // Κύκλος με κέντρο (1.5, 1.5)
            else if ((x - 1.5)*(x - 1.5) + (y - 1.5)*(y - 1.5) < 0.2) {
                if (x > 1.5 && y > 1.5) c1 = 1;
                else if (x < 1.5 && y > 1.5) c2 = 1;
                else if (x > 1.5 && y < 1.5) c2 = 1;
                else c1 = 1;
            }

            // Εκτός κύκλων → C3 ή C4
            else if ((x - 1)*(y - 1) > 0) {
                c3 = 1;
            }
            else {
                c4 = 1;
            }

            // Γράψιμο στο αρχείο (x y c1 c2 c3 c4)
            writer.println(x + " " + y + " " + c1 + " " + c2 + " " + c3 + " " + c4);
        }

        writer.close();

    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
}


	private static void pointsForSDT(RandomPoints randomPoints) {
		Point xrange = new Point(0, 2);
		Point yrange = new Point(0, 2);
		randomPoints.addPoints(xrange, yrange, 8000);
	}

	private static void pointsForSDO(RandomPoints randomPoints) {

    // 1) 150 σημεία στο [0.75,1.25] x [0.75,1.25]
    randomPoints.addPoints(
            new Point(0.75f, 1.25f),
            new Point(0.75f, 1.25f),
            150
    );

    // 2) 150 σημεία στο [0,0.5] x [0,0.5]
    randomPoints.addPoints(
            new Point(0f, 0.5f),
            new Point(0f, 0.5f),
            150
    );

    // 3) 150 σημεία στο [0,0.5] x [1.5,2]
    randomPoints.addPoints(
            new Point(0f, 0.5f),
            new Point(1.5f, 2f),
            150
    );

    // 4) 150 σημεία στο [1.5,2] x [0,0.5]
    randomPoints.addPoints(
            new Point(1.5f, 2f),
            new Point(0f, 0.5f),
            150
    );

    // 5) 150 σημεία στο [1.5,2] x [1.5,2]
    randomPoints.addPoints(
            new Point(1.5f, 2f),
            new Point(1.5f, 2f),
            150
    );

    // 6) 75 σημεία στο [0.6,0.8] x [0,0.4]
    randomPoints.addPoints(
            new Point(0.6f, 0.8f),
            new Point(0f, 0.4f),
            75
    );

    // 7) 75 σημεία στο [0.6,0.8] x [1.6,2]
    randomPoints.addPoints(
            new Point(0.6f, 0.8f),
            new Point(1.6f, 2f),
            75
    );

    // 8) 75 σημεία στο [1.2,1.4] x [0,0.4]
    randomPoints.addPoints(
            new Point(1.2f, 1.4f),
            new Point(0f, 0.4f),
            75
    );

    // 9) 75 σημεία στο [1.2,1.4] x [1.6,2]
    randomPoints.addPoints(
            new Point(1.2f, 1.4f),
            new Point(1.6f, 2f),
            75
    );

    // 10) 150 σημεία θορύβου στο [0,2] x [0,2]
    randomPoints.addPoints(
            new Point(0f, 2f),
            new Point(0f, 2f),
            150
    );
}
}
