package org.locationtech.spatial4j.io;

import java.io.Writer;
import org.locationtech.spatial4j.shape.Shape;

/* loaded from: classes3.dex */
public interface ShapeWriter extends ShapeIO {
    String toString(Shape shape);

    void write(Writer writer, Shape shape);
}
