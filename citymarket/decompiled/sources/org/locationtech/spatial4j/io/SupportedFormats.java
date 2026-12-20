package org.locationtech.spatial4j.io;

import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.shape.Shape;

/* loaded from: classes3.dex */
public class SupportedFormats {
    private final List<ShapeReader> readers;
    private final List<ShapeWriter> writers;
    private final ShapeReader wktReader = getReader(ShapeIO.WKT);
    private final ShapeWriter wktWriter = getWriter(ShapeIO.WKT);
    private final ShapeReader geoJsonReader = getReader(ShapeIO.GeoJSON);
    private final ShapeWriter geoJsonWriter = getWriter(ShapeIO.GeoJSON);

    public SupportedFormats(List<ShapeReader> list, List<ShapeWriter> list2) {
        this.readers = list;
        this.writers = list2;
    }

    public ShapeReader getGeoJsonReader() {
        return this.geoJsonReader;
    }

    public ShapeWriter getGeoJsonWriter() {
        return this.geoJsonWriter;
    }

    public ShapeReader getReader(String str) {
        for (ShapeReader shapeReader : this.readers) {
            if (str.equals(shapeReader.getFormatName())) {
                return shapeReader;
            }
        }
        return null;
    }

    public List<ShapeReader> getReaders() {
        return this.readers;
    }

    public ShapeReader getWktReader() {
        return this.wktReader;
    }

    public ShapeWriter getWktWriter() {
        return this.wktWriter;
    }

    public ShapeWriter getWriter(String str) {
        for (ShapeWriter shapeWriter : this.writers) {
            if (str.equals(shapeWriter.getFormatName())) {
                return shapeWriter;
            }
        }
        return null;
    }

    public List<ShapeWriter> getWriters() {
        return this.writers;
    }

    public Shape read(String str) {
        Iterator<ShapeReader> it = this.readers.iterator();
        while (it.hasNext()) {
            Shape readIfSupported = it.next().readIfSupported(str);
            if (readIfSupported != null) {
                return readIfSupported;
            }
        }
        return null;
    }
}
