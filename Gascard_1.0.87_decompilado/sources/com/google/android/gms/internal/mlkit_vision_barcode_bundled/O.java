package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O extends P {

    /* renamed from: H, reason: collision with root package name */
    public int f6755H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final int f6756L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ T f6757M;

    public O(T t6) {
        this.f6757M = t6;
        this.f6756L = t6.g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final byte a() {
        int i6 = this.f6755H;
        if (i6 < this.f6756L) {
            this.f6755H = i6 + 1;
            return this.f6757M.e(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6755H < this.f6756L) {
            return true;
        }
        return false;
    }
}
