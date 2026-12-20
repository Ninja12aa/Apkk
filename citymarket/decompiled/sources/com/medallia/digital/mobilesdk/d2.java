package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes3.dex */
class d2 {

    /* renamed from: b, reason: collision with root package name */
    private static final int f23200b = 90;

    /* renamed from: a, reason: collision with root package name */
    private final Queue<a2> f23201a = new LinkedList();

    class a implements m6<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ a2 f23202a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f23203b;

        a(a2 a2Var, b bVar) {
            this.f23202a = a2Var;
            this.f23203b = bVar;
        }

        private void a(a2 a2Var) {
            d2.this.f23201a.remove(a2Var);
            if (d2.this.f23201a.isEmpty()) {
                d2.this.a(null, this.f23203b);
                this.f23203b.onSuccess();
            } else {
                d2 d2Var = d2.this;
                d2Var.a((a2) d2Var.f23201a.poll(), this.f23203b);
            }
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c("Stored feedback failed to submit. Feedback UUID: " + this.f23202a.b());
            a(this.f23202a);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r22) {
            z3.b("Stored feedback was submitted successfully. Feedback UUID: " + this.f23202a.b());
            a(this.f23202a);
        }
    }

    interface b {
        void a();

        void onSuccess();
    }

    d2() {
    }

    protected void a() {
        n4.d().c();
    }

    protected void a(a2 a2Var, b bVar) {
        if (a2Var == null) {
            return;
        }
        e1.a().a(a2Var);
        a2Var.f();
        q4.h().a(a2Var, new a(a2Var, bVar));
    }

    protected void a(b bVar) {
        e1 a10 = e1.a();
        a0.a aVar = a0.a.Feedback;
        ArrayList<? extends a0> c10 = a10.c(aVar, new Object[0]);
        if (c10 == null || c10.isEmpty()) {
            return;
        }
        AnalyticsBridge.getInstance().reportFeedbackRetryMechanismEvent(c10.size());
        this.f23201a.addAll(c10);
        a(this.f23201a.poll(), bVar);
        e1.a().a(aVar, Long.valueOf(System.currentTimeMillis() - 7776000000L));
    }
}
