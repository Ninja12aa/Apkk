package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
class T3<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f24321d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f24322e = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f24324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24325c = -1;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f24326a;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.T3$a$a, reason: collision with other inner class name */
        public class C0289a extends RunnableC2573n2 {
            public C0289a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                a aVar = a.this;
                b bVar = T3.this.f24324b;
                if (bVar != 0) {
                    bVar.a(aVar.f24326a);
                }
                T3.this.f24325c = -1L;
            }
        }

        public a(Object obj) {
            this.f24326a = obj;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            S3.b().a().execute(new C0289a());
        }
    }

    public interface b<T> {
        void a(T t10);
    }

    public T3(long j10, b<T> bVar) {
        this.f24323a = (j10 < 0 || j10 > f24322e) ? 10000L : j10;
        this.f24324b = bVar;
    }

    public boolean a(T t10) {
        if (this.f24325c != -1) {
            return false;
        }
        this.f24325c = System.currentTimeMillis() + this.f24323a;
        new Handler(Looper.getMainLooper()).postDelayed(new a(t10), this.f24323a);
        return true;
    }
}
