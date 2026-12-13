package S0;

import C0.AbstractC0006a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import v0.AbstractC1352O;
import y0.AbstractC1527v;

/* renamed from: S0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0266p extends AbstractC0006a {

    /* renamed from: e, reason: collision with root package name */
    public final int f6126e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6127f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f6128g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f6129h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC1352O[] f6130i;

    /* renamed from: j, reason: collision with root package name */
    public final Object[] f6131j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f6132k;

    public C0266p(ArrayList arrayList, m0 m0Var) {
        super(m0Var);
        int size = arrayList.size();
        this.f6128g = new int[size];
        this.f6129h = new int[size];
        this.f6130i = new AbstractC1352O[size];
        this.f6131j = new Object[size];
        this.f6132k = new HashMap();
        Iterator it = arrayList.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            C0268s c0268s = (C0268s) it.next();
            AbstractC1352O[] abstractC1352OArr = this.f6130i;
            D d4 = c0268s.f6153a.f5891B;
            abstractC1352OArr[i11] = d4;
            this.f6129h[i11] = i9;
            this.f6128g[i11] = i10;
            i9 += d4.f6200b.o();
            i10 += this.f6130i[i11].h();
            Object[] objArr = this.f6131j;
            Object obj = c0268s.f6154b;
            objArr[i11] = obj;
            this.f6132k.put(obj, Integer.valueOf(i11));
            i11++;
        }
        this.f6126e = i9;
        this.f6127f = i10;
    }

    @Override // v0.AbstractC1352O
    public final int h() {
        return this.f6127f;
    }

    @Override // v0.AbstractC1352O
    public final int o() {
        return this.f6126e;
    }

    @Override // C0.AbstractC0006a
    public final int q(Object obj) {
        Integer num = (Integer) this.f6132k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // C0.AbstractC0006a
    public final int r(int i9) {
        return AbstractC1527v.d(this.f6128g, i9 + 1, false, false);
    }

    @Override // C0.AbstractC0006a
    public final int s(int i9) {
        return AbstractC1527v.d(this.f6129h, i9 + 1, false, false);
    }

    @Override // C0.AbstractC0006a
    public final Object t(int i9) {
        return this.f6131j[i9];
    }

    @Override // C0.AbstractC0006a
    public final int u(int i9) {
        return this.f6128g[i9];
    }

    @Override // C0.AbstractC0006a
    public final int v(int i9) {
        return this.f6129h[i9];
    }

    @Override // C0.AbstractC0006a
    public final AbstractC1352O y(int i9) {
        return this.f6130i[i9];
    }
}
