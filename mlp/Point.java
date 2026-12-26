public class Point {
	private float x;
	private float y;
	private int group;
	private int category[];
	
	public Point(float x, float y) {
		super();
		this.x = x;
		this.y = y;
	}
	public Point(Point p) {
		x = p.x;
		y = p.y;
	}
	
	public Point(float x, float y, int[] category) {
		super();
		this.x = x;
		this.y = y;
		this.category = category;
	}
	
	public float getX() {
		return x;
	}
	public void setX(float x) {
		this.x = x;
	}
	public float getY() {
		return y;
	}
	public void setY(float y) {
		this.y = y;
	}
	
	@Override	
	public boolean equals(Object other) {
		Point p = (Point)other;
		return x == p.x && y == p.y;
	}
	
	@Override
    public int hashCode() {
    	return ("" + x +"_" + y).hashCode();
    }
	
	public int getGroup() {
		return group;
	}
	public void setGroup(int group) {
		this.group = group;
	}
	public double distance(Point p) {
		return Math.sqrt(Math.pow(x-p.x, 2) + Math.pow(y-p.y, 2));
	}
	public void div(int i) {
		x /= i;
		y /= i;
	}
	public void add(Point p) {
		x += p.x;
		y += p.y;
		
	}
	public int[] getCategory() {
		return category;
	}
	public void setCategory(int[] category) {
		this.category = category;
	}


}
