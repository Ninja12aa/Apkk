package org.locationtech.spatial4j.io.jts;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.jts.JtsGeometry;

/* loaded from: classes3.dex */
public class JtsPolyshapeWriter extends PolyshapeWriter {
    protected final JtsSpatialContext ctx;

    public JtsPolyshapeWriter(JtsSpatialContext jtsSpatialContext, SpatialContextFactory spatialContextFactory) {
        super(jtsSpatialContext, spatialContextFactory);
        this.ctx = jtsSpatialContext;
    }

    protected void write(PolyshapeWriter.Encoder encoder, CoordinateSequence coordinateSequence) {
        coordinateSequence.getDimension();
        for (int i10 = 0; i10 < coordinateSequence.size(); i10++) {
            encoder.write(coordinateSequence.getOrdinate(i10, 0), coordinateSequence.getOrdinate(i10, 1));
        }
    }

    public void write(PolyshapeWriter.Encoder encoder, Geometry geometry) {
        if (geometry instanceof Point) {
            encoder.write(PolyshapeWriter.KEY_POINT);
            write(encoder, ((Point) geometry).getCoordinateSequence());
            return;
        }
        if (geometry instanceof Polygon) {
            write(encoder, (Polygon) geometry);
            return;
        }
        if (geometry instanceof LineString) {
            encoder.write(PolyshapeWriter.KEY_LINE);
            write(encoder, ((LineString) geometry).getCoordinateSequence());
            return;
        }
        if (geometry instanceof MultiPoint) {
            encoder.write(PolyshapeWriter.KEY_MULTIPOINT);
            write(encoder, ((MultiPoint) geometry).getCoordinates());
            return;
        }
        if (!(geometry instanceof GeometryCollection)) {
            throw new UnsupportedOperationException("unknown: " + geometry);
        }
        GeometryCollection geometryCollection = (GeometryCollection) geometry;
        for (int i10 = 0; i10 < geometryCollection.getNumGeometries(); i10++) {
            if (i10 > 0) {
                encoder.seperator();
            }
            write(encoder, geometryCollection.getGeometryN(i10));
        }
    }

    protected void write(PolyshapeWriter.Encoder encoder, Polygon polygon) {
        encoder.write(PolyshapeWriter.KEY_POLYGON);
        write(encoder, polygon.getExteriorRing().getCoordinateSequence());
        for (int i10 = 0; i10 < polygon.getNumInteriorRing(); i10++) {
            encoder.startRing();
            write(encoder, polygon.getInteriorRingN(i10).getCoordinateSequence());
        }
    }

    @Override // org.locationtech.spatial4j.io.PolyshapeWriter
    public void write(PolyshapeWriter.Encoder encoder, Shape shape) {
        if (shape == null) {
            throw new NullPointerException("Shape can not be null");
        }
        if (shape instanceof JtsGeometry) {
            write(encoder, ((JtsGeometry) shape).getGeom());
        } else {
            super.write(encoder, shape);
        }
    }

    protected void write(PolyshapeWriter.Encoder encoder, Coordinate[] coordinateArr) {
        for (int i10 = 0; i10 < coordinateArr.length; i10++) {
            encoder.write(coordinateArr[i10].x, coordinateArr[i10].y);
        }
    }
}
