package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19126a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0 f19128c;

    public A0(H0 h10) {
        this.f19128c = h10;
        this.f19127b = h10.e();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.B0
    public final byte a() {
        int i10 = this.f19126a;
        if (i10 >= this.f19127b) {
            throw new NoSuchElementException();
        }
        this.f19126a = i10 + 1;
        return this.f19128c.c(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19126a < this.f19127b;
    }
}
