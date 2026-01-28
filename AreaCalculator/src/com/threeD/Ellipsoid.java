package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Ellipsoid implements ThreeDShapes {
	int a2;
	int b2;
	int c2;
	

	public Ellipsoid(int a2, int b2, int c2) {
		super();
		this.a2 = a2;
		this.b2 = b2;
		this.c2 = c2;
	}
	public double findSurfacearea() {
		return 4 * pie * ((a2*b2 + b2*c2 + c2*a2)/3);
	}

}
