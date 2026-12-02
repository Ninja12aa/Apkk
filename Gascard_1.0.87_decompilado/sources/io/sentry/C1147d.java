package io.sentry;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1147d implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public int f9862H;

    /* renamed from: L, reason: collision with root package name */
    public int f9863L = -1;

    /* renamed from: M, reason: collision with root package name */
    public boolean f9864M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ C1150e f9865Q;

    public C1147d(C1150e c1150e) {
        this.f9865Q = c1150e;
        this.f9862H = c1150e.f9874L;
        this.f9864M = c1150e.f9876Q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9864M && this.f9862H == this.f9865Q.f9875M) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            int i6 = 0;
            this.f9864M = false;
            int i7 = this.f9862H;
            this.f9863L = i7;
            int i8 = i7 + 1;
            C1150e c1150e = this.f9865Q;
            if (i8 < c1150e.f9877X) {
                i6 = i8;
            }
            this.f9862H = i6;
            return c1150e.f9873H[i7];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i6;
        C1150e c1150e = this.f9865Q;
        int i7 = c1150e.f9877X;
        int i8 = this.f9863L;
        if (i8 != -1) {
            int i9 = c1150e.f9874L;
            if (i8 == i9) {
                c1150e.remove();
                this.f9863L = -1;
                return;
            }
            int i10 = i8 + 1;
            if (i9 < i8 && i10 < (i6 = c1150e.f9875M)) {
                Object[] objArr = c1150e.f9873H;
                System.arraycopy(objArr, i10, objArr, i8, i6 - i10);
            } else {
                while (i10 != c1150e.f9875M) {
                    if (i10 >= i7) {
                        Object[] objArr2 = c1150e.f9873H;
                        objArr2[i10 - 1] = objArr2[0];
                    } else {
                        Object[] objArr3 = c1150e.f9873H;
                        int i11 = i10 - 1;
                        if (i11 < 0) {
                            i11 = i7 - 1;
                        }
                        objArr3[i11] = objArr3[i10];
                        i10++;
                        if (i10 >= i7) {
                        }
                    }
                    i10 = 0;
                }
            }
            this.f9863L = -1;
            int i12 = c1150e.f9875M - 1;
            if (i12 < 0) {
                i12 = i7 - 1;
            }
            c1150e.f9875M = i12;
            c1150e.f9873H[i12] = null;
            c1150e.f9876Q = false;
            int i13 = this.f9862H - 1;
            if (i13 < 0) {
                i13 = i7 - 1;
            }
            this.f9862H = i13;
            return;
        }
        throw new IllegalStateException();
    }
}
