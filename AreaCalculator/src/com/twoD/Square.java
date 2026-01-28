package com.twoD;

import com.areaMethod.TowDShapes;

public class Square implements TowDShapes {
	int side;
	public Square(int side) {
		this.side=side;
	}

	public double findarea() {
		return side*side;
	}
}
