package p230o8;

import com.huawei.hmf.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import p214n8.b;
import p214n8.c;
import p214n8.d;

/* JADX INFO: loaded from: classes.dex */
public class f<TResult> extends Task<TResult> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f33963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TResult f33964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f33965e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33961a = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f33966f = new ArrayList();

    @Override // com.huawei.hmf.tasks.Task
    public final f a(d dVar) {
        f(new e(p214n8.f.f33673c.f33675b, dVar));
        return this;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final Exception b() {
        Exception exc;
        synchronized (this.f33961a) {
            exc = this.f33965e;
        }
        return exc;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final TResult c() {
        TResult tresult;
        synchronized (this.f33961a) {
            try {
                if (this.f33965e != null) {
                    throw new RuntimeException(this.f33965e);
                }
                tresult = this.f33964d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean d() {
        boolean z10;
        synchronized (this.f33961a) {
            z10 = this.f33962b;
        }
        return z10;
    }

    @Override // com.huawei.hmf.tasks.Task
    public final boolean e() {
        boolean z10;
        synchronized (this.f33961a) {
            try {
                z10 = this.f33962b && !this.f33963c && this.f33965e == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final void f(b bVar) {
        boolean zD;
        synchronized (this.f33961a) {
            try {
                zD = d();
                if (!zD) {
                    this.f33966f.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zD) {
            bVar.a(this);
        }
    }

    public final f g(c cVar) {
        f(new c(p214n8.f.f33673c.f33675b, cVar));
        return this;
    }

    public final void h() {
        synchronized (this.f33961a) {
            try {
                Iterator it = this.f33966f.iterator();
                while (it.hasNext()) {
                    try {
                        try {
                            ((b) it.next()).a(this);
                        } catch (RuntimeException e10) {
                            throw e10;
                        }
                    } catch (Exception e11) {
                        throw new RuntimeException(e11);
                    }
                }
                this.f33966f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
