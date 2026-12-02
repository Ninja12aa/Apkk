package io.sentry.cache.tape;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public int f9831H = 0;

    /* renamed from: L, reason: collision with root package name */
    public long f9832L;

    /* renamed from: M, reason: collision with root package name */
    public int f9833M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ h f9834Q;

    public g(h hVar) {
        this.f9834Q = hVar;
        this.f9832L = hVar.f9840X.f9829a;
        this.f9833M = hVar.f9843a0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        h hVar = this.f9834Q;
        if (!hVar.f9846d0) {
            if (hVar.f9843a0 == this.f9833M) {
                if (this.f9831H != hVar.f9839Q) {
                    return true;
                }
                return false;
            }
            throw new ConcurrentModificationException();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte[] bArr = h.f9835e0;
        h hVar = this.f9834Q;
        if (!hVar.f9846d0) {
            if (hVar.f9843a0 == this.f9833M) {
                int i6 = hVar.f9839Q;
                if (i6 != 0) {
                    if (this.f9831H < i6) {
                        try {
                            f Q6 = hVar.Q(this.f9832L);
                            int i7 = Q6.f9830b;
                            long j = Q6.f9829a;
                            byte[] bArr2 = new byte[i7];
                            long j6 = j + 4;
                            long Y6 = hVar.Y(j6);
                            this.f9832L = Y6;
                            if (!hVar.W(i7, Y6, bArr2)) {
                                this.f9831H = hVar.f9839Q;
                                return bArr;
                            }
                            this.f9832L = hVar.Y(j6 + i7);
                            this.f9831H++;
                            return bArr2;
                        } catch (IOException e5) {
                            throw e5;
                        } catch (OutOfMemoryError unused) {
                            hVar.V();
                            this.f9831H = hVar.f9839Q;
                            return bArr;
                        }
                    }
                    throw new NoSuchElementException();
                }
                throw new NoSuchElementException();
            }
            throw new ConcurrentModificationException();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.util.Iterator
    public final void remove() {
        h hVar = this.f9834Q;
        if (hVar.f9843a0 == this.f9833M) {
            if (hVar.f9839Q != 0) {
                if (this.f9831H == 1) {
                    hVar.U(1);
                    this.f9833M = hVar.f9843a0;
                    this.f9831H--;
                    return;
                }
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            throw new NoSuchElementException();
        }
        throw new ConcurrentModificationException();
    }
}
