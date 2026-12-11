package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1112l5 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1032b5 f7903a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7904b;

    public C1112l5(AbstractC1032b5 abstractC1032b5, int i5) {
        this.f7903a = abstractC1032b5;
        this.f7904b = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1112l5)) {
            return false;
        }
        C1112l5 c1112l5 = (C1112l5) obj;
        return this.f7903a == c1112l5.f7903a && this.f7904b == c1112l5.f7904b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f7903a) * 65535) + this.f7904b;
    }
}
