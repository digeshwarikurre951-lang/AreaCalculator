package com.twoD;

import com.areaMethod.TowDShapes;

public class Kite implements TowDShapes {
	int d1;
	int d2;
	
	public Kite(int d1, int d2) {
		super();
		this.d1 = d1;
		this.d2 = d2;
	}

	public double findarea() {
		return half * d1* d2;
	}

}
