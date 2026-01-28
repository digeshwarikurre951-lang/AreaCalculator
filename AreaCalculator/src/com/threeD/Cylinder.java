package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Cylinder implements ThreeDShapes{
	int r1;
	int h1;
	
 
	public Cylinder(int r1, int h1) {
		super();
		this.r1 = r1;
		this.h1 = h1;
	}


	public double findSurfacearea() {
		return 2 * pie* r1 * (r1 + h1);
	}

}
