package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class PointImpl extends BaseShape<SpatialContext> implements Point {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: x, reason: collision with root package name */
    private double f32481x;

    /* renamed from: y, reason: collision with root package name */
    private double f32482y;

    public PointImpl(double d10, double d11, SpatialContext spatialContext) {
        super(spatialContext);
        reset(d10, d11);
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return equals(this, obj);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        return 0.0d;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.ctx.makeRectangle(this, this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Circle getBuffered(double d10, SpatialContext spatialContext) {
        return spatialContext.makeCircle(this, d10);
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public double getX() {
        return this.f32481x;
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public double getY() {
        return this.f32482y;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return false;
    }

    public int hashCode() {
        return hashCode(this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return Double.isNaN(this.f32481x);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        return (isEmpty() || shape.isEmpty()) ? SpatialRelation.DISJOINT : shape instanceof Point ? equals(shape) ? SpatialRelation.INTERSECTS : SpatialRelation.DISJOINT : shape.relate(this).transpose();
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public void reset(double d10, double d11) {
        this.f32481x = d10;
        this.f32482y = d11;
    }

    public String toString() {
        return "Pt(x=" + this.f32481x + ",y=" + this.f32482y + ")";
    }

    public static boolean equals(Point point, Object obj) {
        if (point == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point2 = (Point) obj;
        return Double.compare(point2.getX(), point.getX()) == 0 && Double.compare(point2.getY(), point.getY()) == 0;
    }

    public static int hashCode(Point point) {
        long doubleToLongBits = point.getX() != 0.0d ? Double.doubleToLongBits(point.getX()) : 0L;
        int i10 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
        long doubleToLongBits2 = point.getY() != 0.0d ? Double.doubleToLongBits(point.getY()) : 0L;
        return (i10 * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public PointImpl getCenter() {
        return this;
    }
}
