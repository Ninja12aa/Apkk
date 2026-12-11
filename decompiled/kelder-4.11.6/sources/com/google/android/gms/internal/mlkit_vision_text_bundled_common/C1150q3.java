package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.q3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1150q3 extends AbstractC1157r3 {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f7946U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f7947V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ AbstractC1157r3 f7948W;

    public C1150q3(AbstractC1157r3 abstractC1157r3, int i5, int i6) {
        this.f7948W = abstractC1157r3;
        this.f7946U = i5;
        this.f7947V = i6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final int b() {
        return this.f7948W.c() + this.f7946U + this.f7947V;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final int c() {
        return this.f7948W.c() + this.f7946U;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final Object[] f() {
        return this.f7948W.f();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        X2.W3.a(i5, this.f7947V);
        return this.f7948W.get(i5 + this.f7946U);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1157r3, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final AbstractC1157r3 subList(int i5, int i6) {
        X2.W3.b(i5, i6, this.f7947V);
        int i7 = this.f7946U;
        return this.f7948W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7947V;
    }
}
