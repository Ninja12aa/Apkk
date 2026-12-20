package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c6;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.h6;
import com.medallia.digital.mobilesdk.i8;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q4;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d6 extends k0<e6> {

    /* renamed from: g, reason: collision with root package name */
    public static final String f23252g = "CUUID file does not exist";

    /* renamed from: h, reason: collision with root package name */
    public static final int f23253h = 403;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            d6 d6Var;
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Fetch cUuid failed ");
            sb2.append(h6Var != null ? h6Var.a() : "");
            z3.b(sb2.toString());
            if (h6Var == null || h6Var.b() != 403) {
                d6Var = d6.this;
                str = null;
            } else {
                d6 d6Var2 = d6.this;
                str = d6.f23252g;
                if (!d6Var2.d(d6.f23252g)) {
                    z3.b("should not validate rules - using local rules");
                    d6.this.f23754d.a((m6<T>) new e6());
                    return;
                } else {
                    z3.b("should validate rules - calling rules validation");
                    d6Var = d6.this;
                }
            }
            d6Var.c(str);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.b("Fetch cUuid finish successfully");
            if (j6Var == null || j6Var.b() == null) {
                z3.b("CUuid fetch response is null");
                d6.this.c(null);
                return;
            }
            String cUuid = ModelFactory.getInstance().getCUuid(j6Var.b());
            if (d6.this.d(cUuid)) {
                z3.b("should validate rules - calling rules validation");
                d6.this.c(cUuid);
            } else {
                z3.b("should not validate rules - using local rules");
                d6.this.f23754d.a((m6<T>) new e6());
            }
        }
    }

    class b implements n6.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23255a;

        class a implements n6.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ e6 f23257a;

            a(e6 e6Var) {
                this.f23257a = e6Var;
            }

            @Override // com.medallia.digital.mobilesdk.n6.a
            public void a(h6 h6Var) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Fetch cUuid failed ");
                sb2.append(h6Var != null ? h6Var.a() : "");
                z3.b(sb2.toString());
                if (h6Var != null && h6Var.b() == 403) {
                    this.f23257a.a(d6.f23252g);
                }
                d6.this.f23754d.a((m6<T>) this.f23257a);
            }

            @Override // com.medallia.digital.mobilesdk.n6.a
            public void a(j6 j6Var) {
                if (j6Var == null || j6Var.b() == null) {
                    z3.b("CUuid fetch response is null");
                } else {
                    String cUuid = ModelFactory.getInstance().getCUuid(j6Var.b());
                    z3.b("CUuid fetched successfully");
                    this.f23257a.a(cUuid);
                }
                d6.this.f23754d.a((m6<T>) this.f23257a);
            }
        }

        b(String str) {
            this.f23255a = str;
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            if (h6Var != null && h6Var.a() != null) {
                z3.c("QuarantineValidationClient error " + h6Var.a().name());
            }
            d6 d6Var = d6.this;
            d6Var.f23754d.a(d6Var.a(h6Var));
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.b("QuarantineValidationClient success");
            if (j6Var != null) {
                e6 createQuarantineValidation = ModelFactory.getInstance().createQuarantineValidation(j6Var.b());
                createQuarantineValidation.a(true);
                String str = this.f23255a;
                if (str == null) {
                    i8.c(i8.b.C_UUID, createQuarantineValidation.b());
                    d6.this.a(new a(createQuarantineValidation));
                } else {
                    createQuarantineValidation.a(str);
                    d6.this.f23754d.a((m6<T>) createQuarantineValidation);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    d6(n6 n6Var, l0 l0Var, m6<e6> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f23752b = l0Var;
        this.f23754d = m6Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        q1 q1Var = new q1(f4.a.f23379a0);
        if (h6Var != null) {
            if (h6.a.NO_CONNECTION.equals(h6Var.a())) {
                q1Var = new q1(f4.a.f23385e0);
            } else if (h6.a.TIMEOUT.equals(h6Var.a())) {
                q1Var = new q1(f4.a.f23381c0);
            }
        }
        z3.c(q1Var.getMessage());
        return q1Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        f4 d10 = d();
        if (d10 != null) {
            z3.b("Quarantine Validation - validation Error");
            this.f23754d.a(d10);
            return;
        }
        i8.b bVar = i8.b.C_UUID;
        if (i8.b(bVar) != null || i8.c(bVar) != null) {
            a(new a());
        } else {
            z3.b("CUuid and CUuid Url are both null - Probably first quarantine validation");
            c(null);
        }
    }

    void c(String str) {
        String e10 = this.f23752b.e();
        if (e10 != null && !e10.isEmpty()) {
            this.f23751a.b(e10, null, a(q4.c.ACCESS_TOKEN), this.f23752b.a(), q4.h().k().f().a().intValue(), new b(str));
            return;
        }
        f4.a aVar = f4.a.f23380b0;
        z3.c(aVar.toString());
        this.f23754d.a((f4) new q1(aVar));
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (u2.c().a() == null) {
            f4.a aVar = f4.a.f23401t;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (u8.b()) {
            return null;
        }
        f4.a aVar2 = f4.a.f23385e0;
        z3.c(aVar2.toString());
        return new q1(aVar2);
    }

    boolean e() {
        if (t0.c() == null || t0.c().b() == null) {
            z3.b("can't get OcqUuid value");
            return true;
        }
        boolean a10 = i8.a(i8.b.OCQ_UUID, t0.c().b().getOcqUuid());
        z3.b("OcqUuids are equals: " + a10);
        return !a10;
    }

    boolean b(String str) {
        boolean a10 = i8.a(i8.b.C_UUID, str);
        z3.b("cUuids are equals: " + a10);
        return !a10;
    }

    boolean d(String str) {
        String str2;
        Long l10;
        if (e()) {
            str2 = "Should validate quarantine - OCQ UUID changed";
        } else if (b(str)) {
            str2 = "Should validate quarantine - CUuid changed";
        } else {
            e1 a10 = e1.a();
            a0.a aVar = a0.a.QuarantineRule;
            ArrayList<? extends a0> c10 = a10.c(aVar, new Object[0]);
            if (c10 == null || c10.isEmpty()) {
                str2 = "Should validate quarantine - DB rules are not valid";
            } else {
                f6 f6Var = (f6) e1.a().b(aVar, c6.d.ASC_EXPIRATION);
                if (f6Var == null || (l10 = f6Var.f23429b) == null || l10.longValue() == 0 || f6Var.f23429b.longValue() >= System.currentTimeMillis()) {
                    return false;
                }
                str2 = "Should validate quarantine - DB rules expired: " + f6Var.f23429b;
            }
        }
        z3.e(str2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n6.a aVar) {
        String c10 = i8.c(i8.b.C_UUID);
        if (c10 != null && !c10.isEmpty()) {
            new j8(this.f23751a, c10).a(aVar);
        } else {
            z3.c(f4.a.f23383d0.b());
            aVar.a((h6) null);
        }
    }
}
