package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC2403b;
import io.flutter.embedding.android.KeyboardMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.nf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1785nf extends AbstractC2403b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1819pf f18187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18188i;

    public /* synthetic */ C1785nf(C1819pf c1819pf, int i10, byte[] bArr) {
        this.f18187h = c1819pf;
        this.f18188i = i10;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        AtomicLong atomicLong;
        long j10;
        int i10;
        int i11;
        boolean z10;
        C1819pf c1819pf = this.f18187h;
        this.f18187h = null;
        if (c1819pf == null) {
            return;
        }
        do {
            atomicLong = c1819pf.f18249b;
            j10 = atomicLong.get();
            i10 = (int) j10;
            long j11 = j10 >>> 32;
            if (i10 == Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 13);
                sb2.append("Refcount is: ");
                sb2.append(j10);
                throw new AssertionError(sb2.toString());
            }
            i11 = (int) j11;
            z10 = i10 == -2147483647;
            if (z10) {
                i11++;
            }
        } while (!atomicLong.compareAndSet(j10, (((long) i11) << 32) | (KeyboardMap.kValueMask & ((long) (i10 - 1)))));
        if (z10) {
            while (true) {
                AtomicReference atomicReference = c1819pf.f18250c;
                C1802of c1802of = (C1802of) atomicReference.get();
                if (c1802of != null) {
                    if (c1802of.f18215h <= this.f18188i) {
                        c1802of.cancel(true);
                        while (!atomicReference.compareAndSet(c1802of, null)) {
                            if (atomicReference.get() != c1802of) {
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        com.google.common.util.concurrent.i iVar;
        C1819pf c1819pf = this.f18187h;
        if (c1819pf == null || (iVar = c1819pf.f18248a.f18106a) == null) {
            return null;
        }
        String string = iVar.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 11);
        sb2.append("callable=[");
        sb2.append(string);
        sb2.append(']');
        String string2 = sb2.toString();
        C1802of c1802of = (C1802of) this.f18187h.f18250c.get();
        if (c1802of == null) {
            return string2;
        }
        int length = string2.length();
        String string3 = c1802of.toString();
        StringBuilder sb3 = new StringBuilder(string3.length() + length + 9 + 1);
        sb3.append(string2);
        sb3.append(", trial=[");
        sb3.append(string3);
        sb3.append(']');
        return sb3.toString();
    }
}
