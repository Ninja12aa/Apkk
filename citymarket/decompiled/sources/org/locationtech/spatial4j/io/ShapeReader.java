package org.locationtech.spatial4j.io;

import java.io.Reader;
import org.locationtech.spatial4j.shape.Shape;

/* loaded from: classes3.dex */
public interface ShapeReader extends ShapeIO {
    Shape read(Reader reader);

    Shape read(Object obj);

    Shape readIfSupported(Object obj);
}
