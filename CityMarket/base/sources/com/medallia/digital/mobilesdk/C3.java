package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class C3 extends J<Void> {

    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C3.this.b(c2502b3);
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.e("Submitted digital analytics successfully");
            InterfaceC2532g3<T> interfaceC2532g3 = C3.this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.onSuccess(null);
            }
        }
    }

    public C3(C2538h3 c2538h3, K k10, InterfaceC2532g3<Void> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0;
        if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
            c2620w0 = new C2620w0(R1.a.f24253f);
        } else {
            c2620w0 = C2502b3.a.TIMEOUT.equals(c2502b3.a()) ? new C2620w0(R1.a.f24229M) : new C2620w0(R1.a.f24229M);
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        J1.b("Submit Digital Analytics started");
        R1 r1D = d();
        if (r1D != null) {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.a(r1D);
                return;
            }
            return;
        }
        HashMap<String, String> mapB = this.f23863b.b();
        mapB.putAll(a(C2555k2.c.ACCESS_TOKEN));
        J1.b("Submitting digital analytics with body: " + this.f23863b.a().toString());
        this.f23862a.b(this.f23863b.e(), this.f23863b.c(), mapB, this.f23863b.a(), C2555k2.f().i().d().a().intValue(), new a());
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (C2518e1.c().a() == null) {
            R1.a aVar = R1.a.f24264q;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (!TextUtils.isEmpty(this.f23863b.e())) {
            return null;
        }
        R1.a aVar2 = R1.a.f24230N;
        J1.c(aVar2.toString());
        return new R1(aVar2);
    }
}
