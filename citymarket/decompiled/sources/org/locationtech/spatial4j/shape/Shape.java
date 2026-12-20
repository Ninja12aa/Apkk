package org.locationtech.spatial4j.shape;

import org.locationtech.spatial4j.context.SpatialContext;

/* loaded from: classes3.dex */
public interface Shape {
    boolean equals(Object obj);

    double getArea(SpatialContext spatialContext);

    Rectangle getBoundingBox();

    Shape getBuffered(double d10, SpatialContext spatialContext);

    Point getCenter();

    SpatialContext getContext();

    boolean hasArea();

    boolean isEmpty();

    SpatialRelation relate(Shape shape);
}
