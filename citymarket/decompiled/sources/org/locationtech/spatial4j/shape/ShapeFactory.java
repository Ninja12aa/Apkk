package org.locationtech.spatial4j.shape;

import java.util.List;
import org.locationtech.spatial4j.context.SpatialContext;

/* loaded from: classes3.dex */
public interface ShapeFactory {

    public interface LineStringBuilder extends PointsBuilder<LineStringBuilder> {
        LineStringBuilder buffer(double d10);

        Shape build();
    }

    public interface MultiLineStringBuilder {
        MultiLineStringBuilder add(LineStringBuilder lineStringBuilder);

        Shape build();

        LineStringBuilder lineString();
    }

    public interface MultiPointBuilder extends PointsBuilder<MultiPointBuilder> {
        Shape build();
    }

    public interface MultiPolygonBuilder {
        MultiPolygonBuilder add(PolygonBuilder polygonBuilder);

        Shape build();

        PolygonBuilder polygon();
    }

    public interface MultiShapeBuilder<T extends Shape> {
        MultiShapeBuilder<T> add(T t10);

        Shape build();
    }

    public interface PointsBuilder<T> {
        T pointXY(double d10, double d11);

        T pointXYZ(double d10, double d11, double d12);
    }

    public interface PolygonBuilder extends PointsBuilder<PolygonBuilder> {

        public interface HoleBuilder extends PointsBuilder<HoleBuilder> {
            PolygonBuilder endHole();
        }

        Shape build();

        Shape buildOrRect();

        HoleBuilder hole();
    }

    Circle circle(double d10, double d11, double d12);

    Circle circle(Point point, double d10);

    SpatialContext getSpatialContext();

    boolean isNormWrapLongitude();

    @Deprecated
    Shape lineString(List<Point> list, double d10);

    LineStringBuilder lineString();

    MultiLineStringBuilder multiLineString();

    MultiPointBuilder multiPoint();

    MultiPolygonBuilder multiPolygon();

    @Deprecated
    <S extends Shape> ShapeCollection<S> multiShape(List<S> list);

    <T extends Shape> MultiShapeBuilder<T> multiShape(Class<T> cls);

    double normDist(double d10);

    double normX(double d10);

    double normY(double d10);

    double normZ(double d10);

    Point pointXY(double d10, double d11);

    Point pointXYZ(double d10, double d11, double d12);

    PolygonBuilder polygon();

    Rectangle rect(double d10, double d11, double d12, double d13);

    Rectangle rect(Point point, Point point2);

    void verifyX(double d10);

    void verifyY(double d10);

    void verifyZ(double d10);
}
