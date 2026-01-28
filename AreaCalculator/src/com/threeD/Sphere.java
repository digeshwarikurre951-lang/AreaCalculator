package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Sphere implements ThreeDShapes{
	int r3;
	

	public Sphere(int r3) {
		super();
		this.r3 = r3;
	}


	public double findSurfacearea() {
		return 4 * pie* r3*r3;
	}

}
