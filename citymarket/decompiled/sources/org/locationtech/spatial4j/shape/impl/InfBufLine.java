package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class InfBufLine {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final double EPS = 1.0E-13d;
    private static final int[] oppositeQuad = {-1, 3, 4, 1, 2};
    private final double buf;
    private final double distDenomInv;
    private final double intercept;
    private final double slope;

    InfBufLine(double d10, Point point, double d11) {
        this.slope = d10;
        if (Double.isInfinite(d10)) {
            this.intercept = point.getX();
            this.distDenomInv = Double.NaN;
        } else {
            this.intercept = point.getY() - (point.getX() * d10);
            this.distDenomInv = 1.0d / Math.sqrt((d10 * d10) + 1.0d);
        }
        this.buf = d11;
    }

    public static void cornerByQuadrant(Rectangle rectangle, int i10, Point point) {
        point.reset((i10 == 1 || i10 == 4) ? rectangle.getMaxX() : rectangle.getMinX(), (i10 == 1 || i10 == 2) ? rectangle.getMaxY() : rectangle.getMinY());
    }

    boolean contains(Point point) {
        return distanceUnbuffered(point) <= this.buf + EPS;
    }

    public double distanceUnbuffered(Point point) {
        return Double.isInfinite(this.slope) ? Math.abs(point.getX() - this.intercept) : Math.abs((point.getY() - (this.slope * point.getX())) - this.intercept) * this.distDenomInv;
    }

    public double getBuf() {
        return this.buf;
    }

    public double getDistDenomInv() {
        return this.distDenomInv;
    }

    public double getIntercept() {
        return this.intercept;
    }

    public double getSlope() {
        return this.slope;
    }

    public int quadrant(Point point) {
        if (Double.isInfinite(this.slope)) {
            return point.getX() > this.intercept ? 1 : 2;
        }
        boolean z10 = point.getY() >= (this.slope * point.getX()) + this.intercept;
        return this.slope > 0.0d ? z10 ? 2 : 4 : z10 ? 1 : 3;
    }

    SpatialRelation relate(Rectangle rectangle, Point point, Point point2) {
        int quadrant = quadrant(point);
        cornerByQuadrant(rectangle, oppositeQuad[quadrant], point2);
        if (!contains(point2)) {
            return quadrant(point2) == quadrant ? SpatialRelation.DISJOINT : SpatialRelation.INTERSECTS;
        }
        cornerByQuadrant(rectangle, quadrant, point2);
        return contains(point2) ? SpatialRelation.CONTAINS : SpatialRelation.INTERSECTS;
    }

    public String toString() {
        return "InfBufLine{buf=" + this.buf + ", intercept=" + this.intercept + ", slope=" + this.slope + '}';
    }
}
