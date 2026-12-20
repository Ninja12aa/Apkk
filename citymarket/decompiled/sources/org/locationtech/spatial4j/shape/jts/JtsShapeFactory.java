package org.locationtech.spatial4j.shape.jts;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.jts.algorithm.CGAlgorithms;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.util.GeometricShapeFactory;
import org.locationtech.spatial4j.context.jts.DatelineRule;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContextFactory;
import org.locationtech.spatial4j.context.jts.ValidationRule;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeFactory;
import org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl;

/* loaded from: classes3.dex */
public class JtsShapeFactory extends ShapeFactoryImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static final LinearRing[] EMPTY_HOLES = new LinearRing[0];
    protected final boolean allowMultiOverlap;
    protected final boolean autoIndex;
    protected final DatelineRule datelineRule;
    protected final GeometryFactory geometryFactory;
    protected final boolean useJtsLineString;
    protected final boolean useJtsMulti;
    protected final boolean useJtsPoint;
    protected final ValidationRule validationRule;

    private abstract class CoordinatesAccumulator<T extends CoordinatesAccumulator> {
        protected List<Coordinate> coordinates;

        private CoordinatesAccumulator() {
            this.coordinates = new ArrayList();
        }

        protected Coordinate[] getCoordsArray() {
            List<Coordinate> list = this.coordinates;
            return (Coordinate[]) list.toArray(new Coordinate[list.size()]);
        }

        protected T getThis() {
            return this;
        }

        public T pointXY(double d10, double d11) {
            return pointXYZ(d10, d11, Double.NaN);
        }

        public T pointXYZ(double d10, double d11, double d12) {
            JtsShapeFactory.this.verifyX(d10);
            JtsShapeFactory.this.verifyY(d11);
            this.coordinates.add(new Coordinate(d10, d11, d12));
            return getThis();
        }
    }

    private class JtsLineStringBuilder extends CoordinatesAccumulator<JtsLineStringBuilder> implements ShapeFactory.LineStringBuilder {
        protected double bufDistance;

        public JtsLineStringBuilder() {
            super();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.LineStringBuilder
        public ShapeFactory.LineStringBuilder buffer(double d10) {
            this.bufDistance = d10;
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.LineStringBuilder
        public Shape build() {
            Geometry buildLineStringGeom = buildLineStringGeom();
            double d10 = this.bufDistance;
            if (d10 != 0.0d) {
                buildLineStringGeom = buildLineStringGeom.buffer(d10);
            }
            return JtsShapeFactory.this.makeShape(buildLineStringGeom);
        }

        LineString buildLineStringGeom() {
            return JtsShapeFactory.this.geometryFactory.createLineString(getCoordsArray());
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$LineStringBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.LineStringBuilder pointXY(double d10, double d11) {
            return super.pointXY(d10, d11);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$LineStringBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.LineStringBuilder pointXYZ(double d10, double d11, double d12) {
            return super.pointXYZ(d10, d11, d12);
        }
    }

    private class JtsMultiLineStringBuilder implements ShapeFactory.MultiLineStringBuilder {
        List<LineString> geoms;

        private JtsMultiLineStringBuilder() {
            this.geoms = new ArrayList();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder
        public ShapeFactory.MultiLineStringBuilder add(ShapeFactory.LineStringBuilder lineStringBuilder) {
            this.geoms.add(((JtsLineStringBuilder) lineStringBuilder).buildLineStringGeom());
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public Shape build() {
            JtsShapeFactory jtsShapeFactory = JtsShapeFactory.this;
            GeometryFactory geometryFactory = jtsShapeFactory.geometryFactory;
            List<LineString> list = this.geoms;
            return jtsShapeFactory.makeShape(geometryFactory.createMultiLineString((LineString[]) list.toArray(new LineString[list.size()])));
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder
        public ShapeFactory.LineStringBuilder lineString() {
            return JtsShapeFactory.this.new JtsLineStringBuilder();
        }
    }

    private class JtsMultiPointBuilder extends CoordinatesAccumulator<JtsMultiPointBuilder> implements ShapeFactory.MultiPointBuilder {
        private JtsMultiPointBuilder() {
            super();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPointBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public Shape build() {
            JtsShapeFactory jtsShapeFactory = JtsShapeFactory.this;
            return jtsShapeFactory.makeShape(jtsShapeFactory.geometryFactory.createMultiPoint(getCoordsArray()));
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$MultiPointBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.MultiPointBuilder pointXY(double d10, double d11) {
            return super.pointXY(d10, d11);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$MultiPointBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.MultiPointBuilder pointXYZ(double d10, double d11, double d12) {
            return super.pointXYZ(d10, d11, d12);
        }
    }

    private class JtsMultiPolygonBuilder implements ShapeFactory.MultiPolygonBuilder {
        List<Polygon> geoms;

        private JtsMultiPolygonBuilder() {
            this.geoms = new ArrayList();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public ShapeFactory.MultiPolygonBuilder add(ShapeFactory.PolygonBuilder polygonBuilder) {
            this.geoms.add(((JtsPolygonBuilder) polygonBuilder).buildPolygonGeom());
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public Shape build() {
            JtsShapeFactory jtsShapeFactory = JtsShapeFactory.this;
            GeometryFactory geometryFactory = jtsShapeFactory.geometryFactory;
            List<Polygon> list = this.geoms;
            return jtsShapeFactory.makeShape(geometryFactory.createMultiPolygon((Polygon[]) list.toArray(new Polygon[list.size()])));
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public ShapeFactory.PolygonBuilder polygon() {
            return new JtsPolygonBuilder();
        }
    }

    private class JtsMultiShapeBuilder<T extends Shape> extends ShapeFactoryImpl.GeneralShapeMultiShapeBuilder<T> {
        private JtsMultiShapeBuilder() {
            super();
        }

        @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl.GeneralShapeMultiShapeBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiShapeBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPointBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public Shape build() {
            Geometry geom;
            ArrayList arrayList = new ArrayList(this.shapes.size());
            Class<?> cls = null;
            for (Shape shape : this.shapes) {
                if (cls != null && cls != shape.getClass()) {
                    return super.build();
                }
                if (shape instanceof JtsGeometry) {
                    geom = ((JtsGeometry) shape).getGeom();
                } else {
                    if (!(shape instanceof JtsPoint)) {
                        return super.build();
                    }
                    geom = ((JtsPoint) shape).getGeom();
                }
                arrayList.add(geom);
                cls = shape.getClass();
            }
            JtsShapeFactory jtsShapeFactory = JtsShapeFactory.this;
            return jtsShapeFactory.makeShapeFromGeometry(jtsShapeFactory.geometryFactory.buildGeometry(arrayList));
        }
    }

    private class JtsPolygonBuilder extends CoordinatesAccumulator<JtsPolygonBuilder> implements ShapeFactory.PolygonBuilder {
        List<LinearRing> holes;

        private class JtsHoleBuilder extends CoordinatesAccumulator<JtsHoleBuilder> implements ShapeFactory.PolygonBuilder.HoleBuilder {
            private JtsHoleBuilder() {
                super();
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$PolygonBuilder$HoleBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
            @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
            public /* bridge */ /* synthetic */ ShapeFactory.PolygonBuilder.HoleBuilder pointXY(double d10, double d11) {
                return super.pointXY(d10, d11);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$PolygonBuilder$HoleBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
            @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
            public /* bridge */ /* synthetic */ ShapeFactory.PolygonBuilder.HoleBuilder pointXYZ(double d10, double d11, double d12) {
                return super.pointXYZ(d10, d11, d12);
            }

            @Override // org.locationtech.spatial4j.shape.ShapeFactory.PolygonBuilder.HoleBuilder
            public JtsPolygonBuilder endHole() {
                LinearRing createLinearRing = JtsShapeFactory.this.geometryFactory.createLinearRing(getCoordsArray());
                JtsPolygonBuilder jtsPolygonBuilder = JtsPolygonBuilder.this;
                if (jtsPolygonBuilder.holes == null) {
                    jtsPolygonBuilder.holes = new ArrayList(4);
                }
                JtsPolygonBuilder.this.holes.add(createLinearRing);
                return JtsPolygonBuilder.this;
            }
        }

        private JtsPolygonBuilder() {
            super();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PolygonBuilder
        public Shape build() {
            return JtsShapeFactory.this.makeShapeFromGeometry(buildPolygonGeom());
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PolygonBuilder
        public Shape buildOrRect() {
            Geometry buildPolygonGeom = buildPolygonGeom();
            return buildPolygonGeom.isRectangle() ? JtsShapeFactory.this.makeRectFromRectangularPoly(buildPolygonGeom) : JtsShapeFactory.this.makeShapeFromGeometry(buildPolygonGeom);
        }

        Polygon buildPolygonGeom() {
            LinearRing createLinearRing = JtsShapeFactory.this.geometryFactory.createLinearRing(getCoordsArray());
            List<LinearRing> list = this.holes;
            return JtsShapeFactory.this.geometryFactory.createPolygon(createLinearRing, list == null ? JtsShapeFactory.EMPTY_HOLES : (LinearRing[]) list.toArray(new LinearRing[list.size()]));
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$PolygonBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.PolygonBuilder pointXY(double d10, double d11) {
            return super.pointXY(d10, d11);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.locationtech.spatial4j.shape.ShapeFactory$PolygonBuilder, org.locationtech.spatial4j.shape.jts.JtsShapeFactory$CoordinatesAccumulator] */
        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public /* bridge */ /* synthetic */ ShapeFactory.PolygonBuilder pointXYZ(double d10, double d11, double d12) {
            return super.pointXYZ(d10, d11, d12);
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PolygonBuilder
        public JtsHoleBuilder hole() {
            return new JtsHoleBuilder();
        }
    }

    public JtsShapeFactory(JtsSpatialContext jtsSpatialContext, JtsSpatialContextFactory jtsSpatialContextFactory) {
        super(jtsSpatialContext, jtsSpatialContextFactory);
        this.geometryFactory = jtsSpatialContextFactory.getGeometryFactory();
        this.allowMultiOverlap = jtsSpatialContextFactory.allowMultiOverlap;
        this.useJtsPoint = jtsSpatialContextFactory.useJtsPoint;
        this.useJtsLineString = jtsSpatialContextFactory.useJtsLineString;
        this.useJtsMulti = jtsSpatialContextFactory.useJtsMulti;
        this.datelineRule = jtsSpatialContextFactory.datelineRule;
        this.validationRule = jtsSpatialContextFactory.validationRule;
        this.autoIndex = jtsSpatialContextFactory.autoIndex;
    }

    public DatelineRule getDatelineRule() {
        return this.datelineRule;
    }

    public GeometryFactory getGeometryFactory() {
        return this.geometryFactory;
    }

    public Geometry getGeometryFrom(Shape shape) {
        if (shape instanceof JtsGeometry) {
            return ((JtsGeometry) shape).getGeom();
        }
        if (shape instanceof JtsPoint) {
            return ((JtsPoint) shape).getGeom();
        }
        if (shape instanceof Point) {
            Point point = (Point) shape;
            return this.geometryFactory.createPoint(new Coordinate(point.getX(), point.getY()));
        }
        if (shape instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) shape;
            if (!rectangle.getCrossesDateLine()) {
                return this.geometryFactory.toGeometry(new Envelope(rectangle.getMinX(), rectangle.getMaxX(), rectangle.getMinY(), rectangle.getMaxY()));
            }
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(this.geometryFactory.toGeometry(new Envelope(rectangle.getMinX(), this.ctx.getWorldBounds().getMaxX(), rectangle.getMinY(), rectangle.getMaxY())));
            arrayList.add(this.geometryFactory.toGeometry(new Envelope(this.ctx.getWorldBounds().getMinX(), rectangle.getMaxX(), rectangle.getMinY(), rectangle.getMaxY())));
            return this.geometryFactory.buildGeometry(arrayList);
        }
        if (!(shape instanceof Circle)) {
            throw new InvalidShapeException("can't make Geometry from: " + shape);
        }
        Circle circle = (Circle) shape;
        if (circle.getBoundingBox().getCrossesDateLine()) {
            throw new IllegalArgumentException("Doesn't support dateline cross yet: " + circle);
        }
        GeometricShapeFactory geometricShapeFactory = new GeometricShapeFactory(this.geometryFactory);
        geometricShapeFactory.setSize(circle.getBoundingBox().getWidth());
        geometricShapeFactory.setNumPoints(100);
        geometricShapeFactory.setCentre(new Coordinate(circle.getCenter().getX(), circle.getCenter().getY()));
        return geometricShapeFactory.createCircle();
    }

    public ValidationRule getValidationRule() {
        return this.validationRule;
    }

    public boolean isAllowMultiOverlap() {
        return this.allowMultiOverlap;
    }

    public boolean isAutoIndex() {
        return this.autoIndex;
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public Shape lineString(List<Point> list, double d10) {
        if (!useJtsLineString()) {
            return super.lineString(list, d10);
        }
        int size = list.size();
        Coordinate[] coordinateArr = new Coordinate[size];
        for (int i10 = 0; i10 < size; i10++) {
            Point point = list.get(i10);
            if (point instanceof JtsPoint) {
                coordinateArr[i10] = ((JtsPoint) point).getGeom().getCoordinate();
            } else {
                coordinateArr[i10] = new Coordinate(point.getX(), point.getY());
            }
        }
        JtsGeometry makeShape = makeShape(this.geometryFactory.createLineString(coordinateArr));
        return d10 != 0.0d ? makeShape.getBuffered(d10, this.ctx) : makeShape;
    }

    public Rectangle makeRectFromRectangularPoly(Geometry geometry) {
        Envelope envelopeInternal = geometry.getEnvelopeInternal();
        return (!this.ctx.isGeo() || getDatelineRule() == DatelineRule.none || (getDatelineRule() != DatelineRule.ccwRect ? envelopeInternal.getWidth() <= 180.0d : !(CGAlgorithms.isCCW(geometry.getCoordinates()) ^ true))) ? rect(envelopeInternal.getMinX(), envelopeInternal.getMaxX(), envelopeInternal.getMinY(), envelopeInternal.getMaxY()) : rect(envelopeInternal.getMaxX(), envelopeInternal.getMinX(), envelopeInternal.getMinY(), envelopeInternal.getMaxY());
    }

    public JtsGeometry makeShape(Geometry geometry) {
        return makeShape(geometry, this.datelineRule != DatelineRule.none, this.allowMultiOverlap);
    }

    public Shape makeShapeFromGeometry(Geometry geometry) {
        Geometry buffer;
        int i10 = 0;
        if (geometry instanceof GeometryCollection) {
            if (!this.useJtsMulti || geometry.getClass() == GeometryCollection.class) {
                ArrayList arrayList = new ArrayList(geometry.getNumGeometries());
                while (i10 < geometry.getNumGeometries()) {
                    arrayList.add(makeShapeFromGeometry(geometry.getGeometryN(i10)));
                    i10++;
                }
                return multiShape(arrayList);
            }
        } else {
            if (geometry instanceof org.locationtech.jts.geom.Point) {
                org.locationtech.jts.geom.Point point = (org.locationtech.jts.geom.Point) geometry;
                return pointXY(point.getX(), point.getY());
            }
            if ((geometry instanceof LineString) && !useJtsLineString()) {
                LineString lineString = (LineString) geometry;
                ArrayList arrayList2 = new ArrayList(lineString.getNumPoints());
                while (i10 < lineString.getNumPoints()) {
                    Coordinate coordinateN = lineString.getCoordinateN(i10);
                    arrayList2.add(pointXY(coordinateN.x, coordinateN.y));
                    i10++;
                }
                return lineString(arrayList2, 0.0d);
            }
        }
        try {
            JtsGeometry makeShape = makeShape(geometry);
            if (getValidationRule() == ValidationRule.none) {
                return makeShape;
            }
            makeShape.validate();
            return makeShape;
        } catch (RuntimeException e10) {
            if (getValidationRule() == ValidationRule.repairConvexHull) {
                buffer = geometry.convexHull();
            } else {
                if (getValidationRule() != ValidationRule.repairBuffer0) {
                    throw e10;
                }
                buffer = geometry.buffer(0.0d);
            }
            return makeShape(buffer);
        }
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiLineStringBuilder multiLineString() {
        return !this.useJtsMulti ? super.multiLineString() : new JtsMultiLineStringBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiPointBuilder multiPoint() {
        return !this.useJtsMulti ? super.multiPoint() : new JtsMultiPointBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiPolygonBuilder multiPolygon() {
        return !this.useJtsMulti ? super.multiPolygon() : new JtsMultiPolygonBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public <T extends Shape> ShapeFactory.MultiShapeBuilder<T> multiShape(Class<T> cls) {
        return !useJtsMulti() ? super.multiShape(cls) : new JtsMultiShapeBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public double normDist(double d10) {
        return this.geometryFactory.getPrecisionModel().makePrecise(d10);
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public double normX(double d10) {
        return this.geometryFactory.getPrecisionModel().makePrecise(super.normX(d10));
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public double normY(double d10) {
        return this.geometryFactory.getPrecisionModel().makePrecise(super.normY(d10));
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public double normZ(double d10) {
        return this.geometryFactory.getPrecisionModel().makePrecise(super.normZ(d10));
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public Point pointXY(double d10, double d11) {
        return pointXYZ(d10, d11, Double.NaN);
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public Point pointXYZ(double d10, double d11, double d12) {
        if (!useJtsPoint()) {
            return super.pointXY(d10, d11);
        }
        verifyX(d10);
        verifyY(d11);
        verifyZ(d12);
        return new JtsPoint(this.geometryFactory.createPoint(Double.isNaN(d10) ? null : new Coordinate(d10, d11, d12)), (JtsSpatialContext) this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.PolygonBuilder polygon() {
        return new JtsPolygonBuilder();
    }

    public boolean useJtsLineString() {
        return this.useJtsLineString;
    }

    public boolean useJtsMulti() {
        return this.useJtsMulti;
    }

    public boolean useJtsPoint() {
        return this.useJtsPoint;
    }

    @Override // org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl, org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.LineStringBuilder lineString() {
        return !useJtsLineString() ? super.lineString() : new JtsLineStringBuilder();
    }

    public JtsGeometry makeShape(Geometry geometry, boolean z10, boolean z11) {
        JtsGeometry jtsGeometry = new JtsGeometry(geometry, (JtsSpatialContext) this.ctx, z10, z11);
        if (isAutoIndex()) {
            jtsGeometry.index();
        }
        return jtsGeometry;
    }
}
