package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class BufferedLine extends BaseShape<SpatialContext> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Rectangle bbox;
    private final double buf;
    private final InfBufLine linePerp;
    private final InfBufLine linePrimary;
    private final Point pA;
    private final Point pB;

    public BufferedLine(Point point, Point point2, double d10, SpatialContext spatialContext) {
        super(spatialContext);
        double x10;
        double x11;
        double d11;
        double y10;
        double y11;
        double d12;
        double d13;
        double d14;
        double y12;
        double y13;
        this.pA = point;
        this.pB = point2;
        this.buf = d10;
        double y14 = point2.getY() - point.getY();
        double x12 = point2.getX() - point.getX();
        PointImpl pointImpl = new PointImpl(point.getX() + (x12 / 2.0d), point.getY() + (y14 / 2.0d), null);
        if (x12 == 0.0d && y14 == 0.0d) {
            this.linePrimary = new InfBufLine(0.0d, pointImpl, d10);
            this.linePerp = new InfBufLine(Double.POSITIVE_INFINITY, pointImpl, d10);
        } else {
            this.linePrimary = new InfBufLine(y14 / x12, pointImpl, d10);
            this.linePerp = new InfBufLine((-x12) / y14, pointImpl, (Math.sqrt((x12 * x12) + (y14 * y14)) / 2.0d) + d10);
        }
        if (x12 == 0.0d) {
            if (point.getY() <= point2.getY()) {
                y12 = point.getY();
                y13 = point2.getY();
            } else {
                y12 = point2.getY();
                y13 = point.getY();
            }
            d11 = point.getX() - d10;
            d12 = point.getX() + d10;
            d14 = y12 - d10;
            d13 = y13 + d10;
        } else {
            double abs = (Math.abs(this.linePrimary.getSlope()) + 1.0d) * d10 * this.linePrimary.getDistDenomInv();
            if (point.getX() <= point2.getX()) {
                x10 = point.getX() - abs;
                x11 = point2.getX();
            } else {
                x10 = point2.getX() - abs;
                x11 = point.getX();
            }
            double d15 = x11 + abs;
            d11 = x10;
            if (point.getY() <= point2.getY()) {
                y10 = point.getY() - abs;
                y11 = point2.getY();
            } else {
                y10 = point2.getY() - abs;
                y11 = point.getY();
            }
            double d16 = abs + y11;
            d12 = d15;
            d13 = d16;
            d14 = y10;
        }
        Rectangle worldBounds = spatialContext.getWorldBounds();
        this.bbox = spatialContext.makeRectangle(Math.max(worldBounds.getMinX(), d11), Math.min(worldBounds.getMaxX(), d12), Math.max(worldBounds.getMinY(), d14), Math.min(worldBounds.getMaxY(), d13));
    }

    public static double expandBufForLongitudeSkew(Point point, Point point2, double d10) {
        return DistanceUtils.calcLonDegreesAtLat(Math.max(Math.abs(point.getY()), Math.abs(point2.getY())), d10);
    }

    public boolean contains(Point point) {
        return this.linePrimary.contains(point) && this.linePerp.contains(point);
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BufferedLine bufferedLine = (BufferedLine) obj;
        return Double.compare(bufferedLine.buf, this.buf) == 0 && this.pA.equals(bufferedLine.pA) && this.pB.equals(bufferedLine.pB);
    }

    public Point getA() {
        return this.pA;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        return this.linePrimary.getBuf() * this.linePerp.getBuf() * 4.0d;
    }

    public Point getB() {
        return this.pB;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.bbox;
    }

    public double getBuf() {
        return this.buf;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Shape getBuffered(double d10, SpatialContext spatialContext) {
        return new BufferedLine(this.pA, this.pB, this.buf + d10, spatialContext);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        return getBoundingBox().getCenter();
    }

    public InfBufLine getLinePerp() {
        return this.linePerp;
    }

    public InfBufLine getLinePrimary() {
        return this.linePrimary;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return this.buf > 0.0d;
    }

    public int hashCode() {
        int hashCode = (this.pA.hashCode() * 31) + this.pB.hashCode();
        double d10 = this.buf;
        long doubleToLongBits = d10 != 0.0d ? Double.doubleToLongBits(d10) : 0L;
        return (hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return this.pA.isEmpty();
    }

    public SpatialRelation relate(Rectangle rectangle) {
        SpatialRelation relate;
        SpatialRelation relate2 = this.bbox.relate(rectangle);
        SpatialRelation spatialRelation = SpatialRelation.DISJOINT;
        if (relate2 == spatialRelation || relate2 == SpatialRelation.WITHIN) {
            return relate2;
        }
        PointImpl pointImpl = new PointImpl(0.0d, 0.0d, null);
        Point center = rectangle.getCenter();
        SpatialRelation relate3 = this.linePrimary.relate(rectangle, center, pointImpl);
        return (relate3 == spatialRelation || (relate = this.linePerp.relate(rectangle, center, pointImpl)) == spatialRelation) ? spatialRelation : relate3 == relate ? relate3 : SpatialRelation.INTERSECTS;
    }

    public String toString() {
        return "BufferedLine(" + this.pA + ", " + this.pB + " b=" + this.buf + ")";
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        if (shape instanceof Point) {
            return contains((Point) shape) ? SpatialRelation.CONTAINS : SpatialRelation.DISJOINT;
        }
        if (shape instanceof Rectangle) {
            return relate((Rectangle) shape);
        }
        throw new UnsupportedOperationException();
    }
}
