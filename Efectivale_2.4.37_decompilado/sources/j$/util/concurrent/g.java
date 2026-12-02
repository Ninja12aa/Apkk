package j$.util.concurrent;

/* loaded from: classes2.dex */
public final class g extends l {

    /* renamed from: e, reason: collision with root package name */
    public final l[] f12399e;

    public g(l[] lVarArr) {
        super(-1, null, null);
        this.f12399e = lVarArr;
    }

    @Override // j$.util.concurrent.l
    public final l a(int i6, Object obj) {
        l k6;
        Object obj2;
        l[] lVarArr = this.f12399e;
        loop0: while (true) {
            int length = lVarArr.length;
            if (length == 0 || (k6 = ConcurrentHashMap.k(lVarArr, (length - 1) & i6)) == null) {
                return null;
            }
            do {
                int i7 = k6.f12406a;
                if (i7 != i6 || ((obj2 = k6.f12407b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    if (i7 < 0) {
                        if (k6 instanceof g) {
                            lVarArr = ((g) k6).f12399e;
                        } else {
                            return k6.a(i6, obj);
                        }
                    } else {
                        k6 = k6.f12409d;
                    }
                }
            } while (k6 != null);
            return null;
        }
        return k6;
    }
}
