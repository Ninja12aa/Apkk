package org.locationtech.spatial4j.io.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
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

/* loaded from: classes3.dex */
public class GeometryAsGeoJSONSerializer extends JsonSerializer<Geometry> {
    protected void write(JsonGenerator jsonGenerator, Coordinate coordinate) {
        jsonGenerator.writeStartArray();
        jsonGenerator.writeNumber(coordinate.x);
        jsonGenerator.writeNumber(coordinate.y);
        jsonGenerator.writeEndArray();
    }

    public void serialize(Geometry geometry, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeFieldName("type");
        jsonGenerator.writeString(geometry.getClass().getSimpleName());
        if (geometry instanceof Point) {
            jsonGenerator.writeFieldName("coordinates");
            write(jsonGenerator, ((Point) geometry).getCoordinate());
        } else if (geometry instanceof Polygon) {
            jsonGenerator.writeFieldName("coordinates");
            write(jsonGenerator, (Polygon) geometry);
        } else if (geometry instanceof LineString) {
            jsonGenerator.writeFieldName("coordinates");
            write(jsonGenerator, ((LineString) geometry).getCoordinateSequence());
        } else {
            if (geometry instanceof MultiPoint) {
                jsonGenerator.writeFieldName("coordinates");
                write(jsonGenerator, ((MultiPoint) geometry).getCoordinates());
                return;
            }
            int i10 = 0;
            if (geometry instanceof MultiLineString) {
                MultiLineString multiLineString = (MultiLineString) geometry;
                jsonGenerator.writeFieldName("coordinates");
                jsonGenerator.writeStartArray();
                while (i10 < multiLineString.getNumGeometries()) {
                    write(jsonGenerator, multiLineString.getGeometryN(i10).getCoordinates());
                    i10++;
                }
            } else if (geometry instanceof MultiPolygon) {
                MultiPolygon multiPolygon = (MultiPolygon) geometry;
                jsonGenerator.writeFieldName("coordinates");
                jsonGenerator.writeStartArray();
                while (i10 < multiPolygon.getNumGeometries()) {
                    write(jsonGenerator, (Polygon) multiPolygon.getGeometryN(i10));
                    i10++;
                }
            } else {
                if (!(geometry instanceof GeometryCollection)) {
                    throw new UnsupportedOperationException("unknown: " + geometry);
                }
                GeometryCollection geometryCollection = (GeometryCollection) geometry;
                jsonGenerator.writeFieldName("geometries");
                jsonGenerator.writeStartArray();
                while (i10 < geometryCollection.getNumGeometries()) {
                    serialize(geometryCollection.getGeometryN(i10), jsonGenerator, serializerProvider);
                    i10++;
                }
            }
            jsonGenerator.writeEndArray();
        }
        jsonGenerator.writeEndObject();
    }

    protected void write(JsonGenerator jsonGenerator, CoordinateSequence coordinateSequence) {
        jsonGenerator.writeStartArray();
        int dimension = coordinateSequence.getDimension();
        for (int i10 = 0; i10 < coordinateSequence.size(); i10++) {
            jsonGenerator.writeStartArray();
            jsonGenerator.writeNumber(coordinateSequence.getOrdinate(i10, 0));
            jsonGenerator.writeNumber(coordinateSequence.getOrdinate(i10, 1));
            if (dimension > 2) {
                double ordinate = coordinateSequence.getOrdinate(i10, 2);
                if (!Double.isNaN(ordinate)) {
                    jsonGenerator.writeNumber(ordinate);
                }
            }
            jsonGenerator.writeEndArray();
        }
        jsonGenerator.writeEndArray();
    }

    protected void write(JsonGenerator jsonGenerator, Polygon polygon) {
        jsonGenerator.writeStartArray();
        write(jsonGenerator, polygon.getExteriorRing().getCoordinateSequence());
        for (int i10 = 0; i10 < polygon.getNumInteriorRing(); i10++) {
            write(jsonGenerator, polygon.getInteriorRingN(i10).getCoordinateSequence());
        }
        jsonGenerator.writeEndArray();
    }

    protected void write(JsonGenerator jsonGenerator, Coordinate[] coordinateArr) {
        jsonGenerator.writeStartArray();
        for (Coordinate coordinate : coordinateArr) {
            write(jsonGenerator, coordinate);
        }
        jsonGenerator.writeEndArray();
    }
}
