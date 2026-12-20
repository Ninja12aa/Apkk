package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes3.dex */
class w7<T> {

    /* renamed from: d, reason: collision with root package name */
    private static final long f24728d = 10;

    /* renamed from: e, reason: collision with root package name */
    private static final long f24729e = 10000;

    /* renamed from: a, reason: collision with root package name */
    private final long f24730a;

    /* renamed from: b, reason: collision with root package name */
    private final b<T> f24731b;

    /* renamed from: c, reason: collision with root package name */
    private long f24732c = -1;

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f24733a;

        /* renamed from: com.medallia.digital.mobilesdk.w7$a$a, reason: collision with other inner class name */
        class C0174a extends t4 {
            C0174a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                if (w7.this.f24731b != null) {
                    w7.this.f24731b.a(a.this.f24733a);
                }
                w7.this.f24732c = -1L;
            }
        }

        a(Object obj) {
            this.f24733a = obj;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            v7.b().a().execute(new C0174a());
        }
    }

    protected interface b<T> {
        void a(T t10);
    }

    protected w7(long j10, b<T> bVar) {
        this.f24730a = (j10 < 0 || j10 > f24729e) ? 10000L : j10;
        this.f24731b = bVar;
    }

    protected boolean a(T t10) {
        if (this.f24732c != -1) {
            return false;
        }
        this.f24732c = System.currentTimeMillis() + this.f24730a;
        new Handler(Looper.getMainLooper()).postDelayed(new a(t10), this.f24730a);
        return true;
    }
}
