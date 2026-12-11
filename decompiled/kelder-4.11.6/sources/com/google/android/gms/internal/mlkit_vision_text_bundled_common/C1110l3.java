package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import B.AbstractC0020i;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1110l3 extends AbstractC1102k3 {

    /* renamed from: S, reason: collision with root package name */
    public final Object f7902S;

    public C1110l3(Object obj) {
        this.f7902S = obj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final Object a() {
        return this.f7902S;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final Object b() {
        return this.f7902S;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final boolean c() {
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final boolean equals(Object obj) {
        if (obj instanceof C1110l3) {
            return this.f7902S.equals(((C1110l3) obj).f7902S);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3
    public final int hashCode() {
        return this.f7902S.hashCode() + 1502476572;
    }

    public final String toString() {
        return AbstractC0020i.j("Optional.of(", this.f7902S.toString(), ")");
    }
}
