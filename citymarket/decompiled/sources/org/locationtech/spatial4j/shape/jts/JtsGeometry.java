package org.locationtech.spatial4j.shape.jts;

import java.util.ArrayList;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryCollection;
import org.locationtech.jts.geom.GeometryFilter;
import org.locationtech.jts.geom.IntersectionMatrix;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Lineal;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.MultiPoint;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.Puntal;
import org.locationtech.jts.geom.prep.PreparedGeometry;
import org.locationtech.jts.geom.prep.PreparedGeometryFactory;
import org.locationtech.jts.operation.union.UnaryUnionOp;
import org.locationtech.jts.operation.valid.IsValidOp;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.distance.CartesianDistCalc;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.BaseShape;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;
import org.locationtech.spatial4j.shape.impl.BBoxCalculator;
import org.locationtech.spatial4j.shape.impl.BufferedLineString;
import org.locationtech.spatial4j.shape.impl.RectangleImpl;

/* loaded from: classes3.dex */
public class JtsGeometry extends BaseShape<JtsSpatialContext> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String SYSPROP_ASSERT_VALIDATE = "spatial4j.JtsGeometry.assertValidate";
    private final Rectangle bbox;
    private final Geometry geom;
    private final boolean hasArea;
    protected PreparedGeometry preparedGeometry;
    protected boolean validated;

    /* renamed from: org.locationtech.spatial4j.shape.jts.JtsGeometry$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation;

        static {
            int[] iArr = new int[SpatialRelation.values().length];
            $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation = iArr;
            try {
                iArr[SpatialRelation.WITHIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[SpatialRelation.INTERSECTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[SpatialRelation.CONTAINS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public JtsGeometry(Geometry geometry, JtsSpatialContext jtsSpatialContext, boolean z10, boolean z11) {
        super(jtsSpatialContext);
        Geometry geometry2;
        Rectangle computeGeoBBox;
        boolean z12 = false;
        this.validated = false;
        if (geometry.getClass().equals(GeometryCollection.class)) {
            geometry2 = narrowCollectionIfPossible((GeometryCollection) geometry);
            if (geometry2 == null) {
                throw new IllegalArgumentException("JtsGeometry does not support GeometryCollection but does support its subclasses.");
            }
        } else {
            geometry2 = geometry;
        }
        if (geometry2.isEmpty()) {
            computeGeoBBox = new RectangleImpl(Double.NaN, Double.NaN, Double.NaN, Double.NaN, this.ctx);
        } else {
            if (!jtsSpatialContext.isGeo()) {
                Geometry unionGeometryCollection = z11 ? unionGeometryCollection(geometry2) : geometry2;
                Envelope envelopeInternal = unionGeometryCollection.getEnvelopeInternal();
                this.bbox = new RectangleImpl(envelopeInternal.getMinX(), envelopeInternal.getMaxX(), envelopeInternal.getMinY(), envelopeInternal.getMaxY(), jtsSpatialContext);
                geometry2 = unionGeometryCollection;
                geometry2.getEnvelopeInternal();
                this.geom = geometry2;
                if (!(geometry2 instanceof Lineal) && !(geometry2 instanceof Puntal)) {
                    z12 = true;
                }
                this.hasArea = z12;
            }
            geometry2 = z10 ? unwrapDateline(geometry2) : geometry2;
            geometry2 = cutUnwrappedGeomInto360(z11 ? unionGeometryCollection(geometry2) : geometry2);
            computeGeoBBox = computeGeoBBox(geometry2);
        }
        this.bbox = computeGeoBBox;
        geometry2.getEnvelopeInternal();
        this.geom = geometry2;
        if (!(geometry2 instanceof Lineal)) {
            z12 = true;
        }
        this.hasArea = z12;
    }

    private boolean assertValidate() {
        String property = System.getProperty(SYSPROP_ASSERT_VALIDATE);
        if (property != null && !Boolean.parseBoolean(property)) {
            return true;
        }
        validate();
        return true;
    }

    private static Geometry cutUnwrappedGeomInto360(Geometry geometry) {
        Envelope envelopeInternal = geometry.getEnvelopeInternal();
        if (envelopeInternal.getMinX() >= -180.0d && envelopeInternal.getMaxX() <= 180.0d) {
            return geometry;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            double d10 = (i10 * 360) - 180;
            if (envelopeInternal.getMaxX() <= d10) {
                return UnaryUnionOp.union(arrayList);
            }
            Geometry intersection = geometry.getFactory().toGeometry(new Envelope(d10, 360.0d + d10, -90.0d, 90.0d)).intersection(geometry);
            shiftGeomByX(intersection, i10 * (-360));
            arrayList.add(intersection);
            i10++;
        }
    }

    public static SpatialRelation intersectionMatrixToSpatialRelation(IntersectionMatrix intersectionMatrix) {
        return intersectionMatrix.isCovers() ? SpatialRelation.CONTAINS : intersectionMatrix.isCoveredBy() ? SpatialRelation.WITHIN : intersectionMatrix.isDisjoint() ? SpatialRelation.DISJOINT : SpatialRelation.INTERSECTS;
    }

    private Geometry narrowCollectionIfPossible(GeometryCollection geometryCollection) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < geometryCollection.getNumGeometries(); i10++) {
            arrayList.add(geometryCollection.getGeometryN(i10));
        }
        Geometry buildGeometry = geometryCollection.getFactory().buildGeometry(arrayList);
        if (buildGeometry.getClass().equals(GeometryCollection.class)) {
            return null;
        }
        return buildGeometry;
    }

    private static void shiftGeomByX(Geometry geometry, final int i10) {
        if (i10 == 0) {
            return;
        }
        geometry.apply(new CoordinateSequenceFilter() { // from class: org.locationtech.spatial4j.shape.jts.JtsGeometry.3
            public void filter(CoordinateSequence coordinateSequence, int i11) {
                coordinateSequence.setOrdinate(i11, 0, coordinateSequence.getX(i11) + i10);
            }

            public boolean isDone() {
                return false;
            }

            public boolean isGeometryChanged() {
                return true;
            }
        });
    }

    private static Geometry unionGeometryCollection(Geometry geometry) {
        return geometry instanceof GeometryCollection ? geometry.union() : geometry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int unwrapDateline(LineString lineString) {
        CoordinateSequence coordinateSequence = lineString.getCoordinateSequence();
        int size = coordinateSequence.size();
        if (size <= 1) {
            return 0;
        }
        double x10 = coordinateSequence.getX(0);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < size; i14++) {
            double x11 = coordinateSequence.getX(i14) + i11;
            if (x10 - x11 > 180.0d) {
                x11 += 360.0d;
                i11 += 360;
                i10++;
                i13 = Math.max(i13, i10);
            } else if (x11 - x10 > 180.0d) {
                x11 -= 360.0d;
                i11 -= 360;
                i10--;
                i12 = Math.min(i12, i10);
            }
            x10 = x11;
            if (i10 != 0) {
                coordinateSequence.setOrdinate(i14, 0, x10);
            }
        }
        boolean z10 = lineString instanceof LinearRing;
        shiftGeomByX(lineString, i12 * (-360));
        return i13 - i12;
    }

    protected Rectangle computeGeoBBox(Geometry geometry) {
        Envelope envelopeInternal = geometry.getEnvelopeInternal();
        if (!((JtsSpatialContext) this.ctx).isGeo() || envelopeInternal.getWidth() <= 180.0d || geometry.getNumGeometries() <= 1) {
            return new RectangleImpl(envelopeInternal.getMinX(), envelopeInternal.getMaxX(), envelopeInternal.getMinY(), envelopeInternal.getMaxY(), this.ctx);
        }
        BBoxCalculator bBoxCalculator = new BBoxCalculator(this.ctx);
        for (int i10 = 0; i10 < geometry.getNumGeometries(); i10++) {
            Envelope envelopeInternal2 = geometry.getGeometryN(i10).getEnvelopeInternal();
            bBoxCalculator.expandXRange(envelopeInternal2.getMinX(), envelopeInternal2.getMaxX());
            if (bBoxCalculator.doesXWorldWrap()) {
                break;
            }
        }
        return new RectangleImpl(bBoxCalculator.getMinX(), bBoxCalculator.getMaxX(), envelopeInternal.getMinY(), envelopeInternal.getMaxY(), this.ctx);
    }

    @Override // org.locationtech.spatial4j.shape.Shape, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.geom.equalsExact(((JtsGeometry) obj).geom);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public double getArea(SpatialContext spatialContext) {
        double area = this.geom.getArea();
        if (spatialContext == null || area == 0.0d) {
            return area;
        }
        return getBoundingBox().getArea(spatialContext) * (area / getBoundingBox().getArea(null));
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public Rectangle getBoundingBox() {
        return this.bbox;
    }

    public Geometry getGeom() {
        return this.geom;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean hasArea() {
        return this.hasArea;
    }

    public int hashCode() {
        return this.geom.getEnvelopeInternal().hashCode();
    }

    public void index() {
        if (this.preparedGeometry == null) {
            this.preparedGeometry = PreparedGeometryFactory.prepare(this.geom);
        }
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public boolean isEmpty() {
        return this.bbox.isEmpty();
    }

    boolean isIndexed() {
        return this.preparedGeometry != null;
    }

    protected SpatialRelation relate(Geometry geometry) {
        if (geometry instanceof Point) {
            PreparedGeometry preparedGeometry = this.preparedGeometry;
            return preparedGeometry != null ? preparedGeometry.disjoint(geometry) ? SpatialRelation.DISJOINT : SpatialRelation.CONTAINS : this.geom.disjoint(geometry) ? SpatialRelation.DISJOINT : SpatialRelation.CONTAINS;
        }
        PreparedGeometry preparedGeometry2 = this.preparedGeometry;
        return preparedGeometry2 == null ? intersectionMatrixToSpatialRelation(this.geom.relate(geometry)) : preparedGeometry2.covers(geometry) ? SpatialRelation.CONTAINS : this.preparedGeometry.coveredBy(geometry) ? SpatialRelation.WITHIN : this.preparedGeometry.intersects(geometry) ? SpatialRelation.INTERSECTS : SpatialRelation.DISJOINT;
    }

    public String toString() {
        return this.geom.toString();
    }

    public void validate() {
        if (this.validated) {
            return;
        }
        IsValidOp isValidOp = new IsValidOp(this.geom);
        if (!isValidOp.isValid()) {
            throw new InvalidShapeException(isValidOp.getValidationError().toString());
        }
        this.validated = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int unwrapDateline(Polygon polygon) {
        LineString exteriorRing = polygon.getExteriorRing();
        int unwrapDateline = unwrapDateline(exteriorRing);
        if (unwrapDateline > 0) {
            for (int i10 = 0; i10 < polygon.getNumInteriorRing(); i10++) {
                LineString interiorRingN = polygon.getInteriorRingN(i10);
                unwrapDateline(interiorRingN);
                int i11 = 0;
                while (!exteriorRing.contains(interiorRingN)) {
                    if (i11 > unwrapDateline) {
                        throw new IllegalArgumentException("The inner ring doesn't appear to be within the exterior: " + exteriorRing + " inner: " + interiorRingN);
                    }
                    shiftGeomByX(interiorRingN, 360);
                    i11++;
                }
            }
        }
        return unwrapDateline;
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public JtsGeometry getBuffered(double d10, SpatialContext spatialContext) {
        return ((JtsSpatialContext) this.ctx).makeShape(this.geom.buffer(d10), true, true);
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public JtsPoint getCenter() {
        if (!isEmpty()) {
            return new JtsPoint(this.geom.getCentroid(), (JtsSpatialContext) this.ctx);
        }
        return new JtsPoint(((JtsSpatialContext) this.ctx).getGeometryFactory().createPoint((Coordinate) null), (JtsSpatialContext) this.ctx);
    }

    public SpatialRelation relate(Circle circle) {
        SpatialRelation spatialRelation;
        SpatialRelation relate = this.bbox.relate(circle);
        if (relate == SpatialRelation.WITHIN || relate == (spatialRelation = SpatialRelation.DISJOINT)) {
            return relate;
        }
        SpatialRelation[] spatialRelationArr = {null};
        this.geom.apply(new GeometryFilter(circle, spatialRelationArr) { // from class: org.locationtech.spatial4j.shape.jts.JtsGeometry.1
            static final /* synthetic */ boolean $assertionsDisabled = false;
            final CartesianDistCalc calcSqd = CartesianDistCalc.INSTANCE_SQUARED;
            final Geometry ctrGeom;
            final double radiusSquared;
            final /* synthetic */ Circle val$circle;
            final /* synthetic */ SpatialRelation[] val$result;

            {
                this.val$circle = circle;
                this.val$result = spatialRelationArr;
                this.radiusSquared = circle.getRadius() * circle.getRadius();
                this.ctrGeom = ((JtsSpatialContext) ((BaseShape) JtsGeometry.this).ctx).getGeometryFrom(circle.getCenter());
            }

            public void filter(Geometry geometry) {
                SpatialRelation spatialRelation2;
                SpatialRelation spatialRelation3 = this.val$result[0];
                if (spatialRelation3 == SpatialRelation.INTERSECTS || spatialRelation3 == (spatialRelation2 = SpatialRelation.CONTAINS)) {
                    return;
                }
                if (!(geometry instanceof Polygon)) {
                    if (geometry instanceof LineString) {
                        SpatialRelation relateLineString = relateLineString((LineString) geometry);
                        SpatialRelation[] spatialRelationArr2 = this.val$result;
                        spatialRelationArr2[0] = relateLineString.combine(spatialRelationArr2[0]);
                        return;
                    } else {
                        if (geometry instanceof Point) {
                            Point point = (Point) geometry;
                            SpatialRelation spatialRelation4 = this.calcSqd.distance(this.val$circle.getCenter(), point.getX(), point.getY()) > this.radiusSquared ? SpatialRelation.DISJOINT : SpatialRelation.WITHIN;
                            SpatialRelation[] spatialRelationArr3 = this.val$result;
                            spatialRelationArr3[0] = spatialRelation4.combine(spatialRelationArr3[0]);
                            return;
                        }
                        return;
                    }
                }
                Polygon polygon = (Polygon) geometry;
                SpatialRelation relateEnclosedRing = relateEnclosedRing((LinearRing) polygon.getExteriorRing());
                if (relateEnclosedRing == spatialRelation2) {
                    int i10 = 0;
                    while (true) {
                        if (i10 < polygon.getNumInteriorRing()) {
                            int i11 = AnonymousClass4.$SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[relateEnclosedRing((LinearRing) polygon.getInteriorRingN(i10)).ordinal()];
                            if (i11 != 1 && i11 != 2) {
                                if (i11 == 3) {
                                    relateEnclosedRing = SpatialRelation.DISJOINT;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    relateEnclosedRing = SpatialRelation.INTERSECTS;
                }
                SpatialRelation[] spatialRelationArr4 = this.val$result;
                spatialRelationArr4[0] = relateEnclosedRing.combine(spatialRelationArr4[0]);
            }

            SpatialRelation relateEnclosedRing(LinearRing linearRing) {
                SpatialRelation relateLineString = relateLineString(linearRing);
                return (relateLineString == SpatialRelation.DISJOINT && ((JtsSpatialContext) ((BaseShape) JtsGeometry.this).ctx).getGeometryFactory().createPolygon(linearRing, (LinearRing[]) null).contains(this.ctrGeom)) ? SpatialRelation.CONTAINS : relateLineString;
            }

            SpatialRelation relateLineString(LineString lineString) {
                CoordinateSequence coordinateSequence = lineString.getCoordinateSequence();
                boolean z10 = lineString instanceof LinearRing;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < coordinateSequence.size(); i12++) {
                    if (i12 != 0 || !z10) {
                        i11++;
                        if (this.calcSqd.distance(this.val$circle.getCenter(), coordinateSequence.getX(i12), coordinateSequence.getY(i12)) > this.radiusSquared) {
                            i10++;
                        }
                        if (i11 != i10 && i10 != 0) {
                            return SpatialRelation.INTERSECTS;
                        }
                    }
                }
                if (i10 == 0) {
                    return SpatialRelation.WITHIN.combine(this.val$result[0]);
                }
                for (int i13 = 1; i13 < coordinateSequence.size(); i13++) {
                    int i14 = i13 - 1;
                    if (this.calcSqd.distanceToLineSegment(this.val$circle.getCenter(), coordinateSequence.getX(i14), coordinateSequence.getY(i14), coordinateSequence.getX(i13), coordinateSequence.getY(i13)) <= this.radiusSquared) {
                        return SpatialRelation.INTERSECTS;
                    }
                }
                return SpatialRelation.DISJOINT;
            }
        });
        SpatialRelation spatialRelation2 = spatialRelationArr[0];
        return spatialRelation2 == null ? spatialRelation : spatialRelation2;
    }

    private static Geometry unwrapDateline(Geometry geometry) {
        if (geometry.getEnvelopeInternal().getWidth() < 180.0d) {
            return geometry;
        }
        if (!(geometry instanceof GeometryCollection)) {
            Geometry copy = geometry.copy();
            final int[] iArr = {0};
            copy.apply(new GeometryFilter() { // from class: org.locationtech.spatial4j.shape.jts.JtsGeometry.2
                public void filter(Geometry geometry2) {
                    int unwrapDateline;
                    if (geometry2 instanceof LineString) {
                        if (geometry2.getEnvelopeInternal().getWidth() < 180.0d) {
                            return;
                        } else {
                            unwrapDateline = JtsGeometry.unwrapDateline((LineString) geometry2);
                        }
                    } else if (!(geometry2 instanceof Polygon) || geometry2.getEnvelopeInternal().getWidth() < 180.0d) {
                        return;
                    } else {
                        unwrapDateline = JtsGeometry.unwrapDateline((Polygon) geometry2);
                    }
                    int[] iArr2 = iArr;
                    iArr2[0] = Math.max(iArr2[0], unwrapDateline);
                }
            });
            if (iArr[0] <= 0) {
                return geometry;
            }
            copy.geometryChanged();
            return copy;
        }
        if (geometry instanceof MultiPoint) {
            return geometry;
        }
        GeometryCollection geometryCollection = (GeometryCollection) geometry;
        ArrayList arrayList = new ArrayList(geometryCollection.getNumGeometries());
        boolean z10 = false;
        for (int i10 = 0; i10 < geometryCollection.getNumGeometries(); i10++) {
            Geometry geometryN = geometryCollection.getGeometryN(i10);
            Geometry unwrapDateline = unwrapDateline(geometryN);
            arrayList.add(unwrapDateline);
            z10 |= unwrapDateline != geometryN;
        }
        return !z10 ? geometry : geometry.getFactory().buildGeometry(arrayList);
    }

    public SpatialRelation relate(org.locationtech.spatial4j.shape.Point point) {
        if (getBoundingBox().relate(point).intersects()) {
            return relate((Geometry) (point instanceof JtsPoint ? ((JtsPoint) point).getGeom() : ((JtsSpatialContext) this.ctx).getGeometryFactory().createPoint(new Coordinate(point.getX(), point.getY()))));
        }
        return SpatialRelation.DISJOINT;
    }

    public SpatialRelation relate(Rectangle rectangle) {
        SpatialRelation relate = this.bbox.relate(rectangle);
        return (relate == SpatialRelation.WITHIN || relate == SpatialRelation.DISJOINT) ? relate : relate(((JtsSpatialContext) this.ctx).getGeometryFrom(rectangle));
    }

    @Override // org.locationtech.spatial4j.shape.Shape
    public SpatialRelation relate(Shape shape) {
        if (shape instanceof org.locationtech.spatial4j.shape.Point) {
            return relate((org.locationtech.spatial4j.shape.Point) shape);
        }
        if (shape instanceof Rectangle) {
            return relate((Rectangle) shape);
        }
        if (shape instanceof Circle) {
            return relate((Circle) shape);
        }
        if (shape instanceof JtsGeometry) {
            return relate((JtsGeometry) shape);
        }
        if (shape instanceof BufferedLineString) {
            throw new UnsupportedOperationException("Can't use BufferedLineString with JtsGeometry");
        }
        return shape.relate(this).transpose();
    }

    public SpatialRelation relate(JtsGeometry jtsGeometry) {
        return relate(jtsGeometry.geom);
    }
}
