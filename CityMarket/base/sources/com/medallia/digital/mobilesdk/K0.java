package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
class K0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f23913b = 90;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<G0> f23914a = new LinkedList();

    public class a implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ G0 f23915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f23916b;

        public a(G0 g10, b bVar) {
            this.f23915a = g10;
            this.f23916b = bVar;
        }

        private void a(G0 g10) {
            K0.this.f23914a.remove(g10);
            if (K0.this.f23914a.isEmpty()) {
                K0.this.a(null, this.f23916b);
                this.f23916b.onSuccess();
            } else {
                K0 k10 = K0.this;
                k10.a((G0) k10.f23914a.poll(), this.f23916b);
            }
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J1.c("Stored feedback failed to submit. Feedback UUID: " + this.f23915a.b());
            a(this.f23915a);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            J1.b("Stored feedback was submitted successfully. Feedback UUID: " + this.f23915a.b());
            J0.f23869a.a(str, this.f23915a.b(), this.f23915a.getFormId(), this.f23915a.c(), this.f23915a.a());
            a(this.f23915a);
        }
    }

    public interface b {
        void a();

        void onSuccess();
    }

    public void a() {
        C2537h2.d().c();
    }

    public void a(G0 g10, b bVar) {
        if (g10 == null) {
            return;
        }
        C2541i0.a().a(g10);
        g10.f();
        C2555k2.f().a(g10, new a(g10, bVar));
    }

    public void a(b bVar) {
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.Feedback;
        ArrayList<? extends A> arrayListC = c2541i0A.c(aVar, new Object[0]);
        if (arrayListC == null || arrayListC.isEmpty()) {
            C2561l2.c().a();
            return;
        }
        AnalyticsBridge.getInstance().reportFeedbackRetryMechanismEvent(arrayListC.size());
        this.f23914a.addAll(arrayListC);
        a(this.f23914a.poll(), bVar);
        C2541i0.a().a(aVar, Long.valueOf(System.currentTimeMillis() - 7776000000L));
    }
}
