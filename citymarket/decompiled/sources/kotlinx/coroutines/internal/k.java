package kotlinx.coroutines.internal;

/* loaded from: classes3.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f30355a = new w("CONDITION_FALSE");

    /* renamed from: b, reason: collision with root package name */
    private static final Object f30356b = new w("LIST_EMPTY");

    public static final Object a() {
        return f30355a;
    }

    public static final l b(Object obj) {
        l lVar;
        t tVar = obj instanceof t ? (t) obj : null;
        return (tVar == null || (lVar = tVar.f30378a) == null) ? (l) obj : lVar;
    }
}
