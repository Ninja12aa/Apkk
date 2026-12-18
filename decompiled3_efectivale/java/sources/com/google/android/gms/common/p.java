package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class p extends n {

    /* renamed from: f, reason: collision with root package name */
    private static final WeakReference f7516f = new WeakReference(null);

    /* renamed from: e, reason: collision with root package name */
    private WeakReference f7517e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(byte[] bArr) {
        super(bArr);
        this.f7517e = f7516f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.common.n
    public final byte[] F0() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.f7517e.get();
                if (bArr == null) {
                    bArr = G0();
                    this.f7517e = new WeakReference(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    protected abstract byte[] G0();
}
