package org.locationtech.spatial4j.io.jts;

import java.io.Writer;
import java.text.NumberFormat;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.MultiLineString;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.MultiPolygon;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.io.GeoJSONWriter;
import org.locationtech.spatial4j.io.LegacyShapeWriter;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.jts.JtsGeometry;

/* loaded from: classes3.dex */
public class JtsGeoJSONWriter extends GeoJSONWriter {
    protected final JtsSpatialContext ctx;

    public JtsGeoJSONWriter(JtsSpatialContext jtsSpatialContext, SpatialContextFactory spatialContextFactory) {
        super(jtsSpatialContext, spatialContextFactory);
        this.ctx = jtsSpatialContext;
    }

    protected void write(Writer writer, NumberFormat numberFormat, Coordinate coordinate) {
        writer.write(91);
        writer.write(numberFormat.format(coordinate.x));
        writer.write(44);
        writer.write(numberFormat.format(coordinate.y));
        writer.write(93);
    }

    protected void write(Writer writer, NumberFormat numberFormat, CoordinateSequence coordinateSequence) {
        writer.write(91);
        int dimension = coordinateSequence.getDimension();
        for (int i10 = 0; i10 < coordinateSequence.size(); i10++) {
            if (i10 > 0) {
                writer.write(44);
            }
            writer.write(91);
            writer.write(numberFormat.format(coordinateSequence.getOrdinate(i10, 0)));
            writer.write(44);
            writer.write(numberFormat.format(coordinateSequence.getOrdinate(i10, 1)));
            if (dimension > 2) {
                double ordinate = coordinateSequence.getOrdinate(i10, 2);
                if (!Double.isNaN(ordinate)) {
                    writer.write(44);
                    writer.write(numberFormat.format(ordinate));
                }
            }
            writer.write(93);
        }
        writer.write(93);
    }

    protected void write(Writer writer, NumberFormat numberFormat, Polygon polygon) {
        writer.write(91);
        write(writer, numberFormat, polygon.getExteriorRing().getCoordinateSequence());
        for (int i10 = 0; i10 < polygon.getNumInteriorRing(); i10++) {
            writer.append(',');
            write(writer, numberFormat, polygon.getInteriorRingN(i10).getCoordinateSequence());
        }
        writer.write(93);
    }

    protected void write(Writer writer, NumberFormat numberFormat, Coordinate[] coordinateArr) {
        writer.write(91);
        for (int i10 = 0; i10 < coordinateArr.length; i10++) {
            if (i10 > 0) {
                writer.append(',');
            }
            write(writer, numberFormat, coordinateArr[i10]);
        }
        writer.write(93);
    }

    public void write(Writer writer, Geometry geometry) {
        NumberFormat makeNumberFormat = LegacyShapeWriter.makeNumberFormat(6);
        if (geometry instanceof Point) {
            writer.append("{\"type\":\"Point\",\"coordinates\":");
            write(writer, makeNumberFormat, ((Point) geometry).getCoordinate());
        } else if (geometry instanceof Polygon) {
            writer.append("{\"type\":\"Polygon\",\"coordinates\":");
            write(writer, makeNumberFormat, (Polygon) geometry);
        } else if (geometry instanceof LineString) {
            writer.append("{\"type\":\"LineString\",\"coordinates\":");
            write(writer, makeNumberFormat, ((LineString) geometry).getCoordinateSequence());
        } else {
            if (!(geometry instanceof MultiPoint)) {
                int i10 = 0;
                if (geometry instanceof MultiLineString) {
                    MultiLineString multiLineString = (MultiLineString) geometry;
                    writer.append("{\"type\":\"MultiLineString\",\"coordinates\":[");
                    while (i10 < multiLineString.getNumGeometries()) {
                        if (i10 > 0) {
                            writer.append(',');
                        }
                        write(writer, makeNumberFormat, multiLineString.getGeometryN(i10).getCoordinates());
                        i10++;
                    }
                } else if (geometry instanceof MultiPolygon) {
                    MultiPolygon multiPolygon = (MultiPolygon) geometry;
                    writer.append("{\"type\":\"MultiPolygon\",\"coordinates\":[");
                    while (i10 < multiPolygon.getNumGeometries()) {
                        if (i10 > 0) {
                            writer.append(',');
                        }
                        write(writer, makeNumberFormat, (Polygon) multiPolygon.getGeometryN(i10));
                        i10++;
                    }
                } else {
                    if (!(geometry instanceof GeometryCollection)) {
                        throw new UnsupportedOperationException("unknown: " + geometry);
                    }
                    GeometryCollection geometryCollection = (GeometryCollection) geometry;
                    writer.append("{\"type\":\"GeometryCollection\",\"geometries\":[");
                    while (i10 < geometryCollection.getNumGeometries()) {
                        if (i10 > 0) {
                            writer.append(',');
                        }
                        write(writer, geometryCollection.getGeometryN(i10));
                        i10++;
                    }
                }
                writer.append("]}");
                return;
            }
            writer.append("{\"type\":\"MultiPoint\",\"coordinates\":");
            write(writer, makeNumberFormat, ((MultiPoint) geometry).getCoordinates());
        }
        writer.append("}");
    }

    @Override // org.locationtech.spatial4j.io.GeoJSONWriter, org.locationtech.spatial4j.io.ShapeWriter
    public void write(Writer writer, Shape shape) {
        if (shape == null) {
            throw new NullPointerException("Shape can not be null");
        }
        if (shape instanceof JtsGeometry) {
            write(writer, ((JtsGeometry) shape).getGeom());
        } else {
            super.write(writer, shape);
        }
    }
}
