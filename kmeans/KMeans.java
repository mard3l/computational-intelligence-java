import java.util.HashSet;
import java.util.Random;

public class KMeans {
	private HashSet<Point> points;
	private int K;
	private Point centers[];
	private Point oldCenters[];
	private boolean changed = true;
	private double error;
	private int count[];
	
	public KMeans(HashSet<Point> points, int K) {
		super();
		this.points = points;
		this.K = K;
		centers = new Point[K];
		oldCenters = new Point[K];
		count = new int[K];
	}
	
	public void kmeans() {
		for(Point p : points) {
			p.setGroup(-1);
		}
		pickCenters();
		while(changed) {
			changeCenters();
			calculateNewCenters();
		}
	}
	
	private void calculateNewCenters() {
		changed = false;
		error = 0;
		for(Point p : points) {
			int g = newGroup(p);
			if(p.getGroup() != g) {
				changed = true;
				p.setGroup(g);
			}
			
		}
		
		for(int i = 0; i < K; i++) {
			if(count[i] > 0) {
				centers[i].div(count[i]);
			} else {
				centers[i].setX(oldCenters[i].getX());
				centers[i].setY(oldCenters[i].getY());
			}
		}
	}

	private int newGroup(Point p) {
		double minD = p.distance(oldCenters[0]);
		int g = 0;
		for(int i = 1; i < K; i++) {
			double d = p.distance(oldCenters[i]);
			if(d < minD) {
				minD = d;
				g = i;
			}
		}
		error += minD;
		count[g]++;
		centers[g].add(p);
		return g;
	}

	private void changeCenters() {
		for(int i = 0; i < K; i++) {
			oldCenters[i].setX(centers[i].getX());
			oldCenters[i].setY(centers[i].getY());
			centers[i].setX(0);
			centers[i].setY(0);
			count[i] = 0;
		}
	}

	public void pickCenters() {
		Random random = new Random();
		HashSet<Integer> positions = new HashSet<Integer>();
		while(positions.size() < K) {
			int n = random.nextInt(points.size());
			positions.add(n);
		}
		
		int i = 0;
		int k = 0;
		for(Point p : points) {
			if(positions.contains(i)) {
				centers[k] = new Point(p);
				oldCenters[k] = new Point(p);
				k++;
				if(k == K)
					break;
			}
			i++;
		}
	}

	public HashSet<Point> getPoints() {
		return points;
	}

	public void setPoints(HashSet<Point> points) {
		this.points = points;
	}

	public int getK() {
		return K;
	}

	public void setK(int k) {
		K = k;
	}

	public Point[] getCenters() {
		return centers;
	}

	public void setCenters(Point[] centers) {
		this.centers = centers;
	}

	public Point[] getOldCenters() {
		return oldCenters;
	}

	public void setOldCenters(Point[] oldCenters) {
		this.oldCenters = oldCenters;
	}

	public boolean isChanged() {
		return changed;
	}

	public void setChanged(boolean changed) {
		this.changed = changed;
	}

	public double getError() {
		return error;
	}

	public void setError(double error) {
		this.error = error;
	}

	public int[] getCount() {
		return count;
	}

	public void setCount(int[] count) {
		this.count = count;
	}
	
	
	
}
