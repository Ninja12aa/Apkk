package org.locationtech.spatial4j.shape.impl;

import java.util.Formatter;
import java.util.Locale;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class GeoCircle extends CircleImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private double horizAxisY;
    private GeoCircle inverseCircle;

    public GeoCircle(Point point, double d10, SpatialContext spatialContext) {
        super(point, d10, spatialContext);
        init();
    }

    private void init() {
        double calcBoxByDistFromPt_yHorizAxisDEG;
        double d10 = this.radiusDEG;
        if (d10 > 90.0d) {
            if (180.0d - d10 > 0.0d) {
                double d11 = 180.0d - d10;
                double normLonDEG = DistanceUtils.normLonDEG(getCenter().getX() + 180.0d);
                double normLatDEG = DistanceUtils.normLatDEG(getCenter().getY() + 180.0d);
                double max = d11 - Math.max(Math.ulp(Math.abs(normLatDEG) + d11), Math.ulp(Math.abs(normLonDEG) + d11));
                GeoCircle geoCircle = this.inverseCircle;
                if (geoCircle != null) {
                    geoCircle.reset(normLonDEG, normLatDEG, max);
                } else {
                    this.inverseCircle = new GeoCircle(this.ctx.makePoint(normLonDEG, normLatDEG), max, this.ctx);
                }
            } else {
                this.inverseCircle = null;
            }
            calcBoxByDistFromPt_yHorizAxisDEG = getCenter().getY();
        } else {
            this.inverseCircle = null;
            calcBoxByDistFromPt_yHorizAxisDEG = this.ctx.getDistCalc().calcBoxByDistFromPt_yHorizAxisDEG(getCenter(), this.radiusDEG, this.ctx);
            if (calcBoxByDistFromPt_yHorizAxisDEG > this.enclosingBox.getMaxY()) {
                calcBoxByDistFromPt_yHorizAxisDEG = this.enclosingBox.getMaxY();
            } else if (calcBoxByDistFromPt_yHorizAxisDEG < this.enclosingBox.getMinY()) {
                calcBoxByDistFromPt_yHorizAxisDEG = this.enclosingBox.getMinY();
            }
        }
        this.horizAxisY = calcBoxByDistFromPt_yHorizAxisDEG;
    }

    private int numCornersIntersect(Rectangle rectangle) {
        boolean contains = contains(rectangle.getMinX(), rectangle.getMinY());
        if (contains(rectangle.getMinX(), rectangle.getMaxY())) {
            if (!contains) {
                return 1;
            }
        } else if (contains) {
            return 1;
        }
        if (contains(rectangle.getMaxX(), rectangle.getMinY())) {
            if (!contains) {
                return 1;
            }
        } else if (contains) {
            return 1;
        }
        if (contains(rectangle.getMaxX(), rectangle.getMaxY())) {
            if (!contains) {
                return 1;
            }
        } else if (contains) {
            return 1;
        }
        return contains ? 4 : 0;
    }

    private SpatialRelation relateRectangleCircleWrapsPole(Rectangle rectangle, SpatialContext spatialContext) {
        if (this.radiusDEG == 180.0d) {
            return SpatialRelation.CONTAINS;
        }
        double y10 = getCenter().getY() + this.radiusDEG;
        if (y10 <= 90.0d) {
            if (this.point.getY() - this.radiusDEG < -90.0d && rectangle.getMaxY() <= ((-90.0d) - r0) - 90.0d) {
                return SpatialRelation.CONTAINS;
            }
        } else if (rectangle.getMinY() >= 90.0d - (y10 - 90.0d)) {
            return SpatialRelation.CONTAINS;
        }
        if (rectangle.getWidth() == 360.0d) {
            return SpatialRelation.INTERSECTS;
        }
        int numCornersIntersect = numCornersIntersect(rectangle);
        double x10 = getCenter().getX();
        if (numCornersIntersect == 4) {
            double d10 = x10 <= 0.0d ? x10 + 180.0d : x10 - 180.0d;
            return rectangle.relateXRange(d10, d10).intersects() ? SpatialRelation.INTERSECTS : SpatialRelation.CONTAINS;
        }
        if (numCornersIntersect == 0 && !rectangle.relateXRange(x10, x10).intersects()) {
            return SpatialRelation.DISJOINT;
        }
        return SpatialRelation.INTERSECTS;
    }

    @Override // org.locationtech.spatial4j.shape.impl.CircleImpl
    protected double getYAxis() {
        return this.horizAxisY;
    }

    @Override // org.locationtech.spatial4j.shape.impl.CircleImpl
    protected SpatialRelation relateRectanglePhase2(Rectangle rectangle, SpatialRelation spatialRelation) {
        GeoCircle geoCircle = this.inverseCircle;
        if (geoCircle != null) {
            return geoCircle.relate(rectangle).inverse();
        }
        if (this.enclosingBox.getWidth() == 360.0d) {
            return relateRectangleCircleWrapsPole(rectangle, this.ctx);
        }
        if (!this.enclosingBox.getCrossesDateLine() && !rectangle.getCrossesDateLine()) {
            return super.relateRectanglePhase2(rectangle, spatialRelation);
        }
        if (rectangle.getWidth() == 360.0d) {
            return SpatialRelation.INTERSECTS;
        }
        int numCornersIntersect = numCornersIntersect(rectangle);
        if (numCornersIntersect == 4) {
            return rectangle.relateXRange(this.enclosingBox.getMinX(), this.enclosingBox.getMaxX()) == SpatialRelation.WITHIN ? SpatialRelation.CONTAINS : SpatialRelation.INTERSECTS;
        }
        if (numCornersIntersect > 0) {
            return SpatialRelation.INTERSECTS;
        }
        if (rectangle.relateYRange(getYAxis(), getYAxis()).intersects() && rectangle.relateXRange(this.enclosingBox.getMinX(), this.enclosingBox.getMaxX()).intersects()) {
            return SpatialRelation.INTERSECTS;
        }
        if (rectangle.relateXRange(getXAxis(), getXAxis()).intersects()) {
            if (rectangle.relateYRange(getCenter().getY() - this.radiusDEG, getCenter().getY() + this.radiusDEG).intersects()) {
                return SpatialRelation.INTERSECTS;
            }
        }
        return SpatialRelation.DISJOINT;
    }

    @Override // org.locationtech.spatial4j.shape.impl.CircleImpl, org.locationtech.spatial4j.shape.Circle
    public void reset(double d10, double d11, double d12) {
        super.reset(d10, d11, d12);
        init();
    }

    @Override // org.locationtech.spatial4j.shape.impl.CircleImpl
    public String toString() {
        return "Circle(" + this.point + ", d=" + new Formatter(Locale.ROOT).format("%.1f° %.2fkm", Double.valueOf(this.radiusDEG), Double.valueOf(DistanceUtils.degrees2Dist(this.radiusDEG, 6371.0087714d))).toString() + PolyshapeWriter.KEY_ARG_END;
    }
}
