package com.example.carmod;

/** Stats for every car variant. Add a new line here + a texture + a recipe/lang entry to add a car. */
public enum CarType {
	//        id             maxSpeed accel   turn   stepHeight  (speed in blocks/tick)
	COMPACT("compact_car", 0.50f, 0.020f, 4.0f, 1.00f),
	SPORTS("sports_car",   0.90f, 0.035f, 3.2f, 0.60f),
	TRUCK("truck",         0.42f, 0.012f, 2.6f, 1.50f),
	BUGGY("buggy",         0.60f, 0.025f, 5.0f, 1.25f),
	HYPERCAR("hypercar",   1.10f, 0.040f, 3.0f, 0.50f);

	public final String id;
	public final float maxSpeed;
	public final float acceleration;
	public final float handling; // degrees per tick at full grip
	public final float stepHeight;

	CarType(String id, float maxSpeed, float acceleration, float handling, float stepHeight) {
		this.id = id;
		this.maxSpeed = maxSpeed;
		this.acceleration = acceleration;
		this.handling = handling;
		this.stepHeight = stepHeight;
	}

	public static CarType byOrdinal(int i) {
		CarType[] all = values();
		return all[Math.floorMod(i, all.length)];
	}
}
