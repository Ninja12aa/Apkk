package org.locationtech.spatial4j.shape.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public class BufferedLineString extends BaseShape<SpatialContext> {
    private final double buf;
    private final ShapeCollection<BufferedLine> segments;

    public BufferedLineString(List<Point> list, double d10, SpatialContext spatialContext) {
        this(list, d10, false, spatialContext);
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BufferedLineString bufferedLineString = (BufferedLineString) obj;
        return Double.compare(bufferedLineString.buf, this.buf) == 0 && this.segments.equals(bufferedLineString.segments);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        return this.segments.getArea(spatialContext);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.segments.getBoundingBox();
    }

    public double getBuf() {
        return this.buf;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Shape getBuffered(double d10, SpatialContext spatialContext) {
        return spatialContext.makeBufferedLineString(getPoints(), this.buf + d10);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        return this.segments.getCenter();
    }

    public List<Point> getPoints() {
        if (this.segments.isEmpty()) {
            return Collections.emptyList();
        }
        final List<BufferedLine> shapes = this.segments.getShapes();
        return new AbstractList<Point>() { // from class: org.locationtech.spatial4j.shape.impl.BufferedLineString.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return shapes.size() + 1;
            }

            @Override // java.util.AbstractList, java.util.List
            public Point get(int i10) {
                return i10 == 0 ? ((BufferedLine) shapes.get(0)).getA() : ((BufferedLine) shapes.get(i10 - 1)).getB();
            }
        };
    }

    public ShapeCollection<BufferedLine> getSegments() {
        return this.segments;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return this.segments.hasArea();
    }

    public int hashCode() {
        int hashCode = this.segments.hashCode();
        double d10 = this.buf;
        long doubleToLongBits = d10 != 0.0d ? Double.doubleToLongBits(d10) : 0L;
        return (hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return this.segments.isEmpty();
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        return this.segments.relate(shape);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("BufferedLineString(buf=");
        sb2.append(this.buf);
        sb2.append(" pts=");
        boolean z10 = true;
        for (Point point : getPoints()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(point.getX());
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            sb2.append(point.getY());
        }
        sb2.append(PolyshapeWriter.KEY_ARG_END);
        return sb2.toString();
    }

    public BufferedLineString(List<Point> list, double d10, boolean z10, SpatialContext spatialContext) {
        super(spatialContext);
        Point point;
        ShapeCollection<BufferedLine> makeCollection;
        this.buf = d10;
        if (list.isEmpty()) {
            makeCollection = spatialContext.makeCollection(Collections.emptyList());
        } else {
            ArrayList arrayList = new ArrayList(list.size() - 1);
            Iterator<Point> it = list.iterator();
            Point point2 = null;
            while (true) {
                point = point2;
                if (!it.hasNext()) {
                    break;
                }
                point2 = it.next();
                if (point != null) {
                    arrayList.add(new BufferedLine(point, point2, z10 ? BufferedLine.expandBufForLongitudeSkew(point, point2, d10) : d10, spatialContext));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(new BufferedLine(point, point, d10, spatialContext));
            }
            makeCollection = spatialContext.makeCollection(arrayList);
        }
        this.segments = makeCollection;
    }
}
