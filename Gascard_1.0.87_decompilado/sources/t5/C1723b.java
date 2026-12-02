package t5;

import B.AbstractC0025m0;
import O2.Q7;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1723b extends AbstractC1724c implements RandomAccess {

    /* renamed from: H, reason: collision with root package name */
    public final AbstractC1724c f13068H;

    /* renamed from: L, reason: collision with root package name */
    public final int f13069L;

    /* renamed from: M, reason: collision with root package name */
    public final int f13070M;

    public C1723b(AbstractC1724c abstractC1724c, int i6, int i7) {
        this.f13068H = abstractC1724c;
        this.f13069L = i6;
        Q7.a(i6, i7, abstractC1724c.d());
        this.f13070M = i7 - i6;
    }

    @Override // t5.AbstractC1724c
    public final int d() {
        return this.f13070M;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        int i7 = this.f13070M;
        if (i6 >= 0 && i6 < i7) {
            return this.f13068H.get(this.f13069L + i6);
        }
        throw new IndexOutOfBoundsException(AbstractC0025m0.h(i6, i7, "index: ", ", size: "));
    }
}
