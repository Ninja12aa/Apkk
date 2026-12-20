package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class RectangleImpl extends BaseShape<SpatialContext> implements Rectangle {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private double maxX;
    private double maxY;
    private double minX;
    private double minY;

    public RectangleImpl(double d10, double d11, double d12, double d13, SpatialContext spatialContext) {
        super(spatialContext);
        reset(d10, d11, d12, d13);
    }

    private static SpatialRelation relate_range(double d10, double d11, double d12, double d13) {
        return (d12 > d11 || d13 < d10) ? SpatialRelation.DISJOINT : (d12 < d10 || d13 > d11) ? (d12 > d10 || d13 < d11) ? SpatialRelation.INTERSECTS : SpatialRelation.WITHIN : SpatialRelation.CONTAINS;
    }

    private static boolean verticalAtDateline(RectangleImpl rectangleImpl, Rectangle rectangle) {
        if (rectangleImpl.getMinX() == rectangleImpl.getMaxX() && rectangle.getMinX() == rectangle.getMaxX()) {
            return rectangleImpl.getMinX() == -180.0d ? rectangle.getMinX() == 180.0d : rectangleImpl.getMinX() == 180.0d && rectangle.getMinX() == -180.0d;
        }
        return false;
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return equals(this, obj);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        return spatialContext == null ? getWidth() * getHeight() : spatialContext.getDistCalc().area(this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBuffered(double d10, SpatialContext spatialContext) {
        if (!spatialContext.isGeo()) {
            Rectangle worldBounds = spatialContext.getWorldBounds();
            return spatialContext.makeRectangle(Math.max(worldBounds.getMinX(), this.minX - d10), Math.min(worldBounds.getMaxX(), this.maxX + d10), Math.max(worldBounds.getMinY(), this.minY - d10), Math.min(worldBounds.getMaxY(), this.maxY + d10));
        }
        double d11 = this.maxY;
        if (d11 + d10 >= 90.0d) {
            return spatialContext.makeRectangle(-180.0d, 180.0d, Math.max(-90.0d, this.minY - d10), 90.0d);
        }
        if (this.minY - d10 <= -90.0d) {
            return spatialContext.makeRectangle(-180.0d, 180.0d, -90.0d, Math.min(90.0d, d11 + d10));
        }
        double calcBoxByDistFromPt_deltaLonDEG = DistanceUtils.calcBoxByDistFromPt_deltaLonDEG(Math.abs(d11) > Math.abs(this.minY) ? this.maxY : this.minY, this.minX, d10);
        return (2.0d * calcBoxByDistFromPt_deltaLonDEG) + getWidth() >= 360.0d ? spatialContext.makeRectangle(-180.0d, 180.0d, this.minY - d10, this.maxY + d10) : spatialContext.makeRectangle(DistanceUtils.normLonDEG(this.minX - calcBoxByDistFromPt_deltaLonDEG), DistanceUtils.normLonDEG(this.maxX + calcBoxByDistFromPt_deltaLonDEG), this.minY - d10, this.maxY + d10);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        if (Double.isNaN(this.minX)) {
            return this.ctx.makePoint(Double.NaN, Double.NaN);
        }
        double height = (getHeight() / 2.0d) + this.minY;
        double width = getWidth() / 2.0d;
        double d10 = this.minX;
        double d11 = width + d10;
        if (d10 > this.maxX) {
            d11 = DistanceUtils.normLonDEG(d11);
        }
        return new PointImpl(d11, height, this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public boolean getCrossesDateLine() {
        return this.minX > this.maxX;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getHeight() {
        return this.maxY - this.minY;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getMaxX() {
        return this.maxX;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getMaxY() {
        return this.maxY;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getMinX() {
        return this.minX;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getMinY() {
        return this.minY;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public double getWidth() {
        double d10 = this.maxX - this.minX;
        return d10 < 0.0d ? d10 + 360.0d : d10;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return (this.maxX == this.minX || this.maxY == this.minY) ? false : true;
    }

    public int hashCode() {
        return hashCode(this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return Double.isNaN(this.minX);
    }

    public SpatialRelation relate(Point point) {
        if (point.getY() > getMaxY() || point.getY() < getMinY()) {
            return SpatialRelation.DISJOINT;
        }
        double d10 = this.minX;
        double d11 = this.maxX;
        double x10 = point.getX();
        if (this.ctx.isGeo()) {
            double d12 = d11 - d10;
            if (d12 < 0.0d) {
                d11 = d10 + d12 + 360.0d;
            }
            if (x10 < d10) {
                x10 += 360.0d;
            } else {
                if (x10 <= d11) {
                    return SpatialRelation.CONTAINS;
                }
                x10 -= 360.0d;
            }
        }
        return (x10 < d10 || x10 > d11) ? SpatialRelation.DISJOINT : SpatialRelation.CONTAINS;
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public SpatialRelation relateXRange(double d10, double d11) {
        double d12;
        double d13;
        double d14;
        double d15;
        double d16 = this.minX;
        double d17 = this.maxX;
        if (this.ctx.isGeo()) {
            double d18 = d17 - d16;
            if (d18 == 360.0d) {
                return SpatialRelation.CONTAINS;
            }
            if (d18 < 0.0d) {
                d17 = d16 + d18 + 360.0d;
            }
            double d19 = d11 - d10;
            if (d19 == 360.0d) {
                return SpatialRelation.WITHIN;
            }
            double d20 = d19 < 0.0d ? d10 + d19 + 360.0d : d11;
            if (d17 < d10) {
                d16 += 360.0d;
                d17 += 360.0d;
            } else if (d20 < d16) {
                d14 = d16;
                d15 = d17;
                d13 = d20 + 360.0d;
                d12 = d10 + 360.0d;
            }
            d12 = d10;
            d14 = d16;
            d15 = d17;
            d13 = d20;
        } else {
            d12 = d10;
            d13 = d11;
            d14 = d16;
            d15 = d17;
        }
        return relate_range(d14, d15, d12, d13);
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public SpatialRelation relateYRange(double d10, double d11) {
        return relate_range(this.minY, this.maxY, d10, d11);
    }

    @Override // org.locationtech.spatial4j.shape.Rectangle
    public void reset(double d10, double d11, double d12, double d13) {
        this.minX = d10;
        this.maxX = d11;
        this.minY = d12;
        this.maxY = d13;
    }

    public String toString() {
        return "Rect(minX=" + this.minX + ",maxX=" + this.maxX + ",minY=" + this.minY + ",maxY=" + this.maxY + ")";
    }

    public RectangleImpl(Point point, Point point2, SpatialContext spatialContext) {
        this(point.getX(), point2.getX(), point.getY(), point2.getY(), spatialContext);
    }

    public static boolean equals(Rectangle rectangle, Object obj) {
        if (rectangle == obj) {
            return true;
        }
        if (!(obj instanceof Rectangle)) {
            return false;
        }
        RectangleImpl rectangleImpl = (RectangleImpl) obj;
        return Double.compare(rectangleImpl.getMaxX(), rectangle.getMaxX()) == 0 && Double.compare(rectangleImpl.getMaxY(), rectangle.getMaxY()) == 0 && Double.compare(rectangleImpl.getMinX(), rectangle.getMinX()) == 0 && Double.compare(rectangleImpl.getMinY(), rectangle.getMinY()) == 0;
    }

    public static int hashCode(Rectangle rectangle) {
        long doubleToLongBits = rectangle.getMinX() != 0.0d ? Double.doubleToLongBits(rectangle.getMinX()) : 0L;
        int i10 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
        long doubleToLongBits2 = rectangle.getMaxX() != 0.0d ? Double.doubleToLongBits(rectangle.getMaxX()) : 0L;
        int i11 = (i10 * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = rectangle.getMinY() != 0.0d ? Double.doubleToLongBits(rectangle.getMinY()) : 0L;
        int i12 = (i11 * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)));
        long doubleToLongBits4 = rectangle.getMaxY() != 0.0d ? Double.doubleToLongBits(rectangle.getMaxY()) : 0L;
        return (i12 * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)));
    }

    public SpatialRelation relate(Rectangle rectangle) {
        SpatialRelation relateXRange;
        SpatialRelation relateYRange = relateYRange(rectangle.getMinY(), rectangle.getMaxY());
        SpatialRelation spatialRelation = SpatialRelation.DISJOINT;
        return (relateYRange == spatialRelation || (relateXRange = relateXRange(rectangle.getMinX(), rectangle.getMaxX())) == spatialRelation) ? spatialRelation : relateXRange == relateYRange ? relateXRange : (getMinY() == rectangle.getMinY() && getMaxY() == rectangle.getMaxY()) ? relateXRange : ((getMinX() == rectangle.getMinX() && getMaxX() == rectangle.getMaxX()) || (this.ctx.isGeo() && verticalAtDateline(this, rectangle))) ? relateYRange : SpatialRelation.INTERSECTS;
    }

    public RectangleImpl(Rectangle rectangle, SpatialContext spatialContext) {
        this(rectangle.getMinX(), rectangle.getMaxX(), rectangle.getMinY(), rectangle.getMaxY(), spatialContext);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        return (isEmpty() || shape.isEmpty()) ? SpatialRelation.DISJOINT : shape instanceof Point ? relate((Point) shape) : shape instanceof Rectangle ? relate((Rectangle) shape) : shape.relate(this).transpose();
    }
}
