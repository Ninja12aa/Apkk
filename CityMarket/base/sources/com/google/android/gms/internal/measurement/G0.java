package com.google.android.gms.internal.measurement;

import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1973z0 f17416b = new C1973z0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G0 f17417c = new G0(new F0(Collections.emptyList()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f17418a;

    private G0(F0 f10) {
        this.f17418a = f10;
    }

    public final G0 a(G0 g10) {
        F0 f10 = g10.f17418a;
        if (f10.isEmpty()) {
            return this;
        }
        F0 f11 = this.f17418a;
        return f11.isEmpty() ? g10 : new G0(new F0(f11, f10));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof G0) && ((G0) obj).f17418a.equals(this.f17418a);
    }

    public final int hashCode() {
        return ~this.f17418a.hashCode();
    }

    public final String toString() {
        return this.f17418a.toString();
    }
}
