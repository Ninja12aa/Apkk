package org.locationtech.spatial4j.context;

import java.util.List;
import org.locationtech.spatial4j.distance.CartesianDistCalc;
import org.locationtech.spatial4j.distance.DistanceCalculator;
import org.locationtech.spatial4j.distance.GeodesicSphereDistCalc;
import org.locationtech.spatial4j.io.BinaryCodec;
import org.locationtech.spatial4j.io.LegacyShapeWriter;
import org.locationtech.spatial4j.io.SupportedFormats;
import org.locationtech.spatial4j.io.WKTReader;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;
import org.locationtech.spatial4j.shape.ShapeFactory;
import org.locationtech.spatial4j.shape.impl.RectangleImpl;

/* loaded from: classes3.dex */
public class SpatialContext {
    public static final SpatialContext GEO = new SpatialContext(new SpatialContextFactory());
    private final BinaryCodec binaryCodec;
    private final DistanceCalculator calculator;
    private final SupportedFormats formats;
    private final boolean geo;
    private final ShapeFactory shapeFactory;
    private final Rectangle worldBounds;

    public SpatialContext(SpatialContextFactory spatialContextFactory) {
        this.geo = spatialContextFactory.geo;
        this.shapeFactory = spatialContextFactory.makeShapeFactory(this);
        DistanceCalculator distanceCalculator = spatialContextFactory.distCalc;
        this.calculator = distanceCalculator == null ? isGeo() ? new GeodesicSphereDistCalc.Haversine() : new CartesianDistCalc() : distanceCalculator;
        Rectangle rectangle = spatialContextFactory.worldBounds;
        boolean isGeo = isGeo();
        if (rectangle == null) {
            this.worldBounds = isGeo ? new RectangleImpl(-180.0d, 180.0d, -90.0d, 90.0d, this) : new RectangleImpl(-1.7976931348623157E308d, Double.MAX_VALUE, -1.7976931348623157E308d, Double.MAX_VALUE, this);
        } else {
            if (isGeo && !rectangle.equals(new RectangleImpl(-180.0d, 180.0d, -90.0d, 90.0d, this))) {
                throw new IllegalArgumentException("for geo (lat/lon), bounds must be " + GEO.getWorldBounds());
            }
            if (rectangle.getMinX() > rectangle.getMaxX()) {
                throw new IllegalArgumentException("worldBounds minX should be <= maxX: " + rectangle);
            }
            if (rectangle.getMinY() > rectangle.getMaxY()) {
                throw new IllegalArgumentException("worldBounds minY should be <= maxY: " + rectangle);
            }
            this.worldBounds = new RectangleImpl(rectangle, this);
        }
        this.binaryCodec = spatialContextFactory.makeBinaryCodec(this);
        spatialContextFactory.checkDefaultFormats();
        this.formats = spatialContextFactory.makeFormats(this);
    }

    private static SpatialContextFactory initFromLegacyConstructor(boolean z10, DistanceCalculator distanceCalculator, Rectangle rectangle) {
        SpatialContextFactory spatialContextFactory = new SpatialContextFactory();
        spatialContextFactory.geo = z10;
        spatialContextFactory.distCalc = distanceCalculator;
        spatialContextFactory.worldBounds = rectangle;
        return spatialContextFactory;
    }

    public double calcDistance(Point point, double d10, double d11) {
        return getDistCalc().distance(point, d10, d11);
    }

    public BinaryCodec getBinaryCodec() {
        return this.binaryCodec;
    }

    public DistanceCalculator getDistCalc() {
        return this.calculator;
    }

    public SupportedFormats getFormats() {
        return this.formats;
    }

    public ShapeFactory getShapeFactory() {
        return this.shapeFactory;
    }

    @Deprecated
    public WKTReader getWktShapeParser() {
        return (WKTReader) this.formats.getWktReader();
    }

    public Rectangle getWorldBounds() {
        return this.worldBounds;
    }

    public boolean isGeo() {
        return this.geo;
    }

    @Deprecated
    public boolean isNormWrapLongitude() {
        return this.shapeFactory.isNormWrapLongitude();
    }

    @Deprecated
    public Shape makeBufferedLineString(List<Point> list, double d10) {
        return this.shapeFactory.lineString(list, d10);
    }

    @Deprecated
    public Circle makeCircle(double d10, double d11, double d12) {
        return this.shapeFactory.circle(d10, d11, d12);
    }

    @Deprecated
    public <S extends Shape> ShapeCollection<S> makeCollection(List<S> list) {
        return this.shapeFactory.multiShape(list);
    }

    @Deprecated
    public Shape makeLineString(List<Point> list) {
        return this.shapeFactory.lineString(list, 0.0d);
    }

    @Deprecated
    public Point makePoint(double d10, double d11) {
        return this.shapeFactory.pointXY(d10, d11);
    }

    @Deprecated
    public Rectangle makeRectangle(double d10, double d11, double d12, double d13) {
        return this.shapeFactory.rect(d10, d11, d12, d13);
    }

    @Deprecated
    public double normX(double d10) {
        return this.shapeFactory.normX(d10);
    }

    @Deprecated
    public double normY(double d10) {
        return this.shapeFactory.normY(d10);
    }

    @Deprecated
    public Shape readShape(String str) {
        return this.formats.read(str);
    }

    @Deprecated
    public Shape readShapeFromWkt(String str) {
        return getWktShapeParser().parse(str);
    }

    public String toString() {
        SpatialContext spatialContext = GEO;
        if (equals(spatialContext)) {
            return spatialContext.getClass().getSimpleName() + ".GEO";
        }
        return getClass().getSimpleName() + "{geo=" + this.geo + ", calculator=" + this.calculator + ", worldBounds=" + this.worldBounds + '}';
    }

    @Deprecated
    public void verifyX(double d10) {
        this.shapeFactory.verifyX(d10);
    }

    @Deprecated
    public void verifyY(double d10) {
        this.shapeFactory.verifyY(d10);
    }

    @Deprecated
    public SpatialContext(boolean z10) {
        this(initFromLegacyConstructor(z10, null, null));
    }

    public double calcDistance(Point point, Point point2) {
        return getDistCalc().distance(point, point2);
    }

    @Deprecated
    public Circle makeCircle(Point point, double d10) {
        return this.shapeFactory.circle(point, d10);
    }

    @Deprecated
    public Rectangle makeRectangle(Point point, Point point2) {
        return this.shapeFactory.rect(point, point2);
    }

    @Deprecated
    public String toString(Shape shape) {
        return LegacyShapeWriter.writeShape(shape);
    }

    @Deprecated
    public SpatialContext(boolean z10, DistanceCalculator distanceCalculator, Rectangle rectangle) {
        this(initFromLegacyConstructor(z10, distanceCalculator, rectangle));
    }
}
