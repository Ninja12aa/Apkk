package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6728H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final Object f6729L;

    /* renamed from: M, reason: collision with root package name */
    public Iterable f6730M;

    public H0(T t6) {
        if (t6 instanceof I0) {
            I0 i02 = (I0) t6;
            ArrayDeque arrayDeque = new ArrayDeque(i02.f6736Z);
            this.f6729L = arrayDeque;
            arrayDeque.push(i02);
            T t7 = i02.f6733Q;
            while (t7 instanceof I0) {
                I0 i03 = (I0) t7;
                ((ArrayDeque) this.f6729L).push(i03);
                t7 = i03.f6733Q;
            }
            this.f6730M = (S) t7;
            return;
        }
        this.f6729L = null;
        this.f6730M = (S) t6;
    }

    public S a() {
        S s6;
        ArrayDeque arrayDeque = (ArrayDeque) this.f6729L;
        S s7 = (S) this.f6730M;
        if (s7 == null) {
            throw new NoSuchElementException();
        }
        do {
            s6 = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            T t6 = ((I0) arrayDeque.pop()).f6734X;
            while (t6 instanceof I0) {
                I0 i02 = (I0) t6;
                arrayDeque.push(i02);
                t6 = i02.f6733Q;
            }
            s6 = (S) t6;
        } while (s6.g() == 0);
        this.f6730M = s6;
        return s7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6728H) {
            case 0:
                if (((S) this.f6730M) != null) {
                    return true;
                }
                return false;
            default:
                return ((io.sentry.cache.tape.g) this.f6729L).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6728H) {
            case 0:
                return a();
            default:
                return ((io.sentry.cache.tape.c) this.f6730M).f9827M.k((byte[]) ((io.sentry.cache.tape.g) this.f6729L).next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6728H) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((io.sentry.cache.tape.g) this.f6729L).remove();
                return;
        }
    }

    public H0(io.sentry.cache.tape.c cVar, io.sentry.cache.tape.g gVar) {
        this.f6730M = cVar;
        this.f6729L = gVar;
    }
}
