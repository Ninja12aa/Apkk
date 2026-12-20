package org.locationtech.spatial4j.io;

/* loaded from: classes3.dex */
public interface ShapeIO {
    public static final String GeoJSON = "GeoJSON";
    public static final String LEGACY = "LEGACY";
    public static final String POLY = "POLY";
    public static final String WKT = "WKT";

    String getFormatName();
}
