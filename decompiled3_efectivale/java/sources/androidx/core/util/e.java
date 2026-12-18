package androidx.core.util;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: c, reason: collision with root package name */
    private final Object f2896c;

    public e(int i6) {
        super(i6);
        this.f2896c = new Object();
    }

    @Override // androidx.core.util.d, androidx.core.util.Pools$Pool
    public boolean a(Object obj) {
        boolean a7;
        synchronized (this.f2896c) {
            a7 = super.a(obj);
        }
        return a7;
    }

    @Override // androidx.core.util.d, androidx.core.util.Pools$Pool
    public Object b() {
        Object b7;
        synchronized (this.f2896c) {
            b7 = super.b();
        }
        return b7;
    }
}
