package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Cuboid implements ThreeDShapes{
	int l1;
	int b;
	int h;
	

	public Cuboid(int l1, int b, int h) {
		super();
		this.l1 = l1;
		this.b = b;
		this.h = h;
	}


	@Override
	public double findSurfacearea() {
		return 2 * (l1*b + b*h + h*l1);
	}
	

}
