package C0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import v0.AbstractC1352O;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class s0 extends AbstractC0006a {

    /* renamed from: e, reason: collision with root package name */
    public final int f998e;

    /* renamed from: f, reason: collision with root package name */
    public final int f999f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f1000g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f1001h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC1352O[] f1002i;

    /* renamed from: j, reason: collision with root package name */
    public final Object[] f1003j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f1004k;

    public s0(AbstractC1352O[] abstractC1352OArr, Object[] objArr, S0.m0 m0Var) {
        super(m0Var);
        int length = abstractC1352OArr.length;
        this.f1002i = abstractC1352OArr;
        this.f1000g = new int[length];
        this.f1001h = new int[length];
        this.f1003j = objArr;
        this.f1004k = new HashMap();
        int length2 = abstractC1352OArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i9 < length2) {
            AbstractC1352O abstractC1352O = abstractC1352OArr[i9];
            this.f1002i[i12] = abstractC1352O;
            this.f1001h[i12] = i10;
            this.f1000g[i12] = i11;
            i10 += abstractC1352O.o();
            i11 += this.f1002i[i12].h();
            this.f1004k.put(objArr[i12], Integer.valueOf(i12));
            i9++;
            i12++;
        }
        this.f998e = i10;
        this.f999f = i11;
    }

    @Override // v0.AbstractC1352O
    public final int h() {
        return this.f999f;
    }

    @Override // v0.AbstractC1352O
    public final int o() {
        return this.f998e;
    }

    @Override // C0.AbstractC0006a
    public final int q(Object obj) {
        Integer num = (Integer) this.f1004k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // C0.AbstractC0006a
    public final int r(int i9) {
        return AbstractC1527v.d(this.f1000g, i9 + 1, false, false);
    }

    @Override // C0.AbstractC0006a
    public final int s(int i9) {
        return AbstractC1527v.d(this.f1001h, i9 + 1, false, false);
    }

    @Override // C0.AbstractC0006a
    public final Object t(int i9) {
        return this.f1003j[i9];
    }

    @Override // C0.AbstractC0006a
    public final int u(int i9) {
        return this.f1000g[i9];
    }

    @Override // C0.AbstractC0006a
    public final int v(int i9) {
        return this.f1001h[i9];
    }

    @Override // C0.AbstractC0006a
    public final AbstractC1352O y(int i9) {
        return this.f1002i[i9];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s0(ArrayList arrayList, S0.m0 m0Var) {
        this(r0, r1, m0Var);
        AbstractC1352O[] abstractC1352OArr = new AbstractC1352O[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        int i10 = 0;
        while (it.hasNext()) {
            abstractC1352OArr[i10] = ((d0) it.next()).b();
            i10++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i9] = ((d0) it2.next()).a();
            i9++;
        }
    }
}
