package ia;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes3.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f29451b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f29452a;

    public x(Throwable th, boolean z10) {
        this.f29452a = th;
        this._handled = z10 ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return f29451b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return l0.a(this) + '[' + this.f29452a + ']';
    }

    public /* synthetic */ x(Throwable th, boolean z10, int i10, aa.g gVar) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
