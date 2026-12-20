package com.medallia.digital.mobilesdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
class T extends J<W> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f24310g;

    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            J1.b("Fetch uuid failed fetching remote configuration");
            T.this.f();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0026  */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            boolean zA;
            if (c2514d3.b() != null) {
                ConfigurationUUID configurationUUIDCreateUUID = ModelFactory.getInstance().createUUID(c2514d3.b());
                V.c().a(configurationUUIDCreateUUID);
                if (configurationUUIDCreateUUID != null) {
                    zA = C2515d4.a(C2515d4.a.CONFIGURATION_UUID, configurationUUIDCreateUUID.getUuid());
                } else {
                    zA = false;
                }
            } else {
                zA = false;
            }
            if (!zA) {
                J1.b("Fetch uuid success - Uuid changed generate remote configuration");
                T.this.f();
                return;
            }
            J1.b("Fetch uuid success - using offline configuration");
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2638z3.b().b(C2638z3.a.LOCAL_CONFIGURATION_TIMESTAMP, jCurrentTimeMillis);
            J1.b(E.z.j(jCurrentTimeMillis, "Local configuration timestamp was updated to: "));
            T.this.e();
        }
    }

    public interface b {
        K a();
    }

    public T(C2538h3 c2538h3, K k10, b bVar, InterfaceC2532g3<W> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f24310g = bVar;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        C2620w0 c2620w0;
        if (C2502b3.a.NO_CONNECTION.equals(c2502b3.a())) {
            c2620w0 = new C2620w0(R1.a.f24253f);
        } else {
            c2620w0 = C2502b3.a.TIMEOUT.equals(c2502b3.a()) ? new C2620w0(R1.a.f24268u) : new C2620w0(R1.a.f24267t);
        }
        J1.c(c2620w0.getMessage());
        return c2620w0;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        if (d() == null) {
            new C2521e4(this.f23862a, this.f23863b.e()).a(new a());
        } else {
            J1.b("Get config - Error trying to fetch offline configuration");
            e();
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (C2518e1.c().a() == null) {
            R1.a aVar = R1.a.f24264q;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (!TextUtils.isEmpty(C2518e1.c().a().c())) {
            return null;
        }
        R1.a aVar2 = R1.a.f24259l;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }

    public void e() {
        new B1().a(this.f23865d);
    }

    public void f() {
        b bVar = this.f24310g;
        if (bVar != null) {
            this.f23863b = bVar.a();
        }
        new C2496a3(this.f23862a, this.f23863b.e(), this.f23863b.c(), a(C2555k2.c.ACCESS_TOKEN)).a((InterfaceC2532g3<W>) this.f23865d);
    }
}
