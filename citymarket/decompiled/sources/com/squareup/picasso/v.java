package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes3.dex */
class v {

    /* renamed from: a, reason: collision with root package name */
    final HandlerThread f26006a;

    /* renamed from: b, reason: collision with root package name */
    final u7.a f26007b;

    /* renamed from: c, reason: collision with root package name */
    final Handler f26008c;

    /* renamed from: d, reason: collision with root package name */
    long f26009d;

    /* renamed from: e, reason: collision with root package name */
    long f26010e;

    /* renamed from: f, reason: collision with root package name */
    long f26011f;

    /* renamed from: g, reason: collision with root package name */
    long f26012g;

    /* renamed from: h, reason: collision with root package name */
    long f26013h;

    /* renamed from: i, reason: collision with root package name */
    long f26014i;

    /* renamed from: j, reason: collision with root package name */
    long f26015j;

    /* renamed from: k, reason: collision with root package name */
    long f26016k;

    /* renamed from: l, reason: collision with root package name */
    int f26017l;

    /* renamed from: m, reason: collision with root package name */
    int f26018m;

    /* renamed from: n, reason: collision with root package name */
    int f26019n;

    private static class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final v f26020a;

        /* renamed from: com.squareup.picasso.v$a$a, reason: collision with other inner class name */
        class RunnableC0185a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Message f26021a;

            RunnableC0185a(Message message) {
                this.f26021a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unhandled stats message." + this.f26021a.what);
            }
        }

        a(Looper looper, v vVar) {
            super(looper);
            this.f26020a = vVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                this.f26020a.j();
                return;
            }
            if (i10 == 1) {
                this.f26020a.k();
                return;
            }
            if (i10 == 2) {
                this.f26020a.h(message.arg1);
                return;
            }
            if (i10 == 3) {
                this.f26020a.i(message.arg1);
            } else if (i10 != 4) {
                p.f25915o.post(new RunnableC0185a(message));
            } else {
                this.f26020a.l((Long) message.obj);
            }
        }
    }

    v(u7.a aVar) {
        this.f26007b = aVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.f26006a = handlerThread;
        handlerThread.start();
        w.h(handlerThread.getLooper());
        this.f26008c = new a(handlerThread.getLooper(), this);
    }

    private static long g(int i10, long j10) {
        return j10 / i10;
    }

    private void m(Bitmap bitmap, int i10) {
        int i11 = w.i(bitmap);
        Handler handler = this.f26008c;
        handler.sendMessage(handler.obtainMessage(i10, i11, 0));
    }

    u7.c a() {
        return new u7.c(this.f26007b.maxSize(), this.f26007b.size(), this.f26009d, this.f26010e, this.f26011f, this.f26012g, this.f26013h, this.f26014i, this.f26015j, this.f26016k, this.f26017l, this.f26018m, this.f26019n, System.currentTimeMillis());
    }

    void b(Bitmap bitmap) {
        m(bitmap, 2);
    }

    void c(Bitmap bitmap) {
        m(bitmap, 3);
    }

    void d() {
        this.f26008c.sendEmptyMessage(0);
    }

    void e() {
        this.f26008c.sendEmptyMessage(1);
    }

    void f(long j10) {
        Handler handler = this.f26008c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j10)));
    }

    void h(long j10) {
        int i10 = this.f26018m + 1;
        this.f26018m = i10;
        long j11 = this.f26012g + j10;
        this.f26012g = j11;
        this.f26015j = g(i10, j11);
    }

    void i(long j10) {
        this.f26019n++;
        long j11 = this.f26013h + j10;
        this.f26013h = j11;
        this.f26016k = g(this.f26018m, j11);
    }

    void j() {
        this.f26009d++;
    }

    void k() {
        this.f26010e++;
    }

    void l(Long l10) {
        this.f26017l++;
        long longValue = this.f26011f + l10.longValue();
        this.f26011f = longValue;
        this.f26014i = g(this.f26017l, longValue);
    }
}
