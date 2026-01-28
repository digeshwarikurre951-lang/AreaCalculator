package com.twoD;

import com.areaMethod.TowDShapes;

public class Trapezoid implements TowDShapes{
	int a1;
	int b1;
	int h1;

	public Trapezoid(int a1, int b1, int h1) {
		super();
		this.a1 = a1;
		this.b1 = b1;
		this.h1 = h1;
	}

	public double findarea() {
		return half * (a1+b1) * h1;
	}

}
