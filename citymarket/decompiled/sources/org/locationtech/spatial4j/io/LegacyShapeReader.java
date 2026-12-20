package org.locationtech.spatial4j.io;

import java.io.Reader;
import java.text.ParseException;
import java.util.StringTokenizer;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Shape;

@Deprecated
/* loaded from: classes3.dex */
public class LegacyShapeReader implements ShapeReader {
    final SpatialContext ctx;

    public LegacyShapeReader(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
    }

    private static Point readLatCommaLonPoint(String str, SpatialContext spatialContext) {
        double[] parseLatitudeLongitude = ParseUtils.parseLatitudeLongitude(str);
        return spatialContext.makePoint(parseLatitudeLongitude[1], parseLatitudeLongitude[0]);
    }

    public static Shape readShapeOrNull(String str, SpatialContext spatialContext) {
        int lastIndexOf;
        double parseDouble;
        if (str == null || str.length() == 0) {
            throw new InvalidShapeException(str);
        }
        if (!Character.isLetter(str.charAt(0))) {
            if (str.indexOf(44) != -1) {
                return readLatCommaLonPoint(str, spatialContext);
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
            double parseDouble2 = Double.parseDouble(stringTokenizer.nextToken());
            double parseDouble3 = Double.parseDouble(stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                return spatialContext.makePoint(parseDouble2, parseDouble3);
            }
            double parseDouble4 = Double.parseDouble(stringTokenizer.nextToken());
            double parseDouble5 = Double.parseDouble(stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                return spatialContext.makeRectangle(parseDouble2, parseDouble4, parseDouble3, parseDouble5);
            }
            throw new InvalidShapeException("Only 4 numbers supported (rect) but found more: " + str);
        }
        if ((!str.startsWith("Circle(") && !str.startsWith("CIRCLE(")) || (lastIndexOf = str.lastIndexOf(41)) <= 0) {
            return null;
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str.substring(7, lastIndexOf), " ");
        String nextToken = stringTokenizer2.nextToken();
        Point readLatCommaLonPoint = nextToken.indexOf(44) != -1 ? readLatCommaLonPoint(nextToken, spatialContext) : spatialContext.makePoint(Double.parseDouble(nextToken), Double.parseDouble(stringTokenizer2.nextToken()));
        String nextToken2 = stringTokenizer2.nextToken();
        int indexOf = nextToken2.indexOf(61);
        if (indexOf > 0) {
            String substring = nextToken2.substring(0, indexOf);
            if (!substring.equals("d") && !substring.equals("distance")) {
                throw new InvalidShapeException("unknown arg: " + substring + " :: " + str);
            }
            parseDouble = Double.parseDouble(nextToken2.substring(indexOf + 1));
        } else {
            parseDouble = Double.parseDouble(nextToken2);
        }
        Double valueOf = Double.valueOf(parseDouble);
        if (stringTokenizer2.hasMoreTokens()) {
            throw new InvalidShapeException("Extra arguments: " + stringTokenizer2.nextToken() + " :: " + str);
        }
        if (valueOf != null) {
            return spatialContext.makeCircle(readLatCommaLonPoint, valueOf.doubleValue());
        }
        throw new InvalidShapeException("Missing Distance: " + str);
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.LEGACY;
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Reader reader) {
        return read(WKTReader.readString(reader));
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape readIfSupported(Object obj) {
        return readShapeOrNull(obj.toString(), this.ctx);
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Object obj) {
        if (readShapeOrNull(obj.toString(), this.ctx) != null) {
            return readShapeOrNull(obj.toString(), this.ctx);
        }
        throw new ParseException("unable to read shape: " + obj, 0);
    }
}
