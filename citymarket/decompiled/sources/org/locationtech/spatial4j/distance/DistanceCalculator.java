package org.locationtech.spatial4j.distance;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public interface DistanceCalculator {
    double area(Circle circle);

    double area(Rectangle rectangle);

    Rectangle calcBoxByDistFromPt(Point point, double d10, SpatialContext spatialContext, Rectangle rectangle);

    double calcBoxByDistFromPt_yHorizAxisDEG(Point point, double d10, SpatialContext spatialContext);

    double distance(Point point, double d10, double d11);

    double distance(Point point, Point point2);

    Point pointOnBearing(Point point, double d10, double d11, SpatialContext spatialContext, Point point2);

    boolean within(Point point, double d10, double d11, double d12);
}
