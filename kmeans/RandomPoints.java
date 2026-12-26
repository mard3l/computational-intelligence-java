import java.util.HashSet;
import java.util.Random;

public class RandomPoints {
	private HashSet<Point> points = new HashSet<Point>();
	private Random random = new Random();
	
	public void clear() {
		points.clear();
	}
	
	public void addPoints(Point xrange, Point yrange, int num) {
		int oldSize = points.size();
		int newSize = oldSize + num;
		
		while(points.size() < newSize) {
			Point p = newPoint(xrange, yrange);
			points.add(p);
		}
	}

	private Point newPoint(Point xrange, Point yrange) {
		float x = random.nextFloat()*(xrange.getY() - xrange.getX()) + xrange.getX();
		float y = random.nextFloat()*(yrange.getY() - yrange.getX()) + yrange.getX();
		return new Point(x, y);
	}

	public HashSet<Point> getPoints() {
		return points;
	}

	public void setPoints(HashSet<Point> points) {
		this.points = points;
	}
	
	
}
