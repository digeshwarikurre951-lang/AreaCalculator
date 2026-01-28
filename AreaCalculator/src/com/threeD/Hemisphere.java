package com.threeD;

import com.areaMethod.ThreeDShapes;

public class Hemisphere implements ThreeDShapes{
	int r2;
	
	

	public Hemisphere(int r2) {
		super();
		this.r2 = r2;
	}


	public double findSurfacearea() {
		return 3 * pie * r2 * r2;
	}

}
