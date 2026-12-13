package O0;

import android.os.Handler;
import java.io.Closeable;
import x4.n0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class m implements Runnable, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f4888a = AbstractC1527v.n(null);

    /* renamed from: b, reason: collision with root package name */
    public final long f4889b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4890c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f4891d;

    public m(n nVar, long j9) {
        this.f4891d = nVar;
        this.f4889b = j9;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f4890c = false;
        this.f4888a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f4891d;
        D0.k kVar = nVar.f4904t;
        kVar.q(kVar.k(4, nVar.f4908x, n0.f17576t, nVar.f4905u));
        this.f4888a.postDelayed(this, this.f4889b);
    }
}
