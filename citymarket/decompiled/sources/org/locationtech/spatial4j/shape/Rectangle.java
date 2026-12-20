package org.locationtech.spatial4j.shape;

/* loaded from: classes3.dex */
public interface Rectangle extends Shape {
    boolean getCrossesDateLine();

    double getHeight();

    double getMaxX();

    double getMaxY();

    double getMinX();

    double getMinY();

    double getWidth();

    SpatialRelation relateXRange(double d10, double d11);

    SpatialRelation relateYRange(double d10, double d11);

    void reset(double d10, double d11, double d12, double d13);
}
