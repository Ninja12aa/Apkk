package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2233a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f19223a = new ArrayDeque();

    private C2233a2() {
    }

    public /* synthetic */ C2233a2(Z1 z10) {
    }

    public final void a(H0 h10) {
        if (!h10.h()) {
            if (!(h10 instanceof C2258f2)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(h10.getClass())));
            }
            C2258f2 c2258f2 = (C2258f2) h10;
            a(c2258f2.f19234d);
            a(c2258f2.f19235e);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(C2258f2.f19232h, h10.e());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        ArrayDeque arrayDeque = this.f19223a;
        int iB = C2258f2.B(iBinarySearch + 1);
        if (arrayDeque.isEmpty() || ((H0) arrayDeque.peek()).e() >= iB) {
            arrayDeque.push(h10);
            return;
        }
        int iB2 = C2258f2.B(iBinarySearch);
        H0 c2258f3 = (H0) arrayDeque.pop();
        while (true) {
            if (arrayDeque.isEmpty() || ((H0) arrayDeque.peek()).e() >= iB2) {
                break;
            } else {
                c2258f3 = new C2258f2((H0) arrayDeque.pop(), c2258f3);
            }
        }
        C2258f2 c2258f4 = new C2258f2(c2258f3, h10);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(C2258f2.f19232h, c2258f4.f19233c);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((H0) arrayDeque.peek()).e() >= C2258f2.B(iBinarySearch2 + 1)) {
                break;
            } else {
                c2258f4 = new C2258f2((H0) arrayDeque.pop(), c2258f4);
            }
        }
        arrayDeque.push(c2258f4);
    }
}
