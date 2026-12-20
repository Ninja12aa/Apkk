package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class E3 extends J<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2617v2 f23493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2607t2 f23494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2622w2 f23495i;

    public class a implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f23496a;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.E3$a$a, reason: collision with other inner class name */
        public class C0284a implements InterfaceC2532g3<String> {

            /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.E3$a$a$a, reason: collision with other inner class name */
            public class C0285a implements InterfaceC2532g3<String> {
                public C0285a() {
                }

                @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
                public void a(R1 r10) {
                    E3.this.f23865d.a(r10);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(String str) {
                    E3.this.e();
                    AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                    E3 e10 = E3.this;
                    analyticsBridge.reportMediaCaptureSubmitEvent(e10.f23495i, AnalyticsBridge.b.success, null, e10.f23494h.b());
                    E3.this.f23865d.onSuccess((T) str);
                }
            }

            public C0284a() {
            }

            @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
            public void a(R1 r10) {
                E3.this.f23865d.a(r10);
            }

            @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(String str) {
                E3.this.b(new C0285a());
            }
        }

        public a(boolean z10) {
            this.f23496a = z10;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            E3.this.f23865d.a(r10);
            E3 e10 = E3.this;
            e10.a(e10.f23495i, this.f23496a);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            try {
                E3.this.f23493g = new C2617v2(new JSONObject(str));
                E3.this.c(new C0284a());
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public class b implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f23500a;

        public b(InterfaceC2532g3 interfaceC2532g3) {
            this.f23500a = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            this.f23500a.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.f23500a.onSuccess(str);
        }
    }

    public class c implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f23502a;

        public c(InterfaceC2532g3 interfaceC2532g3) {
            this.f23502a = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            this.f23502a.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.f23502a.onSuccess(str);
        }
    }

    public class d implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2532g3 f23504a;

        public d(InterfaceC2532g3 interfaceC2532g3) {
            this.f23504a = interfaceC2532g3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            this.f23504a.a(r10);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            this.f23504a.onSuccess(str);
        }
    }

    public E3(C2622w2 c2622w2, C2607t2 c2607t2, C2538h3 c2538h3, K k10, InterfaceC2532g3<String> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f23495i = c2622w2;
        this.f23494h = c2607t2;
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C2622w2 c2622w2, boolean z10) {
        if (z10) {
            AnalyticsBridge.getInstance().reportMediaCaptureSubmitEvent(c2622w2, AnalyticsBridge.b.pending, null, this.f23494h.b());
        } else {
            AnalyticsBridge.getInstance().reportMediaCaptureSubmitEvent(c2622w2, AnalyticsBridge.b.failure, null, this.f23494h.b());
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        return new C2620w0(R1.a.f24239W);
    }

    public void a(InterfaceC2532g3<String> interfaceC2532g3) {
        J1.b("LivingLens getMediaPresignedUrl URL was called");
        new C2494a1(this.f23862a, new K(this.f23863b.e(), null, this.f23863b.c(), null), new b(interfaceC2532g3)).c();
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        R1 r1D = d();
        if (r1D != null) {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.a(r1D);
                return;
            }
            return;
        }
        boolean zF = f();
        if (r4.b()) {
            a(new a(zF));
        } else {
            this.f23865d.a(new C2620w0(R1.a.f24241Y));
        }
    }

    public void b(InterfaceC2532g3<String> interfaceC2532g3) {
        J1.b("LivingLens processMedia was called");
        new T2(this.f23862a, new K(), this.f23495i, this.f23494h, this.f23493g, new d(interfaceC2532g3)).c();
    }

    public void c(InterfaceC2532g3<String> interfaceC2532g3) {
        J1.b("LivingLens uploadMediaCapture was called");
        new C2551j4(this.f23862a, new K(), new c(interfaceC2532g3), this.f23493g, this.f23495i).c();
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (TextUtils.isEmpty(this.f23863b.e())) {
            R1.a aVar = R1.a.f24240X;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (this.f23495i != null) {
            return null;
        }
        R1.a aVar2 = R1.a.f24238V;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }

    public void e() {
        if (this.f23495i == null) {
            return;
        }
        J1.b("LivingLens Media Feedback Delete from DB? " + C2541i0.a().a(this.f23495i) + " " + this.f23495i.d());
        boolean zDelete = new File(this.f23495i.e()).delete();
        StringBuilder sb2 = new StringBuilder("LivingLens Media File deleted? ");
        sb2.append(zDelete);
        J1.b(sb2.toString());
    }

    public boolean f() {
        if (this.f23495i == null) {
            return false;
        }
        J1.b("LivingLens Media Feedback Saved in DB: " + this.f23495i.d());
        return C2541i0.a().c(this.f23495i);
    }
}
