package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0991x {

    /* renamed from: b, reason: collision with root package name */
    public static final C0955t f7655b = new C0955t(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0991x f7656c;

    /* renamed from: a, reason: collision with root package name */
    public final C0982w f7657a;

    static {
        List list = Collections.EMPTY_LIST;
        f7656c = new C0991x(new C0982w());
    }

    public C0991x(C0982w c0982w) {
        this.f7657a = c0982w;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0991x) && ((C0991x) obj).f7657a.equals(this.f7657a);
    }

    public final int hashCode() {
        return ~this.f7657a.hashCode();
    }

    public final String toString() {
        return this.f7657a.toString();
    }
}
