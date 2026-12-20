package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
class Z0 extends J<File> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f24503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24504h;

    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            Z0.this.b(c2502b3);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.e("getResource - success");
            Object objA = L0.a(Z0.this.f24504h, c2514d3.a());
            InterfaceC2532g3<T> interfaceC2532g3 = Z0.this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.onSuccess((T) objA);
            }
        }
    }

    public Z0(C2538h3 c2538h3, K k10, String str, InterfaceC2532g3<File> interfaceC2532g3, boolean z10) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f24504h = str;
        this.f24503g = z10;
        a(z10);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0;
        if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
            c2620w0 = new C2620w0(R1.a.f24253f);
        } else {
            c2620w0 = C2502b3.a.TIMEOUT.equals(c2502b3.a()) ? new C2620w0(R1.a.f24232P) : new C2620w0(R1.a.f24231O);
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        R1 r1D = d();
        if (r1D == null) {
            this.f23862a.a(C2606t1.a(this.f23863b.e(), true), this.f24503g ? a(C2555k2.c.ACCESS_TOKEN) : null, C2555k2.f().i().h().a().intValue(), new a());
            return;
        }
        InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
        if (interfaceC2532g3 != 0) {
            interfaceC2532g3.a(r1D);
        }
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
        R1.a aVar2 = R1.a.f24266s;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }
}
