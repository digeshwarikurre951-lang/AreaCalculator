package com.twoD;

import com.areaMethod.TowDShapes;

public class Parallelogram implements TowDShapes {
	int base1;
	int height1;
	public Parallelogram(int base1,int height1) {
		this.base1 = base1;
		this.height1 = height1;
	}
	public double findarea() {
		return base1*height1;
	}
}
