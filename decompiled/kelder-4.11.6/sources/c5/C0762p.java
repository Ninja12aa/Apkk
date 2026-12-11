package c5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: c5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0762p {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6630b = AtomicIntegerFieldUpdater.newUpdater(C0762p.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f6631a;

    public C0762p(Throwable th, boolean z2) {
        this.f6631a = th;
        this._handled$volatile = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f6631a + ']';
    }
}
