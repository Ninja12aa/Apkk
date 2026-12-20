package org.locationtech.spatial4j.distance;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public class CartesianDistCalc extends AbstractDistanceCalculator {
    public static final CartesianDistCalc INSTANCE = new CartesianDistCalc();
    public static final CartesianDistCalc INSTANCE_SQUARED = new CartesianDistCalc(true);
    private final boolean squared;

    public CartesianDistCalc() {
        this.squared = false;
    }

    private static double distanceSquared(double d10, double d11, double d12, double d13) {
        double d14 = d10 - d12;
        double d15 = d11 - d13;
        return (d14 * d14) + (d15 * d15);
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double area(Circle circle) {
        return circle.getArea(null);
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public Rectangle calcBoxByDistFromPt(Point point, double d10, SpatialContext spatialContext, Rectangle rectangle) {
        double x10 = point.getX() - d10;
        double x11 = point.getX() + d10;
        double y10 = point.getY() - d10;
        double y11 = point.getY() + d10;
        if (rectangle == null) {
            return spatialContext.makeRectangle(x10, x11, y10, y11);
        }
        rectangle.reset(x10, x11, y10, y11);
        return rectangle;
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double calcBoxByDistFromPt_yHorizAxisDEG(Point point, double d10, SpatialContext spatialContext) {
        return point.getY();
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double distance(Point point, double d10, double d11) {
        double distanceSquared = distanceSquared(point.getX(), point.getY(), d10, d11);
        return this.squared ? distanceSquared : Math.sqrt(distanceSquared);
    }

    public double distanceToLineSegment(Point point, double d10, double d11, double d12, double d13) {
        double d14;
        double d15;
        double distanceSquared = distanceSquared(d10, d11, d12, d13);
        if (distanceSquared > 0.0d) {
            double d16 = d12 - d10;
            double d17 = d13 - d11;
            double x10 = (((point.getX() - d10) * d16) + ((point.getY() - d11) * d17)) / distanceSquared;
            if (x10 >= 0.0d) {
                if (x10 > 1.0d) {
                    d14 = d12;
                    d15 = d13;
                } else {
                    d14 = d10 + (d16 * x10);
                    d15 = d11 + (x10 * d17);
                }
                return distance(point, d14, d15);
            }
        }
        d14 = d10;
        d15 = d11;
        return distance(point, d14, d15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.squared == ((CartesianDistCalc) obj).squared;
    }

    public int hashCode() {
        return this.squared ? 1 : 0;
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public Point pointOnBearing(Point point, double d10, double d11, SpatialContext spatialContext, Point point2) {
        if (d10 == 0.0d) {
            if (point2 == null) {
                return point;
            }
            point2.reset(point.getX(), point.getY());
            return point2;
        }
        double radians = DistanceUtils.toRadians(d11);
        double x10 = point.getX() + (Math.sin(radians) * d10);
        double y10 = point.getY() + (Math.cos(radians) * d10);
        if (point2 == null) {
            return spatialContext.makePoint(x10, y10);
        }
        point2.reset(x10, y10);
        return point2;
    }

    @Override // org.locationtech.spatial4j.distance.AbstractDistanceCalculator, org.locationtech.spatial4j.distance.DistanceCalculator
    public boolean within(Point point, double d10, double d11, double d12) {
        double x10 = point.getX() - d10;
        double y10 = point.getY() - d11;
        return (x10 * x10) + (y10 * y10) <= d12 * d12;
    }

    public CartesianDistCalc(boolean z10) {
        this.squared = z10;
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double area(Rectangle rectangle) {
        return rectangle.getArea(null);
    }
}
