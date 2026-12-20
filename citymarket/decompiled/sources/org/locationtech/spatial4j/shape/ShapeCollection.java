package org.locationtech.spatial4j.shape;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.impl.BBoxCalculator;

/* loaded from: classes3.dex */
public class ShapeCollection<S extends Shape> extends AbstractList<S> implements Shape {
    protected final Rectangle bbox;
    protected final SpatialContext ctx;
    protected final List<S> shapes;

    public ShapeCollection(List<S> list, SpatialContext spatialContext) {
        if (list instanceof RandomAccess) {
            this.shapes = list;
            this.ctx = spatialContext;
            this.bbox = computeBoundingBox(list, spatialContext);
        } else {
            throw new IllegalArgumentException("Shapes arg must implement RandomAccess: " + list.getClass());
        }
    }

    protected static boolean computeMutualDisjoint(List<? extends Shape> list) {
        for (int i10 = 1; i10 < list.size(); i10++) {
            Shape shape = list.get(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                if (list.get(i11).relate(shape).intersects()) {
                    return false;
                }
            }
        }
        return true;
    }

    protected Rectangle computeBoundingBox(Collection<? extends Shape> collection, SpatialContext spatialContext) {
        if (collection.isEmpty()) {
            return spatialContext.makeRectangle(Double.NaN, Double.NaN, Double.NaN, Double.NaN);
        }
        BBoxCalculator bBoxCalculator = new BBoxCalculator(spatialContext);
        Iterator<? extends Shape> it = collection.iterator();
        while (it.hasNext()) {
            bBoxCalculator.expandRange(it.next().getBoundingBox());
        }
        return bBoxCalculator.getBoundary();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List, org.locationtech.spatial4j.shape.Shape
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.shapes.equals(((ShapeCollection) obj).shapes);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        double area = this.bbox.getArea(spatialContext);
        Iterator<S> it = this.shapes.iterator();
        double d10 = 0.0d;
        while (it.hasNext()) {
            d10 += it.next().getArea(spatialContext);
            if (d10 >= area) {
                return area;
            }
        }
        return d10;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.bbox;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Point getCenter() {
        return this.bbox.getCenter();
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialContext getContext() {
        return this.ctx;
    }

    public List<S> getShapes() {
        return this.shapes;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        Iterator<S> it = this.shapes.iterator();
        while (it.hasNext()) {
            if (it.next().hasArea()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return this.shapes.hashCode();
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        SpatialRelation relate = this.bbox.relate(shape);
        if (relate == SpatialRelation.DISJOINT || relate == SpatialRelation.WITHIN) {
            return relate;
        }
        boolean z10 = (shape instanceof Point) || relateContainsShortCircuits();
        Iterator<S> it = this.shapes.iterator();
        SpatialRelation spatialRelation = null;
        while (it.hasNext()) {
            SpatialRelation relate2 = it.next().relate(shape);
            spatialRelation = spatialRelation == null ? relate2 : spatialRelation.combine(relate2);
            SpatialRelation spatialRelation2 = SpatialRelation.INTERSECTS;
            if (spatialRelation == spatialRelation2) {
                return spatialRelation2;
            }
            SpatialRelation spatialRelation3 = SpatialRelation.CONTAINS;
            if (spatialRelation == spatialRelation3 && z10) {
                return spatialRelation3;
            }
        }
        return spatialRelation;
    }

    protected boolean relateContainsShortCircuits() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.shapes.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("ShapeCollection(");
        Iterator<S> it = this.shapes.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            S next = it.next();
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(next);
            if (sb2.length() > 150) {
                sb2.append(" ...");
                sb2.append(this.shapes.size());
                break;
            }
            i10 = i11;
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public S get(int i10) {
        return this.shapes.get(i10);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public ShapeCollection getBuffered(double d10, SpatialContext spatialContext) {
        ArrayList arrayList = new ArrayList(size());
        Iterator<S> it = this.shapes.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getBuffered(d10, spatialContext));
        }
        return spatialContext.makeCollection(arrayList);
    }
}
