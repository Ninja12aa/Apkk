package com.onesignal;

import com.onesignal.w3;

/* loaded from: classes3.dex */
public class o2 implements w3.u {

    /* renamed from: a, reason: collision with root package name */
    private final l3 f25414a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f25415b;

    /* renamed from: c, reason: collision with root package name */
    private f2 f25416c;

    /* renamed from: d, reason: collision with root package name */
    private g2 f25417d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f25418e = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w3.a(w3.w.DEBUG, "Running complete from OSNotificationOpenedResult timeout runnable!");
            o2.this.c(false);
        }
    }

    public o2(f2 f2Var, g2 g2Var) {
        this.f25416c = f2Var;
        this.f25417d = g2Var;
        l3 b10 = l3.b();
        this.f25414a = b10;
        a aVar = new a();
        this.f25415b = aVar;
        b10.c(5000L, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z10) {
        w3.w wVar = w3.w.DEBUG;
        w3.g1(wVar, "OSNotificationOpenedResult complete called with opened: " + z10);
        this.f25414a.a(this.f25415b);
        if (this.f25418e) {
            w3.g1(wVar, "OSNotificationOpenedResult already completed");
            return;
        }
        this.f25418e = true;
        if (z10) {
            w3.A(this.f25416c.i());
        }
        w3.q1(this);
    }

    @Override // com.onesignal.w3.u
    public void a(w3.s sVar) {
        w3.g1(w3.w.DEBUG, "OSNotificationOpenedResult onEntryStateChange called with appEntryState: " + sVar);
        c(w3.s.APP_CLOSE.equals(sVar));
    }

    public g2 d() {
        return this.f25417d;
    }

    public f2 e() {
        return this.f25416c;
    }

    public String toString() {
        return "OSNotificationOpenedResult{notification=" + this.f25416c + ", action=" + this.f25417d + ", isComplete=" + this.f25418e + '}';
    }
}
