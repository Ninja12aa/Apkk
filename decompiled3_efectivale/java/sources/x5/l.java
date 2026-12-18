package x5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class l {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15488b = AtomicIntegerFieldUpdater.newUpdater(l.class, "_handled");

    @NotNull
    private volatile /* synthetic */ int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f15489a;

    public l(Throwable th, boolean z6) {
        this.f15489a = th;
        this._handled = z6 ? 1 : 0;
    }

    public final boolean a() {
        return f15488b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return v.a(this) + '[' + this.f15489a + ']';
    }

    public /* synthetic */ l(Throwable th, boolean z6, int i6, s5.f fVar) {
        this(th, (i6 & 2) != 0 ? false : z6);
    }
}
