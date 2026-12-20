package org.locationtech.spatial4j.shape.jts;

import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;
import org.locationtech.spatial4j.shape.impl.PointImpl;

/* loaded from: classes3.dex */
public class JtsPoint extends BaseShape<JtsSpatialContext> implements Point {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean empty;
    private org.locationtech.jts.geom.Point pointGeom;

    public JtsPoint(org.locationtech.jts.geom.Point point, JtsSpatialContext jtsSpatialContext) {
        super(jtsSpatialContext);
        this.pointGeom = point;
        this.empty = point.isEmpty();
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return PointImpl.equals(this, obj);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        return 0.0d;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return ((JtsSpatialContext) this.ctx).makeRectangle(this, this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Circle getBuffered(double d10, SpatialContext spatialContext) {
        return spatialContext.makeCircle(this, d10);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        return this;
    }

    public org.locationtech.jts.geom.Point getGeom() {
        return this.pointGeom;
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public double getX() {
        if (isEmpty()) {
            return Double.NaN;
        }
        return this.pointGeom.getX();
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public double getY() {
        if (isEmpty()) {
            return Double.NaN;
        }
        return this.pointGeom.getY();
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return false;
    }

    public int hashCode() {
        return PointImpl.hashCode(this);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return this.empty;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        return (isEmpty() || shape.isEmpty()) ? SpatialRelation.DISJOINT : shape instanceof Point ? equals(shape) ? SpatialRelation.INTERSECTS : SpatialRelation.DISJOINT : shape.relate(this).transpose();
    }

    @Override // org.locationtech.spatial4j.shape.Point
    public void reset(double d10, double d11) {
        CoordinateSequence coordinateSequence = this.pointGeom.getCoordinateSequence();
        coordinateSequence.setOrdinate(0, 0, d10);
        coordinateSequence.setOrdinate(0, 1, d11);
    }

    public String toString() {
        return "Pt(x=" + getX() + ",y=" + getY() + ")";
    }
}
