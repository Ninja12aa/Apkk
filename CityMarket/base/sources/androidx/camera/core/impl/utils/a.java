package androidx.camera.core.impl.utils;

import Q.h;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Enumeration<Map<String, h>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enumeration<Map<String, h>> f13804a;

    public a(ExifData.b bVar) {
        this.f13804a = Collections.enumeration(bVar.f13800a);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f13804a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Map<String, h> nextElement() {
        return new HashMap(this.f13804a.nextElement());
    }
}
