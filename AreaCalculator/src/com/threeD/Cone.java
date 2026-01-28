package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Cone implements ThreeDShapes{
	int r;
	int l;
	

	public Cone(int r, int l) {
		super();
		this.r = r;
		this.l = l;
	}


	public double findSurfacearea() {
		return pie * r * (r + l);
	}
	

}
