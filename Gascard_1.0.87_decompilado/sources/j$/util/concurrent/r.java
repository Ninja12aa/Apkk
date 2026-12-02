package j$.util.concurrent;

/* loaded from: classes2.dex */
public final class r extends l {

    /* renamed from: e, reason: collision with root package name */
    public r f10862e;

    /* renamed from: f, reason: collision with root package name */
    public r f10863f;

    /* renamed from: g, reason: collision with root package name */
    public r f10864g;

    /* renamed from: h, reason: collision with root package name */
    public r f10865h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10866i;

    public r(int i6, Object obj, Object obj2, l lVar, r rVar) {
        super(i6, obj, obj2, lVar);
        this.f10862e = rVar;
    }

    @Override // j$.util.concurrent.l
    public final l a(Object obj, int i6) {
        return b(i6, obj, null);
    }

    public final r b(int i6, Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        r rVar = this;
        do {
            r rVar2 = rVar.f10863f;
            r rVar3 = rVar.f10864g;
            int i7 = rVar.f10841a;
            if (i7 <= i6) {
                if (i7 >= i6) {
                    Object obj2 = rVar.f10842b;
                    if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                        return rVar;
                    }
                    if (rVar2 != null) {
                        if (rVar3 != null) {
                            if (cls != null || (cls = ConcurrentHashMap.c(obj)) != null) {
                                int i8 = ConcurrentHashMap.f10811g;
                                int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj2);
                                if (compareTo != 0) {
                                    if (compareTo >= 0) {
                                        rVar2 = rVar3;
                                    }
                                }
                            }
                            r b6 = rVar3.b(i6, obj, cls);
                            if (b6 != null) {
                                return b6;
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
