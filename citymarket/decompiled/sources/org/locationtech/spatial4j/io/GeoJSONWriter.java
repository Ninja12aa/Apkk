package org.locationtech.spatial4j.io;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.NumberFormat;
import java.util.Iterator;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;
import org.locationtech.spatial4j.shape.impl.BufferedLine;
import org.locationtech.spatial4j.shape.impl.BufferedLineString;
import org.locationtech.spatial4j.shape.impl.GeoCircle;

/* loaded from: classes3.dex */
public class GeoJSONWriter implements ShapeWriter {
    public GeoJSONWriter(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.GeoJSON;
    }

    @Override // org.locationtech.spatial4j.io.ShapeWriter
    public String toString(Shape shape) {
        try {
            StringWriter stringWriter = new StringWriter();
            write(stringWriter, shape);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    protected void write(Writer writer, NumberFormat numberFormat, double... dArr) {
        writer.write(91);
        for (int i10 = 0; i10 < dArr.length; i10++) {
            if (i10 > 0) {
                writer.append(',');
            }
            writer.append((CharSequence) numberFormat.format(dArr[i10]));
        }
        writer.write(93);
    }

    void writeDistance(Writer writer, NumberFormat numberFormat, double d10, boolean z10, String str, String str2) {
        String format;
        writer.append(",\"").append((CharSequence) str).append("\":");
        if (z10) {
            writer.append((CharSequence) numberFormat.format(DistanceUtils.degrees2Dist(d10, 6371.0087714d)));
            writer.append(",\"properties\":{");
            writer = writer.append("\"").append((CharSequence) str2);
            format = "\":\"km\"}";
        } else {
            format = numberFormat.format(d10);
        }
        writer.append((CharSequence) format);
    }

    @Override // org.locationtech.spatial4j.io.ShapeWriter
    public void write(Writer writer, Shape shape) {
        if (shape == null) {
            throw new NullPointerException("Shape can not be null");
        }
        NumberFormat makeNumberFormat = LegacyShapeWriter.makeNumberFormat(6);
        if (shape instanceof Point) {
            Point point = (Point) shape;
            writer.append("{\"type\":\"Point\",\"coordinates\":");
            write(writer, makeNumberFormat, point.getX(), point.getY());
            writer.append('}');
            return;
        }
        if (shape instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) shape;
            writer.append("{\"type\":\"Polygon\",\"coordinates\":[[");
            write(writer, makeNumberFormat, rectangle.getMinX(), rectangle.getMinY());
            writer.append(',');
            write(writer, makeNumberFormat, rectangle.getMinX(), rectangle.getMaxY());
            writer.append(',');
            write(writer, makeNumberFormat, rectangle.getMaxX(), rectangle.getMaxY());
            writer.append(',');
            write(writer, makeNumberFormat, rectangle.getMaxX(), rectangle.getMinY());
            writer.append(',');
            write(writer, makeNumberFormat, rectangle.getMinX(), rectangle.getMinY());
            writer.append("]]}");
            return;
        }
        if (shape instanceof BufferedLine) {
            BufferedLine bufferedLine = (BufferedLine) shape;
            writer.append("{\"type\":\"LineString\",\"coordinates\":[");
            write(writer, makeNumberFormat, bufferedLine.getA().getX(), bufferedLine.getA().getY());
            writer.append(',');
            write(writer, makeNumberFormat, bufferedLine.getB().getX(), bufferedLine.getB().getY());
            writer.append(',');
            writer.append("]");
            if (bufferedLine.getBuf() > 0.0d) {
                writer.append(',');
                writer.append("\"buffer\":");
                writer.append((CharSequence) makeNumberFormat.format(bufferedLine.getBuf()));
            }
            writer.append('}');
            return;
        }
        if (shape instanceof BufferedLineString) {
            BufferedLineString bufferedLineString = (BufferedLineString) shape;
            writer.append("{\"type\":\"LineString\",\"coordinates\":[");
            Iterator<S> it = bufferedLineString.getSegments().iterator();
            BufferedLine bufferedLine2 = null;
            while (it.hasNext()) {
                BufferedLine bufferedLine3 = (BufferedLine) it.next();
                if (bufferedLine2 != null) {
                    writer.append(',');
                }
                write(writer, makeNumberFormat, bufferedLine3.getA().getX(), bufferedLine3.getA().getY());
                bufferedLine2 = bufferedLine3;
            }
            if (bufferedLine2 != null) {
                writer.append(',');
                write(writer, makeNumberFormat, bufferedLine2.getB().getX(), bufferedLine2.getB().getY());
            }
            writer.append("]");
            if (bufferedLineString.getBuf() > 0.0d) {
                writeDistance(writer, makeNumberFormat, bufferedLineString.getBuf(), shape.getContext().isGeo(), "buffer", "buffer_units");
            }
            writer.append('}');
            return;
        }
        if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            Point center = circle.getCenter();
            writer.append("{\"type\":\"Circle\",\"coordinates\":");
            write(writer, makeNumberFormat, center.getX(), center.getY());
            writeDistance(writer, makeNumberFormat, circle.getRadius(), circle instanceof GeoCircle, "radius", "radius_units");
            writer.append("}");
            return;
        }
        if (!(shape instanceof ShapeCollection)) {
            writer.append("{\"type\":\"Unknown\",\"wkt\":\"");
            writer.append((CharSequence) LegacyShapeWriter.writeShape(shape));
            writer.append("\"}");
            return;
        }
        ShapeCollection shapeCollection = (ShapeCollection) shape;
        writer.append("{\"type\":\"GeometryCollection\",\"geometries\":[");
        for (int i10 = 0; i10 < shapeCollection.size(); i10++) {
            if (i10 > 0) {
                writer.append(',');
            }
            write(writer, shapeCollection.get(i10));
        }
        writer.append("]}");
    }
}
