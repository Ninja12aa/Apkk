package g3;

import java.lang.Thread;
import java.util.Objects;

/* renamed from: g3.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1381l0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final String f9635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1390o0 f9636b;

    public C1381l0(C1390o0 c1390o0, String str) {
        Objects.requireNonNull(c1390o0);
        this.f9636b = c1390o0;
        this.f9635a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        X x6 = ((C1396q0) this.f9636b.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9395X.b(th, this.f9635a);
    }
}
