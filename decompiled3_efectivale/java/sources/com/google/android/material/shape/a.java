package com.google.android.material.shape;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends h3.c {

    /* renamed from: a, reason: collision with root package name */
    float f9880a = -1.0f;

    @Override // h3.c
    public void a(e eVar, float f6, float f7, float f8) {
        eVar.o(0.0f, f8 * f7, 180.0f, 180.0f - f6);
        double d6 = f8;
        double d7 = f7;
        eVar.m((float) (Math.sin(Math.toRadians(f6)) * d6 * d7), (float) (Math.sin(Math.toRadians(90.0f - f6)) * d6 * d7));
    }
}
