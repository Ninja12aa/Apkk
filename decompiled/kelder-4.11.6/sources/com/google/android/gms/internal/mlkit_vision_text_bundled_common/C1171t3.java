package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.t3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1171t3 extends AbstractC1157r3 {

    /* renamed from: W, reason: collision with root package name */
    public static final C1171t3 f7960W = new C1171t3(0, new Object[0]);

    /* renamed from: U, reason: collision with root package name */
    public final transient Object[] f7961U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f7962V;

    public C1171t3(int i5, Object[] objArr) {
        this.f7961U = objArr;
        this.f7962V = i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1157r3, com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f7961U;
        int i5 = this.f7962V;
        System.arraycopy(objArr2, 0, objArr, 0, i5);
        return i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final int b() {
        return this.f7962V;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final int c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1126n3
    public final Object[] f() {
        return this.f7961U;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        X2.W3.a(i5, this.f7962V);
        Object obj = this.f7961U[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7962V;
    }
}
