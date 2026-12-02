package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8456a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8457b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8458c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f8459d;

    public n3(String str, String str2, Bundle bundle, long j6) {
        this.f8456a = str;
        this.f8457b = str2;
        this.f8459d = bundle;
        this.f8458c = j6;
    }

    public static n3 b(zzaw zzawVar) {
        return new n3(zzawVar.f8900b, zzawVar.f8902f, zzawVar.f8901e.v0(), zzawVar.f8903g);
    }

    public final zzaw a() {
        return new zzaw(this.f8456a, new zzau(new Bundle(this.f8459d)), this.f8457b, this.f8458c);
    }

    public final String toString() {
        return "origin=" + this.f8457b + ",name=" + this.f8456a + ",params=" + this.f8459d.toString();
    }
}
