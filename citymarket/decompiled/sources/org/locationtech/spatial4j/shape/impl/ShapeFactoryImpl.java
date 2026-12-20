package org.locationtech.spatial4j.shape.impl;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;
import org.locationtech.spatial4j.shape.ShapeFactory;

/* loaded from: classes3.dex */
public class ShapeFactoryImpl implements ShapeFactory {
    protected final SpatialContext ctx;
    private final boolean normWrapLongitude;

    /* JADX INFO: Access modifiers changed from: protected */
    public class GeneralShapeMultiShapeBuilder<T extends Shape> implements ShapeFactory.MultiShapeBuilder<T>, ShapeFactory.MultiPointBuilder, ShapeFactory.MultiLineStringBuilder, ShapeFactory.MultiPolygonBuilder {
        protected List<Shape> shapes = new ArrayList();

        protected GeneralShapeMultiShapeBuilder() {
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder
        public ShapeFactory.MultiLineStringBuilder add(ShapeFactory.LineStringBuilder lineStringBuilder) {
            this.shapes.add(lineStringBuilder.build());
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiShapeBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPointBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder, org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public Shape build() {
            return new ShapeCollection(this.shapes, ShapeFactoryImpl.this.ctx);
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiLineStringBuilder
        public ShapeFactory.LineStringBuilder lineString() {
            return ShapeFactoryImpl.this.lineString();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public ShapeFactory.PolygonBuilder polygon() {
            return ShapeFactoryImpl.this.polygon();
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiPolygonBuilder
        public ShapeFactory.MultiPolygonBuilder add(ShapeFactory.PolygonBuilder polygonBuilder) {
            this.shapes.add(polygonBuilder.build());
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public ShapeFactory.MultiPointBuilder pointXY(double d10, double d11) {
            this.shapes.add(ShapeFactoryImpl.this.pointXY(d10, d11));
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
        public ShapeFactory.MultiPointBuilder pointXYZ(double d10, double d11, double d12) {
            this.shapes.add(ShapeFactoryImpl.this.pointXYZ(d10, d11, d12));
            return this;
        }

        @Override // org.locationtech.spatial4j.shape.ShapeFactory.MultiShapeBuilder
        public ShapeFactory.MultiShapeBuilder<T> add(T t10) {
            this.shapes.add(t10);
            return this;
        }
    }

    public ShapeFactoryImpl(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
        this.normWrapLongitude = spatialContext.isGeo() && spatialContextFactory.normWrapLongitude;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Circle circle(double d10, double d11, double d12) {
        return circle(pointXY(d10, d11), d12);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public SpatialContext getSpatialContext() {
        return this.ctx;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public boolean isNormWrapLongitude() {
        return this.normWrapLongitude;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Shape lineString(List<Point> list, double d10) {
        return new BufferedLineString(list, d10, this.ctx.isGeo(), this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiLineStringBuilder multiLineString() {
        return new GeneralShapeMultiShapeBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiPointBuilder multiPoint() {
        return new GeneralShapeMultiShapeBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.MultiPolygonBuilder multiPolygon() {
        return new GeneralShapeMultiShapeBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public <S extends Shape> ShapeCollection<S> multiShape(List<S> list) {
        return new ShapeCollection<>(list, this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public double normDist(double d10) {
        return d10;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public double normX(double d10) {
        return this.normWrapLongitude ? DistanceUtils.normLonDEG(d10) : d10;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public double normY(double d10) {
        return d10;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public double normZ(double d10) {
        return d10;
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Point pointXY(double d10, double d11) {
        verifyX(d10);
        verifyY(d11);
        return new PointImpl(d10, d11, this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Point pointXYZ(double d10, double d11, double d12) {
        return pointXY(d10, d11);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.PolygonBuilder polygon() {
        throw new UnsupportedOperationException("Unsupported shape of this SpatialContext. Try JTS or Geo3D.");
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Rectangle rect(double d10, double d11, double d12, double d13) {
        double d14;
        double d15;
        Rectangle worldBounds = this.ctx.getWorldBounds();
        if (d12 < worldBounds.getMinY() || d13 > worldBounds.getMaxY()) {
            throw new InvalidShapeException("Y values [" + d12 + " to " + d13 + "] not in boundary " + worldBounds);
        }
        if (d12 > d13) {
            throw new InvalidShapeException("maxY must be >= minY: " + d12 + " to " + d13);
        }
        if (this.ctx.isGeo()) {
            verifyX(d10);
            verifyX(d11);
            if (d10 == 180.0d && d10 != d11) {
                d14 = d11;
                d15 = -180.0d;
            } else if (d11 == -180.0d && d10 != d11) {
                d15 = d10;
                d14 = 180.0d;
            }
            return new RectangleImpl(d15, d14, d12, d13, this.ctx);
        }
        if (d10 < worldBounds.getMinX() || d11 > worldBounds.getMaxX()) {
            throw new InvalidShapeException("X values [" + d10 + " to " + d11 + "] not in boundary " + worldBounds);
        }
        if (d10 > d11) {
            throw new InvalidShapeException("maxX must be >= minX: " + d10 + " to " + d11);
        }
        d14 = d11;
        d15 = d10;
        return new RectangleImpl(d15, d14, d12, d13, this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public void verifyX(double d10) {
        Rectangle worldBounds = this.ctx.getWorldBounds();
        if (d10 < worldBounds.getMinX() || d10 > worldBounds.getMaxX()) {
            throw new InvalidShapeException("Bad X value " + d10 + " is not in boundary " + worldBounds);
        }
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public void verifyY(double d10) {
        Rectangle worldBounds = this.ctx.getWorldBounds();
        if (d10 < worldBounds.getMinY() || d10 > worldBounds.getMaxY()) {
            throw new InvalidShapeException("Bad Y value " + d10 + " is not in boundary " + worldBounds);
        }
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public void verifyZ(double d10) {
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Circle circle(Point point, double d10) {
        if (d10 < 0.0d) {
            throw new InvalidShapeException("distance must be >= 0; got " + d10);
        }
        if (!this.ctx.isGeo()) {
            return new CircleImpl(point, d10, this.ctx);
        }
        if (d10 > 180.0d) {
            d10 = 180.0d;
        }
        return new GeoCircle(point, d10, this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public ShapeFactory.LineStringBuilder lineString() {
        return new ShapeFactory.LineStringBuilder() { // from class: org.locationtech.spatial4j.shape.impl.ShapeFactoryImpl.1
            final List<Point> points = new ArrayList();
            double bufferDistance = 0.0d;

            @Override // org.locationtech.spatial4j.shape.ShapeFactory.LineStringBuilder
            public ShapeFactory.LineStringBuilder buffer(double d10) {
                this.bufferDistance = d10;
                return this;
            }

            @Override // org.locationtech.spatial4j.shape.ShapeFactory.LineStringBuilder
            public Shape build() {
                return new BufferedLineString(this.points, this.bufferDistance, false, ShapeFactoryImpl.this.ctx);
            }

            @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
            public ShapeFactory.LineStringBuilder pointXY(double d10, double d11) {
                this.points.add(ShapeFactoryImpl.this.pointXY(d10, d11));
                return this;
            }

            @Override // org.locationtech.spatial4j.shape.ShapeFactory.PointsBuilder
            public ShapeFactory.LineStringBuilder pointXYZ(double d10, double d11, double d12) {
                this.points.add(ShapeFactoryImpl.this.pointXYZ(d10, d11, d12));
                return this;
            }
        };
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public <T extends Shape> ShapeFactory.MultiShapeBuilder<T> multiShape(Class<T> cls) {
        return new GeneralShapeMultiShapeBuilder();
    }

    @Override // org.locationtech.spatial4j.shape.ShapeFactory
    public Rectangle rect(Point point, Point point2) {
        return rect(point.getX(), point2.getX(), point.getY(), point2.getY());
    }
}
