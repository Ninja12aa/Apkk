package Q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Q7.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0242v {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5615b = AtomicIntegerFieldUpdater.newUpdater(C0242v.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f5616a;

    public C0242v(Throwable th, boolean z8) {
        this.f5616a = th;
        this._handled$volatile = z8 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f5616a + ']';
    }
}
