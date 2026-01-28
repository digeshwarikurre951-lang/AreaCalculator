package com.twoD;

import com.areaMethod.TowDShapes;

public class Ellipse implements TowDShapes{
	int a;
	int b;
	
	public Ellipse(int a, int b) {
		this.a=a;
		this.b=b;
	}

	@Override
	public double findarea() {
		return pi*a*b;
	}

}
