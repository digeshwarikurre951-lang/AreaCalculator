package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Pyramid implements ThreeDShapes{
	double b3;
	double l3;
	
	public Pyramid(double b3, double l3) {
		this.b3=b3;
		this.l3=l3;
	}

	@Override
	public double findSurfacearea() {
		// TODO Auto-generated method stub
		return b3+l3;
	}

}
