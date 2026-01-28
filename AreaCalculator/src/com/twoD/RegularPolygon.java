package com.twoD;

import com.areaMethod.TowDShapes;

public class RegularPolygon implements TowDShapes{
	int perimeter;
	int apothem;

	public RegularPolygon(int perimeter, int apothem) {
		super();
		this.perimeter = perimeter;
		this.apothem = apothem;
	}

	public double findarea() {
		return half*perimeter*apothem;
	}

}
