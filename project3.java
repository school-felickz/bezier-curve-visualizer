//Name:        Chad Bentz
//Date:        Fall '06
//Course:      Computer Graphics
//Homework:     # 5
//Description: Develop, Test, and Run Bezier's curve algorithm
//
//
//TO COMPILE: YOU MUST USE THE JAVA 1.5 COMPILER WITH THE COMMAND: javac program3.java
//TO RUN: The file is viewed using an html page with an embedded JApplet located @
//        http://acad.kutztown.edu/~cbent023/cis480/GraphicsProj3/graphicsproj3.htm


import java.lang.Math;    //Math.round()
import java.awt.*;        //awt stuff
import java.awt.event.*;  //ActionListener
import javax.swing.*;     //JApplet
import java.awt.geom.*;   //Point2D
import java.util.*;       //vector

public class project3 extends JApplet implements ActionListener, MouseMotionListener
{
    java.awt.Color COLOR = Color.GREEN;
    int HEIGHT = this.getHeight();
    public void paint(Graphics g) 
    {	
	//Do all drawing in green
	g.setColor(Color.GREEN);
	COLOR = Color.GREEN;


	//////////////////////////////////////////////////////////////////////////////////////
	///////////////////////Bezier Curves
	
	Vector<Point2D.Float> ControlPoints; // = new Vector<Point2D.Float>();

	//3 Control Point Bezier Curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(20,11) );
	ControlPoints.add(new Point2D.Float(40,120) );
	ControlPoints.add(new Point2D.Float(30,10) );
	BezierCurve Curve1= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve1.DRAW();
	
	//4 Control Point Bezier Curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(100,10) );
        ControlPoints.add(new Point2D.Float(135,130) );
        ControlPoints.add(new Point2D.Float(150,10) );
        ControlPoints.add(new Point2D.Float(120,30) );
	BezierCurve Curve2= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve2.DRAW();

	//5 Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(150,10) );
        ControlPoints.add(new Point2D.Float(175,40) );
        ControlPoints.add(new Point2D.Float(184,130) );
        ControlPoints.add(new Point2D.Float(190,10) );
        ControlPoints.add(new Point2D.Float(210,30) );
	BezierCurve Curve3= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve3.DRAW();

	//6 Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(230,110) );
        ControlPoints.add(new Point2D.Float(260,40) );
        ControlPoints.add(new Point2D.Float(230,65) );
        ControlPoints.add(new Point2D.Float(280,10) );
        ControlPoints.add(new Point2D.Float(300,140) );
        ControlPoints.add(new Point2D.Float(320,40) );
	BezierCurve Curve4= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve4.DRAW();

	//7 Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(345,50) );
        ControlPoints.add(new Point2D.Float(358,10) );
        ControlPoints.add(new Point2D.Float(400,165) );
        ControlPoints.add(new Point2D.Float(420,10) );
        ControlPoints.add(new Point2D.Float(425,115) );
        ControlPoints.add(new Point2D.Float(430,40) );
        ControlPoints.add(new Point2D.Float(450,10) );
	BezierCurve Curve5= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve5.DRAW();

	//8 Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(470,100) );
	ControlPoints.add(new Point2D.Float(480,80) );
	ControlPoints.add(new Point2D.Float(490,60) );
	ControlPoints.add(new Point2D.Float(500,100) );
	ControlPoints.add(new Point2D.Float(470,10) );
	ControlPoints.add(new Point2D.Float(430,100) );
	ControlPoints.add(new Point2D.Float(444,110) );
	ControlPoints.add(new Point2D.Float(522,30) );
	BezierCurve Curve6= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve6.DRAW();

	//9 Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(542,30) );
	ControlPoints.add(new Point2D.Float(562,10) );
	ControlPoints.add(new Point2D.Float(582,70) );
	ControlPoints.add(new Point2D.Float(592,10) );
	ControlPoints.add(new Point2D.Float(599,30) );
	ControlPoints.add(new Point2D.Float(606,110) );
	ControlPoints.add(new Point2D.Float(610,30) );
	ControlPoints.add(new Point2D.Float(633,69) );
	ControlPoints.add(new Point2D.Float(640,30) );
	BezierCurve Curve7= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve7.DRAW();

	//10  Conrol point curve
	ControlPoints = new Vector<Point2D.Float>();
	ControlPoints.add(new Point2D.Float(670,120) );
	ControlPoints.add(new Point2D.Float(680,100) );
	ControlPoints.add(new Point2D.Float(690,80) );
	ControlPoints.add(new Point2D.Float(700,60) );
	ControlPoints.add(new Point2D.Float(710,1) );
	ControlPoints.add(new Point2D.Float(720,60) );
	ControlPoints.add(new Point2D.Float(730,80) );
	ControlPoints.add(new Point2D.Float(740,100) );
	ControlPoints.add(new Point2D.Float(770,120) );

	BezierCurve Curve8= new BezierCurve(ControlPoints.size(), ControlPoints); //Bezier Curve with 3 Control points
	Curve8.DRAW();

	//////////////////////////////////////////////////////////////////////////////////////
	///////////////////////Bezier Surfaces

	Point2D.Float[][] SurfaceControlPts=
	{ {new Point2D.Float(65,370), new Point2D.Float(10,190), new Point2D.Float(100,370)},
	  {new Point2D.Float(75,390), new Point2D.Float(20,270), new Point2D.Float(110,390)},
	  {new Point2D.Float(75,500), new Point2D.Float(10,300), new Point2D.Float(120,500) } };

	BezierSurface Surface1 = new BezierSurface(3,3, SurfaceControlPts);
	//new BezierSurface(SurfaceControlPts.length,SurfaceControlPts[0].length, SurfaceControlPts);
	Surface1.DRAW();


	SurfaceControlPts=new Point2D.Float[][]
	{ {new Point2D.Float(125,370), new Point2D.Float(150,170), new Point2D.Float(100,370),new Point2D.Float(620,210)},
	  {new Point2D.Float(145,390), new Point2D.Float(160,290), new Point2D.Float(110,390),new Point2D.Float(520,310)},
	  {new Point2D.Float(145,390), new Point2D.Float(160,270), new Point2D.Float(110,390),new Point2D.Float(420,310)},
	  {new Point2D.Float(155,420), new Point2D.Float(170,320), new Point2D.Float(120,420),new Point2D.Float(320,210)} };

	BezierSurface Surface2 =  new BezierSurface(4,4, SurfaceControlPts);
	    // new BezierSurface(SurfaceControlPts.length,SurfaceControlPts[0].length, SurfaceControlPts);
	Surface2.DRAW();

	SurfaceControlPts=new Point2D.Float[][]
	{ {new Point2D.Float(425,370), new Point2D.Float(525,170), new Point2D.Float(625,170),
	   new Point2D.Float(725,470), new Point2D.Float(825,370), new Point2D.Float(890,210)},

	  {new Point2D.Float(455,470), new Point2D.Float(525,270), new Point2D.Float(625,320),
	   new Point2D.Float(725,370), new Point2D.Float(825,440), new Point2D.Float(890,490)},
	  
	  {new Point2D.Float(465,370), new Point2D.Float(525,170), new Point2D.Float(625,170),
	   new Point2D.Float(725,470), new Point2D.Float(825,370), new Point2D.Float(890,210)},
	  
	  {new Point2D.Float(485,470), new Point2D.Float(525,170), new Point2D.Float(625,170),
	   new Point2D.Float(725,470), new Point2D.Float(825,370), new Point2D.Float(890,210)},

	  {new Point2D.Float(495,370), new Point2D.Float(525,170), new Point2D.Float(625,170),
	   new Point2D.Float(725,470), new Point2D.Float(825,370), new Point2D.Float(890,210)},
	  

	  {new Point2D.Float(499,520), new Point2D.Float(670,120), new Point2D.Float(550,470),
	   new Point2D.Float(800,170), new Point2D.Float(520,320), new Point2D.Float(320,510)} };

	BezierSurface Surface3 =  new BezierSurface(6,6, SurfaceControlPts);
	    // new BezierSurface(SurfaceControlPts.length,SurfaceControlPts[0].length, SurfaceControlPts);
	Surface3.DRAW();




    }//end paint


 ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
 //INNER CLASS
 //ClassName: BezierCurve
 //Credits:  Code adapted from Chapter 8 of Computer Graphics with OpenGL by Hearn Baker
 class BezierCurve
 {
     //////////////////////////////////////////////////////////////////////////
     //Attributes
     
     int nCtrlPts;                    //Number of control points for the curve
     
     final int nBezCurvePts = 1000;   //Number of plotting points on the curve

     Vector<Point2D.Float> ctrlPts;   //Vector holding the control points

     
     //////////////////////////////////////////////////////////////////////////
     //Methods

     //Constructor
     public BezierCurve(int numControlPts, Vector<Point2D.Float> ContPoints)
     {
  	 //Assign the passed in number of ctrl points 
  	  nCtrlPts = numControlPts;
	 //Create entrys in control point vector for the vector of ContPoints
	  ctrlPts = new Vector<Point2D.Float>(ContPoints);
     }


     /////////////////////////////
     //Function: bezier
     //Params: none
     //Returns: none
     //
     //ClassAttributes Accessed: ctrlPts, nCtrlPts, nBezCurvePts
     void Bezier1()
     {
	 Point2D.Float bezCurvePt;
	 float u;  //The U value which is between 0 and 1, updated each time through loop
	 int[] C = new int[nCtrlPts];   //Each Binomial coefficient
	 int i;
	 
	 C = binomialCoeffs(nCtrlPts-1, C);  //Generate an array of each C(n,i) value for n
	 for(i =0; i<=nBezCurvePts; i++)
	     {
		 u = (float) i / (float) nBezCurvePts ;  //Makes u a value from 0.00 to 1.00
		 bezCurvePt =  computeBezPt(u, C);       //Get X(u) & Y(u)
		 setPixel(Math.round(bezCurvePt.x), Math.round(bezCurvePt.y));
	     }
     }


     /////////////////////////////
     //Function: computeBezPt
     //Params: u value, C[] array of all binomialCoefficiants
     //Returns: Point2D.Float
     //
     //GlobalClassAcceses: int nCtrlPts, Vector ctrlPts
     Point2D.Float computeBezPt(float u, int[] C)
     {

	 Point2D.Float bezPt;	 

	 int i; //counter 
	 int n = nCtrlPts - 1;  
	 float bezBlendFcn;

	 bezPt = new Point2D.Float(0.0f, 0.0f); //bezPt.x =  bezPt.y = 0.0f; 

	 //Compute blending functions and blend control points for the given u!
	 for (i = 0; i < nCtrlPts; i++)
	     {
		 //System.out.println("binomial Coeff: "+C[i]);
		 //The blendingFunction= C(n,i) * U^i *(1-U)^(n-i)
		 bezBlendFcn = C[i] * (float)Math.pow(u, i) * (float)Math.pow(1-u,n-i);
		 //Blend all the control points to get a new Point for the passed in u value
		 bezPt.x += ctrlPts.get(i).x * bezBlendFcn;  //The new x
		 bezPt.y += ctrlPts.get(i).y * bezBlendFcn;  //The new y
	     }

	 return bezPt;
     }


     /////////////////////////////
     //Function: binomalCoeffs
     //Params: n is the curent n val, 
     //        C is the array which will be filled with binomialCoeffs
     //Returns: the array of binomial Coefficients
     //Format: C(n,i) = n!/(i!(n-i)!)

     int[] binomialCoeffs(int n, int[] C)
     {
	 int i;   //starts at 0

	 int j;  //Useed for computing FACTORIAL

	 for( i=0; i<=n; i++)
	     {
		 //Compute: n! / (i! (n-i)!)
		 C[i] = 1;
		 for(j = n; j>=i +1; j--)
		     C[i] *= j;
		 for(j = n-i; j>=2; j--)
		     C[i] /= j;
	     }
	 return C;
     }


     //////////////////////////////////////////////////////////
     //FunctioN: DRAW()
     //Purpose: A call to .DRAW will compute and output the curve
     public void DRAW()
     {
	 int k;
	 Graphics g = getGraphics();
	 g.setColor(Color.RED);
	 int x=0;
	 int y=0;

	 //Output the control points as red dots
	 for(k = 0; k < ctrlPts.size(); k++)
	     {
		 x=Math.round(ctrlPts.get(k).x);
		 y=Math.round(ctrlPts.get(k).y);
		 //System.out.println(x+" "+y);
		 setPixel(x,y);
	     }

	 //setPixel(Math.round(ctrlPts.get(k).x),Math.round(ctrlPts.get(k).y));

	 Bezier1(); 	 
     }




 } //End of BezierCurve InnerClass
 ////////////////////////////////////////////////////////////////////////////////////

 ///////////////////////BezierSurface
 ///////////////////////////////////////////////////////////////////////////////////////////////////////////////
 //INNER CLASS
 //ClassName: BezierSurface
 //Credits:  Code adapted from Chapter 8 of Computer Graphics with OpenGL by Hearn Baker
 class BezierSurface
 {
     //////////////////////////////////////////////////////////////////////////
     //Attributes
     
     int nCtrlPts;                    //Number of control points for the curve
     int mCtrlPts;                    //Number of control points for the curve
     
     final int nBezCurvePts = 30;   //Number of plotting points on the curve

     //Vector<Point2D.Float> ctrlPts;   //Vector holding the control points
     
     Point2D.Float[][] ctrlPts; //2D array of all the control points

     
     //////////////////////////////////////////////////////////////////////////
     //Methods

     //Constructor
     public BezierSurface(int numControlPtsn, int numControlPtsm, Point2D.Float[][] ContPoints)
     {
  	 //Assign the passed in number of ctrl points 
  	  nCtrlPts = numControlPtsn;
  	  mCtrlPts = numControlPtsm;
	 //Create entrys in control point vector for the vector of ContPoints
	  //ctrlPts = new Vector<Point2D.Float>(ContPoints);
	  ctrlPts = (Point2D.Float[][])ContPoints.clone();

	  //System.out.println(ctrlPts[0][0]+" "+ctrlPts[0][1]+" "+ctrlPts[0][2]);
	  //System.out.println(ctrlPts[1][0]+" "+ctrlPts[1][1]+" "+ctrlPts[1][2]);
	  //System.out.println(ctrlPts[2][0]+" "+ctrlPts[2][1]+" "+ctrlPts[2][2]);
     }


     /////////////////////////////
     //Function: bezier
     //Params: none
     //Returns: none
     //
     //ClassAttributes Accessed: ctrlPts, nCtrlPts, nBezCurvePts
     void Bezier2()
     {
	 Point2D.Float bezCurvePt = new Point2D.Float();
	 float u;  //The U value which is between 0 and 1, updated then held constant
	 float v;  //The V value which is between 0 and 1, updated then held constant

	 int i;
	 int j;



	 //Loop through the blended points for u
	 for(i =0; i<=nBezCurvePts; i++)
	     {
		 for(j=0; j<=nBezCurvePts; j++)
		     {

			 u = (float) i / (float) nBezCurvePts ;
			 v = (float) j / (float) nBezCurvePts ;
			 //System.out.println("U is: "+ u);
			 bezCurvePt.x =  computeBezPt(u,v).x;
			 bezCurvePt.y =  computeBezPt(u,v).y;
			 //System.out.println(Math.round(bezCurvePt.x)+" , "+ Math.round(bezCurvePt.y));
			 setPixel(Math.round(bezCurvePt.x), Math.round(bezCurvePt.y));
		     }
		 // System.out.println("UPDATING U to :" + u);
	     }



	 for(j=0; j<=nBezCurvePts; j++)
	     {
		 
		 //Loop through the blended points for u
		 for(i =0; i<=nBezCurvePts; i++)
		     {
			 
			 u = (float) i / (float) nBezCurvePts ;
			 v = (float) j / (float) nBezCurvePts ;
			 //System.out.println("U is: "+ u);
			 bezCurvePt.x =  computeBezPt(u,v).x;
			 bezCurvePt.y =  computeBezPt(u,v).y;
			 //System.out.println(Math.round(bezCurvePt.x)+" , "+ Math.round(bezCurvePt.y));
			 setPixel(Math.round(bezCurvePt.x), Math.round(bezCurvePt.y));
		     }
		 // System.out.println("UPDATING U to :" + u);
	     }


	 
     }
     

     /////////////////////////////
     //PURPOSE: BLEND ALL CONTROL POINTS
     //Function: computeBezPt
     //Params: uv= u OR v value, C[] array of all binomialCoefficiants
     //Returns: Point2D.Float
     //
     //GlobalClassAcceses: int nCtrlPts, Vector ctrlPts
     Point2D.Float computeBezPt(float u, float v)
     {

	 Point2D.Float bezPt;	 

	 int i; //counter 
	 int j;
	 int n = nCtrlPts - 1;
	 float bezBlendFcn;
	 float bezBlendFcn2;


	 int[] C1 = new int[nCtrlPts];
	 int[] C2 = new int[mCtrlPts];   //Each Binomial coefficient

	 
	 C1 =  binomialCoeffs(nCtrlPts-1, C1);
	 C2 =  binomialCoeffs(mCtrlPts-1, C2);



	 bezPt = new Point2D.Float(0.0f, 0.0f); //bezPt.x =  bezPt.y = 0.0f; 
	 
	 //Compute blending functions and blend control points for given u and v!
	 for (i = 0; i < nCtrlPts; i++)
	     {
		 
		 for (j = 0; j < mCtrlPts; j++)
		     {		 

			 //The blendingFunction (for U)= C(n,i) * U^i *(1-U)^(n-i)
			 bezBlendFcn = C1[i] * (float)Math.pow(u, i) * (float)Math.pow(1-u,n-i);
			 //The blendingFunction (for V)= C(n,j) * V^j *(1-V)^(n-j)
			 bezBlendFcn2 = C2[j] * (float)Math.pow(v, j) * (float)Math.pow(1-v,n-j);			 
			 //Blend the control points
			 bezPt.x += ctrlPts[i][j].x * bezBlendFcn* bezBlendFcn2;
			 bezPt.y += ctrlPts[i][j].y * bezBlendFcn* bezBlendFcn2;		     
		 
			 //bezPt.x += ctrlPts[i][j].x*bezBlendFcn2;  //The new x			 
			 //bezPt.y += ctrlPts[i][j].y*bezBlendFcn2;  //The new y
		     }
	     }
	 
	 
	 // System.out.println("Blend1: "+bezBlendFcn+" Blend2: "+ bezBlendFcn2);
	 
	 
	 
	 //System.out.println("bezPt: "+bezPt);
	 return bezPt;
     }
     

     /////////////////////////////
     //Function: binomalCoeffs
     //Params: n is the curent n val, 
     //        C is the array which will be filled with binomialCoeffs
     //Returns: the array of binomial Coefficients
     //Format: C(n,i) = n!/(i!(n-i)!)

     int[] binomialCoeffs(int n, int[] C)
     {
	 int i;   //starts at 0
	 int j;   //starts at 0

	 int FACT;  //Useed for computing FACTORIAL

	 for( i=0; i<=n; i++)
	     {
			 //Compute: n! / (i! (n-i)!)
			 C[i] = 1;
			 for(FACT = n; FACT>=i +1; FACT--)
			     C[i] *= FACT;
			 for(FACT = n-i; FACT>=2; FACT--)
			     C[i] /= FACT;
	     }
	 return C;
     }


     //////////////////////////////////////////////////////////
     //FunctioN: DRAW()
     //Purpose: A call to .DRAW will compute and output the curve
     public void DRAW()
     {
	 int k;
	 Graphics g = getGraphics();
	 g.setColor(Color.RED);
	 int x=0;
	 int y=0;


	 Bezier2(); 	 
     }




 } //End of BezierSurface InnerClass
////////////////////////////////////////////////////////////////////////////////////


    //Function to draw a pixel 
    //AKA a rectangle with height & width = 1
    public void setPixel(int x, int y)
    {
	Graphics g = getGraphics();
	//g.setColor(Color.GREEN);
	//USE GLOBAL VAR COLOR TO SET THE COLOR
	g.setColor(COLOR);
	g.fillRect(x, this.getHeight()-y-1, 1, 1);
    }

    //Just in case, not currently implemented
    public void actionPerformed(ActionEvent e)
    {
	String AE = e.getActionCommand();
	System.out.println("Action"+AE);
    }
  
    //For mouseactionlistener, must implement all methods
    public void mouseDragged (MouseEvent me) {}
    public void mouseClicked (MouseEvent me) {} 
    public void mouseEntered (MouseEvent me) {} 
    public void mousePressed (MouseEvent me) {} 
    public void mouseReleased (MouseEvent me) {}  
    public void mouseExited (MouseEvent me) {}  

    // This method will be called when the mouse has been moved 
    public void mouseMoved (MouseEvent me) 
    { 
	int xpos; 
	int ypos;     

	//Get the position of the x and y 
	xpos = me.getX(); 
	ypos = this.getHeight()-me.getY()-1;
	
	//show (x,y) in status bar
	showStatus("("+xpos+","+ypos+")");
	//System.out.println("MouseHasBeenMoved");
    }
      

    public void init() 
    {	
	//JAPPLETONLY 
	setBackground( Color.black );	
	addMouseMotionListener(this); //add listener for displaying the (x,y) in the status bar
    }

    public void start() 
    {}
    
    public void stop() 
    {}



    
    
}//end project2





