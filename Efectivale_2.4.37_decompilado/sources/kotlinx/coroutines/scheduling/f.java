package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import x5.h0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f extends h0 {

    /* renamed from: g, reason: collision with root package name */
    private final int f13484g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13485h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13486i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13487j;

    /* renamed from: k, reason: collision with root package name */
    private a f13488k = v0();

    public f(int i6, int i7, long j6, String str) {
        this.f13484g = i6;
        this.f13485h = i7;
        this.f13486i = j6;
        this.f13487j = str;
    }

    private final a v0() {
        return new a(this.f13484g, this.f13485h, this.f13486i, this.f13487j);
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        a.R(this.f13488k, runnable, null, false, 6, null);
    }

    public final void w0(Runnable runnable, TaskContext taskContext, boolean z6) {
        this.f13488k.B(runnable, taskContext, z6);
    }
}
