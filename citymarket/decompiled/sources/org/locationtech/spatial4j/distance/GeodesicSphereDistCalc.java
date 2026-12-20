package org.locationtech.spatial4j.distance;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public abstract class GeodesicSphereDistCalc extends AbstractDistanceCalculator {
    private static final double radiusDEG = DistanceUtils.toDegrees(1.0d);

    public static class Haversine extends GeodesicSphereDistCalc {
        @Override // org.locationtech.spatial4j.distance.GeodesicSphereDistCalc
        protected double distanceLatLonRAD(double d10, double d11, double d12, double d13) {
            return DistanceUtils.distHaversineRAD(d10, d11, d12, d13);
        }
    }

    public static class LawOfCosines extends GeodesicSphereDistCalc {
        @Override // org.locationtech.spatial4j.distance.GeodesicSphereDistCalc
        protected double distanceLatLonRAD(double d10, double d11, double d12, double d13) {
            return DistanceUtils.distLawOfCosinesRAD(d10, d11, d12, d13);
        }
    }

    public static class Vincenty extends GeodesicSphereDistCalc {
        @Override // org.locationtech.spatial4j.distance.GeodesicSphereDistCalc
        protected double distanceLatLonRAD(double d10, double d11, double d12, double d13) {
            return DistanceUtils.distVincentyRAD(d10, d11, d12, d13);
        }
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double area(Circle circle) {
        double radians = DistanceUtils.toRadians(90.0d - circle.getRadius());
        double d10 = radiusDEG;
        return 6.283185307179586d * d10 * d10 * (1.0d - Math.sin(radians));
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public Rectangle calcBoxByDistFromPt(Point point, double d10, SpatialContext spatialContext, Rectangle rectangle) {
        return DistanceUtils.calcBoxByDistFromPtDEG(point.getY(), point.getX(), d10, spatialContext, rectangle);
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double calcBoxByDistFromPt_yHorizAxisDEG(Point point, double d10, SpatialContext spatialContext) {
        return DistanceUtils.calcBoxByDistFromPt_latHorizAxisDEG(point.getY(), point.getX(), d10);
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public final double distance(Point point, double d10, double d11) {
        return DistanceUtils.toDegrees(distanceLatLonRAD(DistanceUtils.toRadians(point.getY()), DistanceUtils.toRadians(point.getX()), DistanceUtils.toRadians(d11), DistanceUtils.toRadians(d10)));
    }

    protected abstract double distanceLatLonRAD(double d10, double d11, double d12, double d13);

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return getClass().equals(obj.getClass());
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public Point pointOnBearing(Point point, double d10, double d11, SpatialContext spatialContext, Point point2) {
        if (d10 != 0.0d) {
            Point pointOnBearingRAD = DistanceUtils.pointOnBearingRAD(DistanceUtils.toRadians(point.getY()), DistanceUtils.toRadians(point.getX()), DistanceUtils.toRadians(d10), DistanceUtils.toRadians(d11), spatialContext, point2);
            pointOnBearingRAD.reset(DistanceUtils.toDegrees(pointOnBearingRAD.getX()), DistanceUtils.toDegrees(pointOnBearingRAD.getY()));
            return pointOnBearingRAD;
        }
        if (point2 == null) {
            return point;
        }
        point2.reset(point.getX(), point.getY());
        return point2;
    }

    @Override // org.locationtech.spatial4j.distance.DistanceCalculator
    public double area(Rectangle rectangle) {
        double radians = DistanceUtils.toRadians(rectangle.getMinY());
        double radians2 = DistanceUtils.toRadians(rectangle.getMaxY());
        double d10 = radiusDEG;
        return 0.017453292519943295d * d10 * d10 * Math.abs(Math.sin(radians) - Math.sin(radians2)) * rectangle.getWidth();
    }
}
