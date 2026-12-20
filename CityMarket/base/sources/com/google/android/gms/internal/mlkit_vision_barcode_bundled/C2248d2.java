package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2248d2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f19229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F0 f19230b;

    public C2248d2(H0 h10, C2243c2 c2243c2) {
        if (!(h10 instanceof C2258f2)) {
            this.f19229a = null;
            this.f19230b = (F0) h10;
            return;
        }
        C2258f2 c2258f2 = (C2258f2) h10;
        ArrayDeque arrayDeque = new ArrayDeque(c2258f2.f19237g);
        this.f19229a = arrayDeque;
        arrayDeque.push(c2258f2);
        H0 h11 = c2258f2.f19234d;
        while (h11 instanceof C2258f2) {
            C2258f2 c2258f3 = (C2258f2) h11;
            this.f19229a.push(c2258f3);
            h11 = c2258f3.f19234d;
        }
        this.f19230b = (F0) h11;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final F0 next() {
        F0 f10;
        F0 f11 = this.f19230b;
        if (f11 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f19229a;
            f10 = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            H0 h10 = ((C2258f2) arrayDeque.pop()).f19235e;
            while (h10 instanceof C2258f2) {
                C2258f2 c2258f2 = (C2258f2) h10;
                arrayDeque.push(c2258f2);
                h10 = c2258f2.f19234d;
            }
            f10 = (F0) h10;
        } while (f10.e() == 0);
        this.f19230b = f10;
        return f11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19230b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
