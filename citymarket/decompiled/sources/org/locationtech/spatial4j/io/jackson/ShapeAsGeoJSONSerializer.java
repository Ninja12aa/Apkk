package org.locationtech.spatial4j.io.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.google.maps.android.data.kml.KmlPolygon;
import java.util.Iterator;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;
import org.locationtech.spatial4j.shape.impl.BufferedLine;
import org.locationtech.spatial4j.shape.impl.BufferedLineString;
import org.locationtech.spatial4j.shape.impl.GeoCircle;
import org.locationtech.spatial4j.shape.jts.JtsGeometry;

/* loaded from: classes3.dex */
public class ShapeAsGeoJSONSerializer extends JsonSerializer<Shape> {
    static final String BUFFER = "buffer";
    static final String BUFFER_UNITS = "buffer_units";
    final GeometryAsGeoJSONSerializer forJTS = new GeometryAsGeoJSONSerializer();

    public static double round(double d10) {
        return Math.round(d10 * 1000000.0d) / 1000000.0d;
    }

    public void write(JsonGenerator jsonGenerator, Shape shape) {
        if (shape == null) {
            throw new NullPointerException("Shape can not be null");
        }
        if (shape instanceof Point) {
            Point point = (Point) shape;
            jsonGenerator.writeStartObject();
            jsonGenerator.writeFieldName("type");
            jsonGenerator.writeString("Point");
            jsonGenerator.writeFieldName("coordinates");
            write(jsonGenerator, point.getX(), point.getY());
        } else {
            if (shape instanceof Rectangle) {
                Rectangle rectangle = (Rectangle) shape;
                jsonGenerator.writeStartObject();
                jsonGenerator.writeFieldName("type");
                jsonGenerator.writeString(KmlPolygon.GEOMETRY_TYPE);
                jsonGenerator.writeFieldName("coordinates");
                jsonGenerator.writeStartArray();
                jsonGenerator.writeStartArray();
                write(jsonGenerator, rectangle.getMinX(), rectangle.getMinY());
                write(jsonGenerator, rectangle.getMinX(), rectangle.getMaxY());
                write(jsonGenerator, rectangle.getMaxX(), rectangle.getMaxY());
                write(jsonGenerator, rectangle.getMaxX(), rectangle.getMinY());
                write(jsonGenerator, rectangle.getMinX(), rectangle.getMinY());
                jsonGenerator.writeEndArray();
            } else {
                if (shape instanceof BufferedLine) {
                    BufferedLine bufferedLine = (BufferedLine) shape;
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName("type");
                    jsonGenerator.writeString("LineString");
                    jsonGenerator.writeFieldName("coordinates");
                    jsonGenerator.writeStartArray();
                    write(jsonGenerator, bufferedLine.getA().getX(), bufferedLine.getA().getY());
                    write(jsonGenerator, bufferedLine.getB().getX(), bufferedLine.getB().getY());
                    jsonGenerator.writeEndArray();
                    if (bufferedLine.getBuf() > 0.0d) {
                        writeDistance(jsonGenerator, bufferedLine.getBuf(), shape.getContext().isGeo(), BUFFER, BUFFER_UNITS);
                    }
                    jsonGenerator.writeEndObject();
                    return;
                }
                if (shape instanceof BufferedLineString) {
                    BufferedLineString bufferedLineString = (BufferedLineString) shape;
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName("type");
                    jsonGenerator.writeString("LineString");
                    jsonGenerator.writeFieldName("coordinates");
                    jsonGenerator.writeStartArray();
                    Iterator<S> it = bufferedLineString.getSegments().iterator();
                    BufferedLine bufferedLine2 = null;
                    while (it.hasNext()) {
                        bufferedLine2 = (BufferedLine) it.next();
                        write(jsonGenerator, bufferedLine2.getA().getX(), bufferedLine2.getA().getY());
                    }
                    if (bufferedLine2 != null) {
                        write(jsonGenerator, bufferedLine2.getB().getX(), bufferedLine2.getB().getY());
                    }
                    jsonGenerator.writeEndArray();
                    if (bufferedLineString.getBuf() > 0.0d) {
                        writeDistance(jsonGenerator, bufferedLineString.getBuf(), shape.getContext().isGeo(), BUFFER, BUFFER_UNITS);
                    }
                    jsonGenerator.writeEndObject();
                    return;
                }
                if (shape instanceof Circle) {
                    Circle circle = (Circle) shape;
                    Point center = circle.getCenter();
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName("type");
                    jsonGenerator.writeString("Circle");
                    jsonGenerator.writeFieldName("coordinates");
                    write(jsonGenerator, center.getX(), center.getY());
                    writeDistance(jsonGenerator, circle.getRadius(), circle instanceof GeoCircle, "radius", "radius_units");
                } else if (shape instanceof ShapeCollection) {
                    ShapeCollection shapeCollection = (ShapeCollection) shape;
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName("type");
                    jsonGenerator.writeString("GeometryCollection");
                    jsonGenerator.writeFieldName("geometries");
                    jsonGenerator.writeStartArray();
                    for (int i10 = 0; i10 < shapeCollection.size(); i10++) {
                        write(jsonGenerator, shapeCollection.get(i10));
                    }
                } else {
                    jsonGenerator.writeStartObject();
                    jsonGenerator.writeFieldName("type");
                    jsonGenerator.writeString("Unknown");
                    jsonGenerator.writeFieldName("wkt");
                    jsonGenerator.writeString(shape.getContext().getFormats().getWktWriter().toString(shape));
                }
            }
            jsonGenerator.writeEndArray();
        }
        jsonGenerator.writeEndObject();
    }

    void writeDistance(JsonGenerator jsonGenerator, double d10, boolean z10, String str, String str2) {
        jsonGenerator.writeFieldName(str);
        if (!z10) {
            jsonGenerator.writeNumber(d10);
            return;
        }
        jsonGenerator.writeNumber(round(DistanceUtils.degrees2Dist(d10, 6371.0087714d)));
        jsonGenerator.writeFieldName("properties");
        jsonGenerator.writeStartObject();
        jsonGenerator.writeFieldName(str2);
        jsonGenerator.writeString("km");
        jsonGenerator.writeEndObject();
    }

    public void serialize(Shape shape, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (shape instanceof JtsGeometry) {
            this.forJTS.serialize(((JtsGeometry) shape).getGeom(), jsonGenerator, serializerProvider);
        } else {
            write(jsonGenerator, shape);
        }
    }

    protected void write(JsonGenerator jsonGenerator, double... dArr) {
        jsonGenerator.writeStartArray();
        for (double d10 : dArr) {
            jsonGenerator.writeNumber(d10);
        }
        jsonGenerator.writeEndArray();
    }
}
