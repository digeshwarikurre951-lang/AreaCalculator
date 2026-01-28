package com.twoD;

import com.areaMethod.TowDShapes;

public class Rectangle implements TowDShapes{
	int length;
	int breadth;
	
	public Rectangle(int length,int breadth) {
		this.length=length;
		this.breadth=breadth;
	}

	public double findarea() {
		return length*breadth;
	}

}
