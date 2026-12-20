package p055d7;

import V6.e;

/* JADX INFO: compiled from: PrimitiveConstructor.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class C<KeyT extends e, PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<KeyT> f26496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<PrimitiveT> f26497b;

    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public interface a<KeyT extends e, PrimitiveT> {
        PrimitiveT f(KeyT keyt);
    }

    private C(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.f26496a = cls;
        this.f26497b = cls2;
    }

    public /* synthetic */ C(Class cls, Class cls2, int i10) {
        this(cls, cls2);
    }

    public abstract PrimitiveT a(KeyT keyt);
}
