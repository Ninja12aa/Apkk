package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134o3 {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f7932a = new Object[4];

    /* renamed from: b, reason: collision with root package name */
    public int f7933b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7934c;

    public final void a(G2.a aVar) {
        int i5 = this.f7933b;
        int i6 = i5 + 1;
        Object[] objArr = this.f7932a;
        int length = objArr.length;
        if (length < i6) {
            int i7 = length + (length >> 1) + 1;
            if (i7 < i6) {
                int highestOneBit = Integer.highestOneBit(i5);
                i7 = highestOneBit + highestOneBit;
            }
            if (i7 < 0) {
                i7 = Integer.MAX_VALUE;
            }
            this.f7932a = Arrays.copyOf(objArr, i7);
            this.f7934c = false;
        } else if (this.f7934c) {
            this.f7932a = (Object[]) objArr.clone();
            this.f7934c = false;
        }
        Object[] objArr2 = this.f7932a;
        int i8 = this.f7933b;
        this.f7933b = i8 + 1;
        objArr2[i8] = aVar;
    }

    public final C1171t3 b() {
        this.f7934c = true;
        Object[] objArr = this.f7932a;
        int i5 = this.f7933b;
        C1142p3 c1142p3 = AbstractC1157r3.f7953T;
        return i5 == 0 ? C1171t3.f7960W : new C1171t3(i5, objArr);
    }
}
