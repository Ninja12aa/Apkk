package qb;

/* loaded from: classes3.dex */
public class j implements g {

    /* renamed from: a, reason: collision with root package name */
    private final ic.c f33117a;

    /* renamed from: b, reason: collision with root package name */
    private final ic.c f33118b;

    /* renamed from: c, reason: collision with root package name */
    private final int f33119c;

    public j(short s10, ic.c cVar, ic.c cVar2) {
        ic.c cVar3 = new ic.c();
        this.f33117a = cVar3;
        ic.c cVar4 = new ic.c();
        this.f33118b = cVar4;
        cVar3.b(cVar);
        if (cVar2 != null) {
            cVar4.b(cVar2);
        } else {
            cVar4.a();
        }
        this.f33119c = s10;
    }

    @Override // qb.g
    public int a(ic.c[] cVarArr, int i10, int i11) {
        int i12 = this.f33119c;
        int i13 = 0;
        if (i12 == 0) {
            if (i11 != 0 && cVarArr[i10].f29470c == this.f33117a.f29470c) {
                return i11 > 1 ? 1 : -1;
            }
            return 0;
        }
        if (i12 == 1) {
            if (i11 != 1 || cVarArr[i10].f29470c == this.f33117a.f29470c) {
                return i11 > 1 ? 1 : -1;
            }
            return 0;
        }
        if (i12 == 2) {
            if (i11 <= 0) {
                return -1;
            }
            while (i13 < i11) {
                if (cVarArr[i10 + i13].f29470c != this.f33117a.f29470c) {
                    return i13;
                }
                i13++;
            }
            return -1;
        }
        if (i12 == 3) {
            if (i11 == 0) {
                return 0;
            }
            while (i13 < i11) {
                if (cVarArr[i10 + i13].f29470c != this.f33117a.f29470c) {
                    return i13;
                }
                i13++;
            }
            return -1;
        }
        if (i12 == 4) {
            if (i11 == 0) {
                return 0;
            }
            String str = cVarArr[i10].f29470c;
            if (str == this.f33117a.f29470c || str == this.f33118b.f29470c) {
                return i11 > 1 ? 1 : -1;
            }
            return 0;
        }
        if (i12 != 5) {
            throw new RuntimeException("ImplementationMessages.VAL_CST");
        }
        if (i11 == 2) {
            if (cVarArr[i10].f29470c != this.f33117a.f29470c) {
                return 0;
            }
            return cVarArr[i10 + 1].f29470c != this.f33118b.f29470c ? 1 : -1;
        }
        if (i11 > 2) {
            return 2;
        }
        return i11;
    }
}
