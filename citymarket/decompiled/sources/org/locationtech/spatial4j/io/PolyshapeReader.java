package org.locationtech.spatial4j.io;

import com.google.android.gms.location.places.Place;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeFactory;

/* loaded from: classes3.dex */
public class PolyshapeReader implements ShapeReader {
    final SpatialContext ctx;
    final ShapeFactory shpFactory;

    public static class XReader {
        int head;
        final Reader input;
        int lat = 0;
        int lng = 0;
        final ShapeFactory shpFactory;

        public XReader(Reader reader, ShapeFactory shapeFactory) {
            this.head = -1;
            this.input = reader;
            this.shpFactory = shapeFactory;
            this.head = reader.read();
        }

        public boolean isData() {
            return this.head >= 63;
        }

        public boolean isDone() {
            return this.head < 0;
        }

        public boolean isEvent() {
            int i10 = this.head;
            return i10 > 0 && i10 < 63;
        }

        public int peek() {
            return this.head;
        }

        public double readDouble() {
            return readInt() * 1.0E-5d;
        }

        int readInt() {
            int i10;
            int i11 = 0;
            int i12 = 1;
            do {
                i10 = this.head - 64;
                i12 += i10 << i11;
                i11 += 5;
                this.head = this.input.read();
            } while (i10 >= 31);
            int i13 = i12 >> 1;
            return (i12 & 1) != 0 ? ~i13 : i13;
        }

        public char readKey() {
            this.lng = 0;
            this.lat = 0;
            char c10 = (char) this.head;
            this.head = this.input.read();
            return c10;
        }

        public double readLat() {
            int readInt = this.lat + readInt();
            this.lat = readInt;
            return readInt * 1.0E-5d;
        }

        public double readLng() {
            int readInt = this.lng + readInt();
            this.lng = readInt;
            return readInt * 1.0E-5d;
        }

        public <T extends ShapeFactory.PointsBuilder> T readPoints(T t10) {
            while (isData()) {
                t10.pointXY(this.shpFactory.normX(readLat()), this.shpFactory.normY(readLng()));
            }
            return t10;
        }
    }

    public PolyshapeReader(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
        this.shpFactory = spatialContext.getShapeFactory();
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.POLY;
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public final Shape read(Reader reader) {
        Double d10;
        XReader xReader = new XReader(reader, this.shpFactory);
        ArrayList arrayList = null;
        Shape shape = null;
        while (!xReader.isDone()) {
            char readKey = xReader.readKey();
            if (readKey >= '0' && readKey <= '9') {
                if (shape != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(shape);
                }
                if (xReader.peek() == 40) {
                    xReader.readKey();
                    d10 = Double.valueOf(xReader.readDouble());
                    if (xReader.readKey() != ')') {
                        throw new ParseException("expecting an argument end", -1);
                    }
                } else {
                    d10 = null;
                }
                if (xReader.isEvent()) {
                    throw new ParseException("Invalid input. Event should be followed by data", -1);
                }
                switch (readKey) {
                    case '0':
                        ShapeFactory shapeFactory = this.shpFactory;
                        shape = shapeFactory.pointXY(shapeFactory.normX(xReader.readLat()), this.shpFactory.normY(xReader.readLng()));
                        break;
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                        ShapeFactory.LineStringBuilder lineString = this.shpFactory.lineString();
                        xReader.readPoints(lineString);
                        if (d10 != null) {
                            lineString.buffer(this.shpFactory.normDist(d10.doubleValue()));
                        }
                        shape = lineString.build();
                        break;
                    case Place.TYPE_HOSPITAL /* 50 */:
                        shape = readPolygon(xReader);
                        break;
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                        shape = ((ShapeFactory.MultiPointBuilder) xReader.readPoints(this.shpFactory.multiPoint())).build();
                        break;
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                        if (d10 == null) {
                            throw new IllegalArgumentException("the input should have a radius argument");
                        }
                        ShapeFactory shapeFactory2 = this.shpFactory;
                        shape = shapeFactory2.circle(shapeFactory2.normX(xReader.readLat()), this.shpFactory.normY(xReader.readLng()), this.shpFactory.normDist(d10.doubleValue()));
                        break;
                    case Place.TYPE_LAUNDRY /* 53 */:
                        double normX = this.shpFactory.normX(xReader.readLat());
                        double normY = this.shpFactory.normY(xReader.readLng());
                        ShapeFactory shapeFactory3 = this.shpFactory;
                        shape = shapeFactory3.rect(normX, shapeFactory3.normX(xReader.readLat()), normY, this.shpFactory.normY(xReader.readLng()));
                        break;
                    default:
                        throw new ParseException("unhandled key: " + readKey, -1);
                }
            } else if (readKey != ' ') {
                throw new ParseException("expecting a shape key.  not '" + readKey + "'", -1);
            }
        }
        if (arrayList == null) {
            return shape;
        }
        if (shape != null) {
            arrayList.add(shape);
        }
        ShapeFactory.MultiShapeBuilder multiShape = this.shpFactory.multiShape(Shape.class);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            multiShape.add((Shape) it.next());
        }
        return multiShape.build();
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape readIfSupported(Object obj) {
        String trim = obj.toString().trim();
        char charAt = trim.charAt(0);
        if (charAt < '0' || charAt > '9') {
            return null;
        }
        try {
            return read((Reader) new StringReader(trim));
        } catch (IOException | ParseException unused) {
            return null;
        }
    }

    protected Shape readPolygon(XReader xReader) {
        ShapeFactory.PolygonBuilder polygon = this.shpFactory.polygon();
        xReader.readPoints(polygon);
        if (!xReader.isDone() && xReader.peek() == 40) {
            new ArrayList();
            while (xReader.isEvent() && xReader.peek() == 40) {
                xReader.readKey();
                ((ShapeFactory.PolygonBuilder.HoleBuilder) xReader.readPoints(polygon.hole())).endHole();
            }
        }
        return polygon.build();
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Object obj) {
        return read((Reader) new StringReader(obj.toString().trim()));
    }
}
