package org.locationtech.spatial4j.io;

import java.io.Writer;
import java.text.NumberFormat;
import java.util.Locale;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;

@Deprecated
/* loaded from: classes3.dex */
public class LegacyShapeWriter implements ShapeWriter {
    final SpatialContext ctx;

    public LegacyShapeWriter(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
    }

    public static NumberFormat makeNumberFormat(int i10) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.ROOT);
        numberFormat.setGroupingUsed(false);
        numberFormat.setMaximumFractionDigits(i10);
        numberFormat.setMinimumFractionDigits(0);
        return numberFormat;
    }

    public static String writeShape(Shape shape) {
        return writeShape(shape, makeNumberFormat(6));
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.LEGACY;
    }

    @Override // org.locationtech.spatial4j.io.ShapeWriter
    public String toString(Shape shape) {
        return writeShape(shape);
    }

    @Override // org.locationtech.spatial4j.io.ShapeWriter
    public void write(Writer writer, Shape shape) {
        writer.append((CharSequence) writeShape(shape));
    }

    public static String writeShape(Shape shape, NumberFormat numberFormat) {
        StringBuilder sb2;
        String str;
        double maxY;
        if (shape instanceof Point) {
            Point point = (Point) shape;
            sb2 = new StringBuilder();
            sb2.append(numberFormat.format(point.getX()));
            sb2.append(" ");
            maxY = point.getY();
        } else {
            if (!(shape instanceof Rectangle)) {
                if (!(shape instanceof Circle)) {
                    return shape.toString();
                }
                Circle circle = (Circle) shape;
                sb2 = new StringBuilder();
                sb2.append("Circle(");
                sb2.append(numberFormat.format(circle.getCenter().getX()));
                sb2.append(" ");
                sb2.append(numberFormat.format(circle.getCenter().getY()));
                sb2.append(" d=");
                sb2.append(numberFormat.format(circle.getRadius()));
                str = ")";
                sb2.append(str);
                return sb2.toString();
            }
            Rectangle rectangle = (Rectangle) shape;
            sb2 = new StringBuilder();
            sb2.append(numberFormat.format(rectangle.getMinX()));
            sb2.append(" ");
            sb2.append(numberFormat.format(rectangle.getMinY()));
            sb2.append(" ");
            sb2.append(numberFormat.format(rectangle.getMaxX()));
            sb2.append(" ");
            maxY = rectangle.getMaxY();
        }
        str = numberFormat.format(maxY);
        sb2.append(str);
        return sb2.toString();
    }
}
