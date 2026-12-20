package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class CircleImpl extends BaseShape<SpatialContext> implements Circle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected Rectangle enclosingBox;
    protected final Point point;
    protected double radiusDEG;

    public CircleImpl(Point point, double d10, SpatialContext spatialContext) {
        super(spatialContext);
        this.point = point;
        this.radiusDEG = point.isEmpty() ? Double.NaN : d10;
        this.enclosingBox = point.isEmpty() ? spatialContext.makeRectangle(Double.NaN, Double.NaN, Double.NaN, Double.NaN) : spatialContext.getDistCalc().calcBoxByDistFromPt(point, this.radiusDEG, spatialContext, null);
    }

    public boolean contains(double d10, double d11) {
        return this.ctx.getDistCalc().within(this.point, d10, d11, this.radiusDEG);
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return equals(this, obj);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        if (spatialContext != null) {
            return spatialContext.getDistCalc().area(this);
        }
        double d10 = this.radiusDEG;
        return 3.141592653589793d * d10 * d10;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.enclosingBox;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Circle getBuffered(double d10, SpatialContext spatialContext) {
        return spatialContext.makeCircle(this.point, d10 + this.radiusDEG);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        return this.point;
    }

    @Override // org.locationtech.spatial4j.shape.Circle
    public double getRadius() {
        return this.radiusDEG;
    }

    protected double getXAxis() {
        return this.point.getX();
    }

    protected double getYAxis() {
        return this.point.getY();
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return this.radiusDEG > 0.0d;
    }

    public int hashCode() {
        return hashCode(this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return this.point.isEmpty();
    }

    public SpatialRelation relate(Circle circle) {
        double distance = this.ctx.getDistCalc().distance(this.point, circle.getCenter());
        double d10 = this.radiusDEG;
        double radius = circle.getRadius();
        return distance > d10 + radius ? SpatialRelation.DISJOINT : (distance >= d10 || distance + radius > d10) ? (distance >= radius || distance + d10 > radius) ? SpatialRelation.INTERSECTS : SpatialRelation.WITHIN : SpatialRelation.CONTAINS;
    }

    protected SpatialRelation relateRectanglePhase2(Rectangle rectangle, SpatialRelation spatialRelation) {
        double maxX;
        double maxX2;
        double maxY;
        double maxY2;
        double xAxis = getXAxis();
        if (xAxis < rectangle.getMinX()) {
            maxX = rectangle.getMinX();
            maxX2 = rectangle.getMaxX();
        } else {
            double maxX3 = rectangle.getMaxX();
            maxX = rectangle.getMaxX();
            if (xAxis > maxX3) {
                maxX2 = rectangle.getMinX();
            } else {
                maxX2 = maxX - xAxis > xAxis - rectangle.getMinX() ? rectangle.getMaxX() : rectangle.getMinX();
                maxX = xAxis;
            }
        }
        double yAxis = getYAxis();
        if (yAxis < rectangle.getMinY()) {
            maxY = rectangle.getMinY();
            maxY2 = rectangle.getMaxY();
        } else {
            double maxY3 = rectangle.getMaxY();
            maxY = rectangle.getMaxY();
            if (yAxis > maxY3) {
                maxY2 = rectangle.getMinY();
            } else {
                maxY2 = maxY - yAxis > yAxis - rectangle.getMinY() ? rectangle.getMaxY() : rectangle.getMinY();
                maxY = yAxis;
            }
        }
        if (xAxis != maxX && yAxis != maxY && !contains(maxX, maxY)) {
            return SpatialRelation.DISJOINT;
        }
        SpatialRelation spatialRelation2 = SpatialRelation.CONTAINS;
        if (spatialRelation == spatialRelation2 && contains(maxX2, maxY2)) {
            if (this.point.getY() == getYAxis() || yAxis != maxY) {
                return spatialRelation2;
            }
            return !contains(maxX2, (maxY2 > rectangle.getMaxY() ? 1 : (maxY2 == rectangle.getMaxY() ? 0 : -1)) == 0 ? rectangle.getMinY() : rectangle.getMaxY()) ? SpatialRelation.INTERSECTS : spatialRelation2;
        }
        return SpatialRelation.INTERSECTS;
    }

    @Override // org.locationtech.spatial4j.shape.Circle
    public void reset(double d10, double d11, double d12) {
        this.point.reset(d10, d11);
        this.radiusDEG = d12;
        this.enclosingBox = this.ctx.getDistCalc().calcBoxByDistFromPt(this.point, this.radiusDEG, this.ctx, this.enclosingBox);
    }

    public String toString() {
        return "Circle(" + this.point + ", d=" + this.radiusDEG + "°)";
    }

    public static boolean equals(Circle circle, Object obj) {
        if (circle == obj) {
            return true;
        }
        if (!(obj instanceof Circle)) {
            return false;
        }
        Circle circle2 = (Circle) obj;
        return circle.getCenter().equals(circle2.getCenter()) && Double.compare(circle2.getRadius(), circle.getRadius()) == 0;
    }

    public static int hashCode(Circle circle) {
        int hashCode = circle.getCenter().hashCode();
        long doubleToLongBits = circle.getRadius() != 0.0d ? Double.doubleToLongBits(circle.getRadius()) : 0L;
        return (hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public SpatialRelation relate(Point point) {
        return contains(point.getX(), point.getY()) ? SpatialRelation.CONTAINS : SpatialRelation.DISJOINT;
    }

    public SpatialRelation relate(Rectangle rectangle) {
        SpatialRelation spatialRelation;
        SpatialRelation relate = this.enclosingBox.relate(rectangle);
        return (relate == SpatialRelation.DISJOINT || relate == (spatialRelation = SpatialRelation.WITHIN)) ? relate : (relate == SpatialRelation.CONTAINS && this.enclosingBox.equals(rectangle)) ? spatialRelation : relateRectanglePhase2(rectangle, relate);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        return (isEmpty() || shape.isEmpty()) ? SpatialRelation.DISJOINT : shape instanceof Point ? relate((Point) shape) : shape instanceof Rectangle ? relate((Rectangle) shape) : shape instanceof Circle ? relate((Circle) shape) : shape.relate(this).transpose();
    }
}
