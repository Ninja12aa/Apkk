package j$.util.concurrent;

/* loaded from: classes2.dex */
public final class g extends l {

    /* renamed from: e, reason: collision with root package name */
    public final l[] f10835e;

    public g(l[] lVarArr) {
        super(-1, null, null);
        this.f10835e = lVarArr;
    }

    @Override // j$.util.concurrent.l
    public final l a(Object obj, int i6) {
        l k6;
        Object obj2;
        l[] lVarArr = this.f10835e;
        loop0: while (true) {
            int length = lVarArr.length;
            if (length == 0 || (k6 = ConcurrentHashMap.k(lVarArr, (length - 1) & i6)) == null) {
                return null;
            }
            do {
                int i7 = k6.f10841a;
                if (i7 != i6 || ((obj2 = k6.f10842b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    if (i7 < 0) {
                        if (k6 instanceof g) {
                            lVarArr = ((g) k6).f10835e;
                        } else {
                            return k6.a(obj, i6);
                        }
                    } else {
                        k6 = k6.f10844d;
                    }
                }
            } while (k6 != null);
            return null;
        }
        return k6;
    }
}
