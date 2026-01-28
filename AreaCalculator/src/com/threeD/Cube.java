package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Cube implements ThreeDShapes{
	int a;
	

	public Cube(int a) {
		super();
		this.a = a;
	}

	public double findSurfacearea() {
		return 6 * a * a;
	}


}
