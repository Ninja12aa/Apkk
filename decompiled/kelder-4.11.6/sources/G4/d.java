package G4;

import X2.A;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* renamed from: S, reason: collision with root package name */
    public final e f1719S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1720T;

    /* renamed from: U, reason: collision with root package name */
    public final int f1721U;

    public d(e eVar, int i5, int i6) {
        this.f1719S = eVar;
        this.f1720T = i5;
        A.a(i5, i6, eVar.a());
        this.f1721U = i6 - i5;
    }

    @Override // G4.e
    public final int a() {
        return this.f1721U;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        int i6 = this.f1721U;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(android.support.v4.media.session.a.k(i5, i6, "index: ", ", size: "));
        }
        return this.f1719S.get(this.f1720T + i5);
    }

    @Override // G4.e, java.util.List
    public final List subList(int i5, int i6) {
        A.a(i5, i6, this.f1721U);
        int i7 = this.f1720T;
        return new d(this.f1719S, i5 + i7, i7 + i6);
    }
}
