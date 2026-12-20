package com.onesignal;

import com.onesignal.w3;

/* loaded from: classes3.dex */
public class p2 {

    /* renamed from: a, reason: collision with root package name */
    private final h2 f25434a;

    /* renamed from: b, reason: collision with root package name */
    private final l3 f25435b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f25436c;

    /* renamed from: d, reason: collision with root package name */
    private final f2 f25437d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f25438e = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.a(w3.w.DEBUG, "Running complete from OSNotificationReceivedEvent timeout runnable!");
            p2 p2Var = p2.this;
            p2Var.b(p2Var.c());
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f2 f25440a;

        b(f2 f2Var) {
            this.f25440a = f2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            p2.this.e(this.f25440a);
        }
    }

    p2(h2 h2Var, f2 f2Var) {
        this.f25437d = f2Var;
        this.f25434a = h2Var;
        l3 b10 = l3.b();
        this.f25435b = b10;
        a aVar = new a();
        this.f25436c = aVar;
        b10.c(25000L, aVar);
    }

    static boolean d() {
        return OSUtils.H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(f2 f2Var) {
        this.f25434a.f(this.f25437d.c(), f2Var != null ? f2Var.c() : null);
    }

    public synchronized void b(f2 f2Var) {
        this.f25435b.a(this.f25436c);
        if (this.f25438e) {
            w3.g1(w3.w.DEBUG, "OSNotificationReceivedEvent already completed");
            return;
        }
        this.f25438e = true;
        if (d()) {
            new Thread(new b(f2Var), "OS_COMPLETE_NOTIFICATION").start();
        } else {
            e(f2Var);
        }
    }

    public f2 c() {
        return this.f25437d;
    }

    public String toString() {
        return "OSNotificationReceivedEvent{isComplete=" + this.f25438e + ", notification=" + this.f25437d + '}';
    }
}
