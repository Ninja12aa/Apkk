package androidx.core.util;

/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: c, reason: collision with root package name */
    private final Object f3001c;

    public g(int i10) {
        super(i10);
        this.f3001c = new Object();
    }

    @Override // androidx.core.util.f, androidx.core.util.e
    public boolean a(Object obj) {
        boolean a10;
        synchronized (this.f3001c) {
            a10 = super.a(obj);
        }
        return a10;
    }

    @Override // androidx.core.util.f, androidx.core.util.e
    public Object b() {
        Object b10;
        synchronized (this.f3001c) {
            b10 = super.b();
        }
        return b10;
    }
}
