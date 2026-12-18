package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import x5.h0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class f extends h0 {

    /* renamed from: g, reason: collision with root package name */
    private final int f13481g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13482h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13483i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13484j;

    /* renamed from: k, reason: collision with root package name */
    private a f13485k = v0();

    public f(int i6, int i7, long j6, String str) {
        this.f13481g = i6;
        this.f13482h = i7;
        this.f13483i = j6;
        this.f13484j = str;
    }

    private final a v0() {
        return new a(this.f13481g, this.f13482h, this.f13483i, this.f13484j);
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        a.R(this.f13485k, runnable, null, false, 6, null);
    }

    public final void w0(Runnable runnable, TaskContext taskContext, boolean z6) {
        this.f13485k.B(runnable, taskContext, z6);
    }
}
