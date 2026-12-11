package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0901m8 implements n8 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0881k8 f7455a = new C0881k8();

    public abstract String a();

    public abstract String b();

    public abstract int c();

    public abstract String d();

    public String e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogSite{ class=");
        sb.append(a());
        sb.append(", method=");
        sb.append(b());
        sb.append(", line=");
        sb.append(c());
        if (d() != null) {
            sb.append(", file=");
            sb.append(d());
        }
        if (e() != null) {
            sb.append(", filePath=");
            sb.append(e());
        }
        sb.append(" }");
        return sb.toString();
    }
}
