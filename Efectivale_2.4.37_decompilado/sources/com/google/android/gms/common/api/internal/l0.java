package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    private final r1.b f7242a;

    /* renamed from: b, reason: collision with root package name */
    private final Feature f7243b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ l0(r1.b bVar, Feature feature, r1.k kVar) {
        this.f7242a = bVar;
        this.f7243b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l0)) {
            l0 l0Var = (l0) obj;
            if (t1.d.a(this.f7242a, l0Var.f7242a) && t1.d.a(this.f7243b, l0Var.f7243b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(this.f7242a, this.f7243b);
    }

    public final String toString() {
        return t1.d.c(this).a("key", this.f7242a).a("feature", this.f7243b).toString();
    }
}
