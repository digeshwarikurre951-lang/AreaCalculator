package com.twoD;

import com.areaMethod.TowDShapes;

public class Triangle implements TowDShapes {
	int base;
	int height;
	public Triangle(int base,int height) {
		this.base=base;
		this.height=height;			
	}

	public double findarea() {
		return half*base*height;
	}
}
