package com.medallia.digital.mobilesdk;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2494a1 extends J<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24514g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a1$a */
    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2494a1.this.b(c2502b3);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.e("LivingLens GetUrlMediaClient - success");
            C2494a1.this.f23865d.onSuccess((T) c2514d3.b());
        }
    }

    public C2494a1(C2538h3 c2538h3, K k10, InterfaceC2532g3<String> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f24514g = k10.e();
        a(false);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        return new C2620w0(R1.a.f24234R);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        R1 r1D = d();
        if (r1D == null) {
            this.f23862a.a(this.f24514g, this.f23863b.c(), null, C2555k2.f().i().f().a().intValue(), new a());
            return;
        }
        InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
        if (interfaceC2532g3 != 0) {
            interfaceC2532g3.a(r1D);
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (!TextUtils.isEmpty(this.f24514g)) {
            return null;
        }
        R1.a aVar = R1.a.f24234R;
        J1.c(aVar.toString());
        return new C2620w0(aVar);
    }
}
