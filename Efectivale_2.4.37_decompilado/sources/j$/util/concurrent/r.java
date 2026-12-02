package j$.util.concurrent;

/* loaded from: classes2.dex */
public final class r extends l {

    /* renamed from: e, reason: collision with root package name */
    public r f12427e;

    /* renamed from: f, reason: collision with root package name */
    public r f12428f;

    /* renamed from: g, reason: collision with root package name */
    public r f12429g;

    /* renamed from: h, reason: collision with root package name */
    public r f12430h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12431i;

    public r(int i6, Object obj, Object obj2, l lVar, r rVar) {
        super(i6, obj, obj2, lVar);
        this.f12427e = rVar;
    }

    @Override // j$.util.concurrent.l
    public final l a(int i6, Object obj) {
        return b(i6, obj, null);
    }

    public final r b(int i6, Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        r rVar = this;
        do {
            r rVar2 = rVar.f12428f;
            r rVar3 = rVar.f12429g;
            int i7 = rVar.f12406a;
            if (i7 <= i6) {
                if (i7 >= i6) {
                    Object obj2 = rVar.f12407b;
                    if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                        return rVar;
                    }
                    if (rVar2 != null) {
                        if (rVar3 != null) {
                            if (cls != null || (cls = ConcurrentHashMap.c(obj)) != null) {
                                int i8 = ConcurrentHashMap.f12372g;
                                int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj2);
                                if (compareTo != 0) {
                                    if (compareTo >= 0) {
                                        rVar2 = rVar3;
                                    }
                                }
                            }
                            r b7 = rVar3.b(i6, obj, cls);
                            if (b7 != null) {
                                return b7;
                            }
                        }
                    }
                }
                rVar = rVar3;
            }
            rVar = rVar2;
        } while (rVar != null);
        return null;
    }
}
