package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Torus implements ThreeDShapes{
	int R;
	int r;
	
	

	public Torus(int r, int r2) {
		super();
		R = r;
		r = r2;
	}


	public double findSurfacearea() {
		return 4 * pie * R * r;
	}

}
