package com.google.android.gms.common.api.internal;

import java.util.Arrays;

/* renamed from: com.google.android.gms.common.api.internal.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0542a {

    /* renamed from: a, reason: collision with root package name */
    public final int f10043a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.i f10044b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.e f10045c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10046d;

    public C0542a(com.google.android.gms.common.api.i iVar, com.google.android.gms.common.api.e eVar, String str) {
        this.f10044b = iVar;
        this.f10045c = eVar;
        this.f10046d = str;
        this.f10043a = Arrays.hashCode(new Object[]{iVar, eVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0542a)) {
            return false;
        }
        C0542a c0542a = (C0542a) obj;
        return com.google.android.gms.common.internal.D.j(this.f10044b, c0542a.f10044b) && com.google.android.gms.common.internal.D.j(this.f10045c, c0542a.f10045c) && com.google.android.gms.common.internal.D.j(this.f10046d, c0542a.f10046d);
    }

    public final int hashCode() {
        return this.f10043a;
    }
}
