package p214n8;

import p230o8.f;

/* JADX INFO: loaded from: classes.dex */
public class e<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<TResult> f33671a = new f<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f<TResult> fVar = e.this.f33671a;
            synchronized (fVar.f33961a) {
                try {
                    if (!fVar.f33962b) {
                        fVar.f33962b = true;
                        fVar.f33963c = true;
                        fVar.f33961a.notifyAll();
                        fVar.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public e() {
    }

    public e(p214n8.a aVar) {
        new a();
        aVar.b();
    }

    public final void a(Exception exc) {
        f<TResult> fVar = this.f33671a;
        synchronized (fVar.f33961a) {
            try {
                if (!fVar.f33962b) {
                    fVar.f33962b = true;
                    fVar.f33965e = exc;
                    fVar.f33961a.notifyAll();
                    fVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(TResult tresult) {
        f<TResult> fVar = this.f33671a;
        synchronized (fVar.f33961a) {
            try {
                if (!fVar.f33962b) {
                    fVar.f33962b = true;
                    fVar.f33964d = tresult;
                    fVar.f33961a.notifyAll();
                    fVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
