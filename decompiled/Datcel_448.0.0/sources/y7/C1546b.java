package y7;

import java.util.List;
import java.util.RandomAccess;
import r2.AbstractC1192f;

/* renamed from: y7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1546b extends AbstractC1547c implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1547c f17849a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17850b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17851c;

    public C1546b(AbstractC1547c abstractC1547c, int i9, int i10) {
        this.f17849a = abstractC1547c;
        this.f17850b = i9;
        AbstractC1192f.a(i9, i10, abstractC1547c.v());
        this.f17851c = i10 - i9;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        int i10 = this.f17851c;
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(U4.e.f("index: ", i9, i10, ", size: "));
        }
        return this.f17849a.get(this.f17850b + i9);
    }

    @Override // y7.AbstractC1547c, java.util.List
    public final List subList(int i9, int i10) {
        AbstractC1192f.a(i9, i10, this.f17851c);
        int i11 = this.f17850b;
        return new C1546b(this.f17849a, i9 + i11, i11 + i10);
    }

    @Override // y7.AbstractC1547c
    public final int v() {
        return this.f17851c;
    }
}
