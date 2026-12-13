package Q7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Q7.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0235n extends C0242v {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5585c = AtomicIntegerFieldUpdater.newUpdater(C0235n.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0235n(C0234m c0234m, Throwable th, boolean z8) {
        super(th, z8);
        if (th == null) {
            th = new CancellationException("Continuation " + c0234m + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
