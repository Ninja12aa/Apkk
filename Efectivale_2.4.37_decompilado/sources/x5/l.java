package x5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15502b = AtomicIntegerFieldUpdater.newUpdater(l.class, "_handled");

    @NotNull
    private volatile /* synthetic */ int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f15503a;

    public l(Throwable th, boolean z6) {
        this.f15503a = th;
        this._handled = z6 ? 1 : 0;
    }

    public final boolean a() {
        return f15502b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return v.a(this) + '[' + this.f15503a + ']';
    }

    public /* synthetic */ l(Throwable th, boolean z6, int i6, s5.f fVar) {
        this(th, (i6 & 2) != 0 ? false : z6);
    }
}
