package org.locationtech.spatial4j.shape;

/* loaded from: classes3.dex */
public enum SpatialRelation {
    WITHIN,
    CONTAINS,
    DISJOINT,
    INTERSECTS;

    /* renamed from: org.locationtech.spatial4j.shape.SpatialRelation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation;

        static {
            int[] iArr = new int[SpatialRelation.values().length];
            $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation = iArr;
            try {
                iArr[SpatialRelation.CONTAINS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[SpatialRelation.WITHIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[SpatialRelation.DISJOINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SpatialRelation combine(SpatialRelation spatialRelation) {
        if (spatialRelation == this || spatialRelation == null) {
            return this;
        }
        SpatialRelation spatialRelation2 = DISJOINT;
        return ((this == spatialRelation2 && spatialRelation == CONTAINS) || (this == CONTAINS && spatialRelation == spatialRelation2)) ? CONTAINS : INTERSECTS;
    }

    public boolean intersects() {
        return this != DISJOINT;
    }

    public SpatialRelation inverse() {
        int i10 = AnonymousClass1.$SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[ordinal()];
        if (i10 == 1) {
            return DISJOINT;
        }
        if (i10 != 2 && i10 == 3) {
            return CONTAINS;
        }
        return INTERSECTS;
    }

    public SpatialRelation transpose() {
        int i10 = AnonymousClass1.$SwitchMap$org$locationtech$spatial4j$shape$SpatialRelation[ordinal()];
        return i10 != 1 ? i10 != 2 ? this : CONTAINS : WITHIN;
    }
}
