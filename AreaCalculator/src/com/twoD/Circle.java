package com.twoD;

import com.areaMethod.TowDShapes;

 public class Circle implements TowDShapes {

	int r;
	public Circle(int r) {
		this.r=r;
	}
	public double findarea() {
		return pi*r*r;
	}
}