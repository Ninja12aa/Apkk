package com.google.android.gms.internal.measurement;

import com.google.common.annotations.GoogleInternal;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1634f implements InterfaceC1651g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1600d f17995a = new C1600d();

    public abstract String a();

    public abstract String b();

    public abstract int c();

    public abstract String d();

    @GoogleInternal
    public String e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogSite{ class=");
        sb2.append(a());
        sb2.append(", method=");
        sb2.append(b());
        sb2.append(", line=");
        sb2.append(c());
        if (d() != null) {
            sb2.append(", file=");
            sb2.append(d());
        }
        if (e() != null) {
            sb2.append(", filePath=");
            sb2.append(e());
        }
        sb2.append(" }");
        return sb2.toString();
    }
}
