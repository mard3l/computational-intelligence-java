import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

public class MLP3 {
	private int K = 4;
	private int d = 2;
	
	private int H1;
	private int H2;
	private int H3;
	
	private int typeH1;
  private int typeH2;
  private int typeH3;
	float n = (float)0.005;
	
	private int B;	
	
	private float[] y0; 
	private float[][] w1;
	private float[] b1;
	private float[] u1;
	private float[] y1;
	private float[] d1;
	private float[][] dEw1;
	private float[] dEb1;
	private float[][] w2;
	private float[] b2;
	private float[] u2;
	private float[] y2;
	private float[] d2;
	private float[][] dEw2;
	private float[] dEb2;
	private float[][] w3;
	private float[] b3;
	private float[] u3;
	private float[] y3;
	private float[] d3;
	private float[][] dEw3;
	private float[] dEb3;
	private float[][] w4;
	private float[] b4;
	private float[] u4;
	private float[] y4;
	private float[] d4;
	private float[][] dEw4;
	private float[] dEb4;

	private ArrayList<Point> trainPoints;
	private ArrayList<Point> testPoints;
	private Random random = new Random();
	
  public MLP3(int H1, int H2, int H3, int B,
            ArrayList<Point> trainPoints,
            ArrayList<Point> testPoints,
            int typeH1, int typeH2, int typeH3) {

    this.H1 = H1;
    this.H2 = H2;
    this.H3 = H3;

    // τύποι ενεργοποίησης ανά κρυμμένο επίπεδο
    this.typeH1 = typeH1;   // 1ο κρυμμένο
    this.typeH2 = typeH2;   // 2ο κρυμμένο
    this.typeH3 = typeH3;   // 3ο κρυμμένο

    this.B = B;

    this.y0 = new float[d];

    // 1ο κρυμμένο επίπεδο
    this.w1 = new float[H1][d];
    this.b1 = new float[H1];
    this.u1 = new float[H1];
    this.y1 = new float[H1];
    this.d1 = new float[H1];
    this.dEw1 = new float[H1][d];
    this.dEb1 = new float[H1];

    // 2ο κρυμμένο επίπεδο
    this.w2 = new float[H2][H1];
    this.b2 = new float[H2];
    this.u2 = new float[H2];
    this.y2 = new float[H2];
    this.d2 = new float[H2];
    this.dEw2 = new float[H2][H1];
    this.dEb2 = new float[H2];

    // 3ο κρυμμένο επίπεδο
    this.w3 = new float[H3][H2];
    this.b3 = new float[H3];
    this.u3 = new float[H3];
    this.y3 = new float[H3];
    this.d3 = new float[H3];
    this.dEw3 = new float[H3][H2];
    this.dEb3 = new float[H3];

    // επίπεδο εξόδου
    this.w4 = new float[K][H3];
    this.b4 = new float[K];
    this.u4 = new float[K];
    this.y4 = new float[K];
    this.d4 = new float[K];
    this.dEw4 = new float[K][H3];
    this.dEb4 = new float[K];

    this.trainPoints = trainPoints;
    this.testPoints = testPoints;

    initWeights();
    init();
}

	
	
	private float g(float u, int type) {
    if (type == 1) {           // tanh
        return (float) Math.tanh(u);
    } 
    else if (type == 2) {      // logistic
        return (float)(1.0 / (1.0 + Math.exp(-u)));
    } 
    else {                     // ReLU
        return (u > 0) ? u : 0;
    }
}

private float g1(float u, int type) {
    if (type == 1) {           // tanh'
        float t = (float) Math.tanh(u);
        return 1 - t * t;
    } 
    else if (type == 2) {      // logistic'
        float s = (float)(1.0 / (1.0 + Math.exp(-u)));
        return s * (1 - s);
    } 
    else {                     // ReLU'
        return (u > 0) ? 1 : 0;
    }
}
	
	private void initWeights() {
		for(int i = 0; i < H1; i++){
	        b1[i] = 2*random.nextFloat() - 1;
	        for(int j = 0; j < d; j++){
	            w1[i][j] = 2*random.nextFloat() - 1;
	        }
	    }

	    for(int i = 0; i < H2; i++){
	        b2[i] = 2*random.nextFloat() - 1;
	        for(int j = 0; j < H1; j++){
	            w2[i][j] = 2*random.nextFloat() - 1;
	        }
	    }

	    for(int i = 0; i < H3; i++){
	        b3[i] = 2*random.nextFloat() - 1;
	        for(int j = 0; j < H2; j++){
	            w3[i][j] = 2*random.nextFloat() - 1;
	        }
	    }
	    
	    for(int i = 0; i < K; i++){
	        b4[i] = 2*random.nextFloat() - 1;
	        for(int j = 0; j < H3; j++){
	            w4[i][j] = 2*random.nextFloat() - 1;
	        }
	    }
	}
	private void forward_pass(Point p, float[] y) {

    int i, j;

    // ----------- Επίπεδο εισόδου -----------
    y0[0] = p.getX();
    y0[1] = p.getY();

    // ----------- 1ο κρυμμένο επίπεδο -----------
    for (i = 0; i < H1; i++) {
        u1[i] = 0;
        for (j = 0; j < d; j++) {
            u1[i] += w1[i][j] * y0[j];
        }
        u1[i] += b1[i];

        // ενεργοποίηση 1ου κρυμμένου
        y1[i] = g(u1[i], typeH1);
    }

    // ----------- 2ο κρυμμένο επίπεδο -----------
    for (i = 0; i < H2; i++) {
        u2[i] = 0;
        for (j = 0; j < H1; j++) {
            u2[i] += w2[i][j] * y1[j];
        }
        u2[i] += b2[i];

        // ενεργοποίηση 2ου κρυμμένου
        y2[i] = g(u2[i], typeH2);
    }

    // ----------- 3ο κρυμμένο επίπεδο -----------
    for (i = 0; i < H3; i++) {
        u3[i] = 0;
        for (j = 0; j < H2; j++) {
            u3[i] += w3[i][j] * y2[j];
        }
        u3[i] += b3[i];

        // ενεργοποίηση 3ου κρυμμένου
        y3[i] = g(u3[i], typeH3);
    }

    // ----------- Επίπεδο εξόδου (logistic) -----------
    for (i = 0; i < K; i++) {
        u4[i] = 0;
        for (j = 0; j < H3; j++) {
            u4[i] += w4[i][j] * y3[j];
        }
        u4[i] += b4[i];

        y4[i] = (float)(1.0 / (1.0 + Math.exp(-u4[i])));
        y[i] = y4[i];
    }
}

	private void findErrors(float[] y, int[] category) {

        for (int i = 0; i < K; i++)
            d4[i] = y[i] * (1 - y[i]) * (y[i] - category[i]);

        for (int i = 0; i < H3; i++) {
            float sum = 0;
            for (int j = 0; j < K; j++)
                sum += w4[j][i] * d4[j];
            d3[i] = g1(u3[i], typeH3) * sum;
        }

        for (int i = 0; i < H2; i++) {
            float sum = 0;
            for (int j = 0; j < H3; j++)
                sum += w3[j][i] * d3[j];
            d2[i] = g1(u2[i], typeH2) * sum;
        }

        for (int i = 0; i < H1; i++) {
            float sum = 0;
            for (int j = 0; j < H2; j++)
                sum += w2[j][i] * d2[j];
            d1[i] = g1(u1[i], typeH1) * sum;
        }
    }
	
	private void findDiffs() {
		for(int i = 0; i < H1; i++){
	        dEb1[i] += d1[i];
	        for(int j = 0; j < d; j++){
	            dEw1[i][j] += d1[i]*y0[j];
	        }
	    }

	    for(int i = 0; i < H2; i++){
	        dEb2[i] += d2[i];
	        for(int j = 0; j < H1; j++){
	            dEw2[i][j] += d2[i]*y1[j];
	        }
	    }

		for(int i = 0; i < H3; i++){
	        dEb3[i] += d3[i];
	        for(int j = 0; j < H2; j++){
	            dEw3[i][j] += d3[i]*y2[j];
	        }
	    }
	    for(int i = 0; i < K; i++){
	        dEb4[i] += d4[i];
	        for(int j = 0; j < H3; j++){
	            dEw4[i][j] += d4[i]*y3[j];
	        }
	    }
	}
	private void backprop(Point p){
	    float y[] = new float[K];
	    int[] category = p.getCategory();

	    forward_pass(p, y);
	    
	    findErrors(y, category);
	    
	    findDiffs();	    
	}

	private void update() {

    int i, j;

    // ----------- Επίπεδο 4 (Έξοδος) -----------
    for (i = 0; i < K; i++) {
        b4[i] -= n * dEb4[i];
        for (j = 0; j < H3; j++) {
            w4[i][j] -= n * dEw4[i][j];
        }
    }

    // ----------- Επίπεδο 3 -----------
    for (i = 0; i < H3; i++) {
        b3[i] -= n * dEb3[i];
        for (j = 0; j < H2; j++) {
            w3[i][j] -= n * dEw3[i][j];
        }
    }

    // ----------- Επίπεδο 2 -----------
    for (i = 0; i < H2; i++) {
        b2[i] -= n * dEb2[i];
        for (j = 0; j < H1; j++) {
            w2[i][j] -= n * dEw2[i][j];
        }
    }

    // ----------- Επίπεδο 1 -----------
    for (i = 0; i < H1; i++) {
        b1[i] -= n * dEb1[i];
        for (j = 0; j < d; j++) {
            w1[i][j] -= n * dEw1[i][j];
        }
    }
}


	void init(){
	    int i, j;
	    
	    for(i = 0; i < H1; i++){
	        dEb1[i] = 0;
	        for(j = 0; j < d; j++){
	            dEw1[i][j] = 0;
	        }
	    }
	
	    for(i = 0; i < H2; i++){
	        dEb2[i] = 0;
	        for(j = 0; j < H1; j++){
	            dEw2[i][j] = 0;
	        }
	    }
	
	    for(i = 0; i < H3; i++){
	        dEb3[i] = 0;
	        for(j = 0; j < H2; j++){
	            dEw3[i][j] = 0;
	        }
	    }
	    

	    for(i = 0; i < K; i++){
	        dEb4[i] = 0;
	        for(j = 0; j < H3; j++){
	            dEw4[i][j] = 0;
	        }
	    }
	    
	}
	
	void gradient_descent(){
	    int epoch = 0;
	    float y[] = new float[K];
	    float error = 0, errorNew=0;
	    int i,j;
	    
	    while((epoch < 800 || Math.abs(error - errorNew) > 0.01) && epoch < 2000){
	        error = errorNew;
	        
	        for(i = 0; i < trainPoints.size(); i++){
	            backprop(trainPoints.get(i));
	            if(i % B == B-1){
	               update(); 
	               init();
	            }
	        }
	        
	        errorNew = 0;
	        for(i = 0; i < trainPoints.size(); i++){
	            forward_pass(trainPoints.get(i),y);
	            
	            for(j = 0; j < K; j++){
	                errorNew += Math.pow(y[j] - (float)trainPoints.get(i).getCategory()[j], 2);
	            }
	        }
	        errorNew /= 2.0;
	        
	        epoch++;
	        System.out.println("After " + epoch + " epochs the error is " + errorNew);

	    }
	}

	private void test(){
	    int i,j;
	    float y[] = new float[K];
	    int c;
	    int count = 0;
	    
		try {
			PrintWriter rightResults = new PrintWriter(new FileOutputStream("right.txt"));
			PrintWriter wrongResults = new PrintWriter(new FileOutputStream("wrong.txt"));
			for(i = 0; i < testPoints.size(); i++){
		        forward_pass(testPoints.get(i), y);
		        
		        c = 0;
		        for(j = 0; j < K; j++){
		            if(y[c] < y[j]){
		                c = j;
		            }
		        }
		        
		        if(testPoints.get(i).getCategory()[c] == 1){
		            count++;
		            rightResults.println(testPoints.get(i).getX() + " " + testPoints.get(i).getY());
		        }
		        else{
		            wrongResults.println(testPoints.get(i).getX() + " " + testPoints.get(i).getY());
		        }
		    }
		    
		    System.out.println("Applying to test set we get " + 100*count/(float)testPoints.size() + "% success");
					    
		    rightResults.close();
		    wrongResults.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}
	public void mlp() {
		    gradient_descent();
		    test();
	}
}


