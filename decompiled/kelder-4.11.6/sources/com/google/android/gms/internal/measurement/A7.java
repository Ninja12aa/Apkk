package com.google.android.gms.internal.measurement;

import io.flutter.embedding.android.KeyboardMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import r3.InterfaceC1720y;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class A7 extends r3.r {

    /* renamed from: Z, reason: collision with root package name */
    public u.o0 f6743Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f6744a0;

    public A7(u.o0 o0Var, int i5) {
        this.f6743Z = o0Var;
        this.f6744a0 = i5;
    }

    @Override // r3.r
    public final void c() {
        AtomicLong atomicLong;
        long j;
        int i5;
        int i6;
        boolean z2;
        u.o0 o0Var = this.f6743Z;
        this.f6743Z = null;
        if (o0Var == null) {
            return;
        }
        do {
            atomicLong = (AtomicLong) o0Var.f12062b;
            j = atomicLong.get();
            i5 = (int) j;
            long j6 = j >>> 32;
            if (i5 == Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 13);
                sb.append("Refcount is: ");
                sb.append(j);
                throw new AssertionError(sb.toString());
            }
            i6 = (int) j6;
            z2 = i5 == -2147483647;
            if (z2) {
                i6++;
            }
        } while (!atomicLong.compareAndSet(j, (i6 << 32) | (KeyboardMap.kValueMask & (i5 - 1))));
        if (z2) {
            while (true) {
                AtomicReference atomicReference = (AtomicReference) o0Var.f12063c;
                B7 b7 = (B7) atomicReference.get();
                if (b7 != null) {
                    if (b7.f6755Z <= this.f6744a0) {
                        b7.cancel(true);
                        while (!atomicReference.compareAndSet(b7, null)) {
                            if (atomicReference.get() != b7) {
                                break;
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

    @Override // r3.r
    public final String k() {
        InterfaceC1720y interfaceC1720y;
        u.o0 o0Var = this.f6743Z;
        if (o0Var == null || (interfaceC1720y = (InterfaceC1720y) ((RunnableC0980v6) o0Var.f12061a).f7613T) == null) {
            return null;
        }
        String obj = interfaceC1720y.toString();
        String f6 = AbstractC1781v.f(new StringBuilder(obj.length() + 11), "callable=[", obj, "]");
        B7 b7 = (B7) ((AtomicReference) this.f6743Z.f12063c).get();
        if (b7 == null) {
            return f6;
        }
        int length = f6.length();
        String rVar = b7.toString();
        StringBuilder sb = new StringBuilder(rVar.length() + length + 9 + 1);
        sb.append(f6);
        sb.append(", trial=[");
        sb.append(rVar);
        sb.append("]");
        return sb.toString();
    }
}
