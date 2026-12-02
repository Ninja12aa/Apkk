package com.horcrux.svg;

/* compiled from: PathParser.java */
/* loaded from: classes2.dex */
class PathElement {
    Point[] points;
    ElementType type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathElement(ElementType type, Point[] points) {
        this.type = type;
        this.points = points;
    }
}
