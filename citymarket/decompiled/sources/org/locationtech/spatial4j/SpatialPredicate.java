package org.locationtech.spatial4j;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.SpatialRelation;

/* loaded from: classes3.dex */
public abstract class SpatialPredicate implements Serializable {
    private final String name;
    private static final Map<String, SpatialPredicate> registry = new HashMap();
    private static final List<SpatialPredicate> list = new ArrayList();
    public static final SpatialPredicate BBoxIntersects = new SpatialPredicate("BBoxIntersects") { // from class: org.locationtech.spatial4j.SpatialPredicate.1
        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.getBoundingBox().relate(shape2).intersects();
        }
    };
    public static final SpatialPredicate BBoxWithin = new SpatialPredicate("BBoxWithin") { // from class: org.locationtech.spatial4j.SpatialPredicate.2
        {
            register("BBoxCoveredBy");
        }

        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            Rectangle boundingBox = shape.getBoundingBox();
            return boundingBox.relate(shape2) == SpatialRelation.WITHIN || boundingBox.equals(shape2);
        }
    };
    public static final SpatialPredicate Contains = new SpatialPredicate("Contains") { // from class: org.locationtech.spatial4j.SpatialPredicate.3
        {
            register("Covers");
        }

        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.relate(shape2) == SpatialRelation.CONTAINS || shape.equals(shape2);
        }
    };
    public static final SpatialPredicate Intersects = new SpatialPredicate("Intersects") { // from class: org.locationtech.spatial4j.SpatialPredicate.4
        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.relate(shape2).intersects();
        }
    };
    public static final SpatialPredicate IsEqualTo = new SpatialPredicate("Equals") { // from class: org.locationtech.spatial4j.SpatialPredicate.5
        {
            register("IsEqualTo");
        }

        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.equals(shape2);
        }
    };
    public static final SpatialPredicate IsDisjointTo = new SpatialPredicate("Disjoint") { // from class: org.locationtech.spatial4j.SpatialPredicate.6
        {
            register("IsDisjointTo");
        }

        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return !shape.relate(shape2).intersects();
        }
    };
    public static final SpatialPredicate IsWithin = new SpatialPredicate("Within") { // from class: org.locationtech.spatial4j.SpatialPredicate.7
        {
            register("IsWithin");
            register("CoveredBy");
        }

        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.relate(shape2) == SpatialRelation.WITHIN || shape.equals(shape2);
        }
    };
    public static final SpatialPredicate Overlaps = new SpatialPredicate("Overlaps") { // from class: org.locationtech.spatial4j.SpatialPredicate.8
        @Override // org.locationtech.spatial4j.SpatialPredicate
        public boolean evaluate(Shape shape, Shape shape2) {
            return shape.relate(shape2) == SpatialRelation.INTERSECTS;
        }
    };

    protected SpatialPredicate(String str) {
        this.name = str;
        register(str);
        list.add(this);
    }

    public static SpatialPredicate get(String str) {
        Map<String, SpatialPredicate> map = registry;
        SpatialPredicate spatialPredicate = map.get(str);
        if (spatialPredicate == null) {
            spatialPredicate = map.get(str.toUpperCase(Locale.ROOT));
        }
        if (spatialPredicate != null) {
            return spatialPredicate;
        }
        throw new IllegalArgumentException("Unknown Operation: " + str);
    }

    public static boolean is(SpatialPredicate spatialPredicate, SpatialPredicate... spatialPredicateArr) {
        for (SpatialPredicate spatialPredicate2 : spatialPredicateArr) {
            if (spatialPredicate == spatialPredicate2) {
                return true;
            }
        }
        return false;
    }

    public static List<SpatialPredicate> values() {
        return list;
    }

    public abstract boolean evaluate(Shape shape, Shape shape2);

    public String getName() {
        return this.name;
    }

    protected void register(String str) {
        Map<String, SpatialPredicate> map = registry;
        map.put(str, this);
        map.put(str.toUpperCase(Locale.ROOT), this);
    }

    public String toString() {
        return this.name;
    }
}
