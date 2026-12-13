package S0;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import v0.AbstractC1352O;
import v0.C1338A;
import v0.C1376s;
import v0.C1377t;
import v0.C1379v;
import v0.C1381x;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.C1488x;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class U extends AbstractC0262l {

    /* renamed from: F, reason: collision with root package name */
    public static final C1381x f5932F;

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f5933A;

    /* renamed from: B, reason: collision with root package name */
    public final i4.e f5934B;

    /* renamed from: C, reason: collision with root package name */
    public int f5935C;

    /* renamed from: D, reason: collision with root package name */
    public long[][] f5936D;

    /* renamed from: E, reason: collision with root package name */
    public F0.b f5937E;

    /* renamed from: x, reason: collision with root package name */
    public final AbstractC0251a[] f5938x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f5939y;

    /* renamed from: z, reason: collision with root package name */
    public final AbstractC1352O[] f5940z;

    static {
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        x4.i0 i0Var = x4.i0.f17552e;
        List list = Collections.EMPTY_LIST;
        x4.i0 i0Var2 = x4.i0.f17552e;
        G0.t tVar = new G0.t();
        f5932F = new C1381x("MergingMediaSource", new C1376s(uVar), null, new C1377t(tVar), C1338A.f16729B, C1379v.f17008a);
    }

    public U(AbstractC0251a... abstractC0251aArr) {
        i4.e eVar = new i4.e(19);
        this.f5938x = abstractC0251aArr;
        this.f5934B = eVar;
        this.f5933A = new ArrayList(Arrays.asList(abstractC0251aArr));
        this.f5935C = -1;
        this.f5939y = new ArrayList(abstractC0251aArr.length);
        for (int i9 = 0; i9 < abstractC0251aArr.length; i9++) {
            this.f5939y.add(new ArrayList());
        }
        this.f5940z = new AbstractC1352O[abstractC0251aArr.length];
        this.f5936D = new long[0][];
        new HashMap();
        AbstractC1484t.d(8, "expectedKeys");
        AbstractC1484t.d(2, "expectedValuesPerKey");
        new x4.f0(C1488x.b(8)).f17548f = new x4.e0();
    }

    @Override // S0.AbstractC0262l
    public final void A(Object obj, AbstractC0251a abstractC0251a, AbstractC1352O abstractC1352O) {
        Integer num = (Integer) obj;
        if (this.f5937E != null) {
            return;
        }
        if (this.f5935C == -1) {
            this.f5935C = abstractC1352O.h();
        } else if (abstractC1352O.h() != this.f5935C) {
            this.f5937E = new F0.b();
            return;
        }
        int length = this.f5936D.length;
        AbstractC1352O[] abstractC1352OArr = this.f5940z;
        if (length == 0) {
            this.f5936D = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f5935C, abstractC1352OArr.length);
        }
        ArrayList arrayList = this.f5933A;
        arrayList.remove(abstractC0251a);
        abstractC1352OArr[num.intValue()] = abstractC1352O;
        if (arrayList.isEmpty()) {
            o(abstractC1352OArr[0]);
        }
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        AbstractC0251a[] abstractC0251aArr = this.f5938x;
        int length = abstractC0251aArr.length;
        H[] hArr = new H[length];
        AbstractC1352O[] abstractC1352OArr = this.f5940z;
        int b9 = abstractC1352OArr[0].b(j9.f5898a);
        for (int i9 = 0; i9 < length; i9++) {
            J a2 = j9.a(abstractC1352OArr[i9].l(b9));
            hArr[i9] = abstractC0251aArr[i9].b(a2, eVar, j10 - this.f5936D[b9][i9]);
            ((List) this.f5939y.get(i9)).add(new T(a2, hArr[i9]));
        }
        return new S(this.f5934B, this.f5936D[b9], hArr);
    }

    @Override // S0.AbstractC0251a
    public final C1381x j() {
        AbstractC0251a[] abstractC0251aArr = this.f5938x;
        return abstractC0251aArr.length > 0 ? abstractC0251aArr[0].j() : f5932F;
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void l() {
        F0.b bVar = this.f5937E;
        if (bVar != null) {
            throw bVar;
        }
        super.l();
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        this.f6110w = b9;
        this.f6109v = AbstractC1527v.n(null);
        int i9 = 0;
        while (true) {
            AbstractC0251a[] abstractC0251aArr = this.f5938x;
            if (i9 >= abstractC0251aArr.length) {
                return;
            }
            B(Integer.valueOf(i9), abstractC0251aArr[i9]);
            i9++;
        }
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        S s5 = (S) h9;
        int i9 = 0;
        while (true) {
            AbstractC0251a[] abstractC0251aArr = this.f5938x;
            if (i9 >= abstractC0251aArr.length) {
                return;
            }
            List list = (List) this.f5939y.get(i9);
            boolean z8 = s5.f5921b[i9];
            H[] hArr = s5.f5920a;
            H h10 = z8 ? ((s0) hArr[i9]).f6159a : hArr[i9];
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    break;
                }
                if (((T) list.get(i10)).f5931b.equals(h10)) {
                    list.remove(i10);
                    break;
                }
                i10++;
            }
            abstractC0251aArr[i9].q(s5.f5921b[i9] ? ((s0) hArr[i9]).f6159a : hArr[i9]);
            i9++;
        }
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void t() {
        super.t();
        Arrays.fill(this.f5940z, (Object) null);
        this.f5935C = -1;
        this.f5937E = null;
        ArrayList arrayList = this.f5933A;
        arrayList.clear();
        Collections.addAll(arrayList, this.f5938x);
    }

    @Override // S0.AbstractC0251a
    public final void w(C1381x c1381x) {
        this.f5938x[0].w(c1381x);
    }

    @Override // S0.AbstractC0262l
    public final J x(Object obj, J j9) {
        ArrayList arrayList = this.f5939y;
        List list = (List) arrayList.get(((Integer) obj).intValue());
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (((T) list.get(i9)).f5930a.equals(j9)) {
                return ((T) ((List) arrayList.get(0)).get(i9)).f5930a;
            }
        }
        return null;
    }
}
