package androidx.core.util;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
