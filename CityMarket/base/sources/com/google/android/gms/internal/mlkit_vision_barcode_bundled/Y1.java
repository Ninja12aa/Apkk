package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y1 extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2248d2 f19212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A0 f19213b;

    public Y1(C2258f2 c2258f2) {
        C2248d2 c2248d2 = new C2248d2(c2258f2, null);
        this.f19212a = c2248d2;
        this.f19213b = c2248d2.hasNext() ? new A0(c2248d2.next()) : null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.B0
    public final byte a() {
        A0 a10 = this.f19213b;
        if (a10 == null) {
            throw new NoSuchElementException();
        }
        byte bA = a10.a();
        if (!this.f19213b.hasNext()) {
            C2248d2 c2248d2 = this.f19212a;
            this.f19213b = c2248d2.hasNext() ? new A0(c2248d2.next()) : null;
        }
        return bA;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19213b != null;
    }
}
