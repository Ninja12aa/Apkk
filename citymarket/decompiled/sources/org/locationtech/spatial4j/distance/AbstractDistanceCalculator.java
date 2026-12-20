package org.locationtech.spatial4j.distance;

import org.locationtech.spatial4j.shape.Point;

/* loaded from: classes3.dex */
public abstract class AbstractDistanceCalculator implements DistanceCalculator {
    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double distance(Point point, Point point2) {
        return distance(point, point2.getX(), point2.getY());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public boolean within(Point point, double d10, double d11, double d12) {
        return distance(point, d10, d11) <= d12;
    }
}
