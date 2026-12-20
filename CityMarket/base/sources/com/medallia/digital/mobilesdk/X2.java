package com.medallia.digital.mobilesdk;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class X2 extends J<Y2> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f24465g = "CUUID file does not exist";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f24466h = 403;

    public class a implements C2538h3.a {
        public a() {
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            StringBuilder sb2 = new StringBuilder("Fetch cUuid failed ");
            sb2.append(c2502b3 != null ? c2502b3.a() : "");
            J1.b(sb2.toString());
            if (c2502b3 == null || c2502b3.b() != 403) {
                X2.this.c(null);
            } else if (X2.this.d(X2.f24465g)) {
                J1.b("should validate rules - calling rules validation");
                X2.this.c(X2.f24465g);
            } else {
                J1.b("should not validate rules - using local rules");
                X2.this.f23865d.onSuccess((T) new Y2());
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.b("Fetch cUuid finish successfully");
            if (c2514d3 == null || c2514d3.b() == null) {
                J1.b("CUuid fetch response is null");
                X2.this.c(null);
                return;
            }
            String cUuid = ModelFactory.getInstance().getCUuid(c2514d3.b());
            if (X2.this.d(cUuid)) {
                J1.b("should validate rules - calling rules validation");
                X2.this.c(cUuid);
            } else {
                J1.b("should not validate rules - using local rules");
                X2.this.f23865d.onSuccess((T) new Y2());
            }
        }
    }

    public class b implements C2538h3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24468a;

        public class a implements C2538h3.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Y2 f24470a;

            public a(Y2 y10) {
                this.f24470a = y10;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.medallia.digital.mobilesdk.C2538h3.a
            public void a(C2502b3 c2502b3) {
                StringBuilder sb2 = new StringBuilder("Fetch cUuid failed ");
                sb2.append(c2502b3 != null ? c2502b3.a() : "");
                J1.b(sb2.toString());
                if (c2502b3 != null && c2502b3.b() == 403) {
                    this.f24470a.a(X2.f24465g);
                }
                X2.this.f23865d.onSuccess((T) this.f24470a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.medallia.digital.mobilesdk.C2538h3.a
            public void a(C2514d3 c2514d3) {
                if (c2514d3 == null || c2514d3.b() == null) {
                    J1.b("CUuid fetch response is null");
                } else {
                    String cUuid = ModelFactory.getInstance().getCUuid(c2514d3.b());
                    J1.b("CUuid fetched successfully");
                    this.f24470a.a(cUuid);
                }
                X2.this.f23865d.onSuccess((T) this.f24470a);
            }
        }

        public b(String str) {
            this.f24468a = str;
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            if (c2502b3 != null && c2502b3.a() != null) {
                J1.c("QuarantineValidationClient error " + c2502b3.a().name());
            }
            X2 x10 = X2.this;
            x10.f23865d.a(x10.a(c2502b3));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.b("QuarantineValidationClient success");
            if (c2514d3 != null) {
                Y2 y2CreateQuarantineValidation = ModelFactory.getInstance().createQuarantineValidation(c2514d3.b());
                y2CreateQuarantineValidation.a(true);
                String str = this.f24468a;
                if (str == null) {
                    C2515d4.c(C2515d4.a.C_UUID, y2CreateQuarantineValidation.b());
                    X2.this.a(new a(y2CreateQuarantineValidation));
                } else {
                    y2CreateQuarantineValidation.a(str);
                    X2.this.f23865d.onSuccess((T) y2CreateQuarantineValidation);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X2(C2538h3 c2538h3, K k10, InterfaceC2532g3<Y2> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f23863b = k10;
        this.f23865d = interfaceC2532g3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C2538h3.a aVar) {
        String strC = C2515d4.c(C2515d4.a.C_UUID);
        if (strC != null && !strC.isEmpty()) {
            new C2521e4(this.f23862a, strC).a(aVar);
        } else {
            J1.c(R1.a.f24248c0.c());
            aVar.a((C2502b3) null);
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0 = new C2620w0(R1.a.f24242Z);
        if (c2502b3 != null) {
            if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
                c2620w0 = new C2620w0(R1.a.f24250d0);
            } else if (C2502b3.a.TIMEOUT.equals(c2502b3.a())) {
                c2620w0 = new C2620w0(R1.a.f24246b0);
            }
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        R1 r1D = d();
        if (r1D != null) {
            J1.b("Quarantine Validation - validation Error");
            this.f23865d.a(r1D);
            return;
        }
        C2515d4.a aVar = C2515d4.a.C_UUID;
        if (C2515d4.b(aVar) != null || C2515d4.c(aVar) != null) {
            a(new a());
        } else {
            J1.b("CUuid and CUuid Url are both null - Probably first quarantine validation");
            c(null);
        }
    }

    public boolean b(String str) {
        boolean zA = C2515d4.a(C2515d4.a.C_UUID, str);
        J1.b("cUuids are equals: " + zA);
        return !zA;
    }

    public void c(String str) {
        String strE = this.f23863b.e();
        if (strE != null && !strE.isEmpty()) {
            this.f23862a.b(strE, null, a(C2555k2.c.ACCESS_TOKEN), this.f23863b.a(), C2555k2.f().i().g().a().intValue(), new b(str));
            return;
        }
        R1.a aVar = R1.a.f24244a0;
        J1.c(aVar.toString());
        this.f23865d.a(new C2620w0(aVar));
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (C2518e1.c().a() == null) {
            R1.a aVar = R1.a.f24264q;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (r4.b()) {
            return null;
        }
        R1.a aVar2 = R1.a.f24250d0;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }

    public boolean d(String str) {
        Long l9;
        if (e()) {
            J1.e("Should validate quarantine - OCQ UUID changed");
            return true;
        }
        if (b(str)) {
            J1.e("Should validate quarantine - CUuid changed");
            return true;
        }
        C2541i0 c2541i0A = C2541i0.a();
        A.a aVar = A.a.QuarantineRule;
        ArrayList<? extends A> arrayListC = c2541i0A.c(aVar, new Object[0]);
        if (arrayListC == null || arrayListC.isEmpty()) {
            J1.e("Should validate quarantine - DB rules are not valid");
            return true;
        }
        Z2 z10 = (Z2) C2541i0.a().b(aVar, W2.c.ASC_EXPIRATION);
        if (z10 == null || (l9 = z10.f24508b) == null || l9.longValue() == 0 || z10.f24508b.longValue() >= System.currentTimeMillis()) {
            return false;
        }
        J1.e("Should validate quarantine - DB rules expired: " + z10.f24508b);
        return true;
    }

    public boolean e() {
        if (V.c() == null || V.c().b() == null) {
            J1.b("can't get OcqUuid value");
            return true;
        }
        boolean zA = C2515d4.a(C2515d4.a.OCQ_UUID, V.c().b().getOcqUuid());
        J1.b("OcqUuids are equals: " + zA);
        return !zA;
    }
}
