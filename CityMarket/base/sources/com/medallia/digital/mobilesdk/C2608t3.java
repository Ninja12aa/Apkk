package com.medallia.digital.mobilesdk;

import java.util.UUID;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2608t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f25321a = -1;

    public long a() {
        return this.f25321a;
    }

    public void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue() <= 0) {
            this.f25321a = C2527f4.b.f24736b;
        } else {
            this.f25321a = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue();
        }
    }

    public boolean a(long j10) {
        return j10 > this.f25321a;
    }

    public void b() {
        C2638z3 c2638z3B = C2638z3.b();
        C2638z3.a aVar = C2638z3.a.PREVIOUS_SESSION_ID;
        C2638z3 c2638z3B2 = C2638z3.b();
        C2638z3.a aVar2 = C2638z3.a.SESSION_ID;
        c2638z3B.b(aVar, c2638z3B2.a(aVar2, (String) null));
        C2638z3.b().b(aVar2, UUID.randomUUID().toString());
        C2638z3 c2638z3B3 = C2638z3.b();
        C2638z3.a aVar3 = C2638z3.a.SESSION_COUNTER;
        C2638z3.b().b(aVar3, c2638z3B3.a(aVar3, 0) + 1);
    }

    public void c() {
        CollectorsInfrastructure.getInstance().setSessionNumber(Integer.valueOf(C2638z3.b().a(C2638z3.a.SESSION_COUNTER, 0)));
        CollectorsInfrastructure.getInstance().setSessionId(C2638z3.b().a(C2638z3.a.SESSION_ID, (String) null));
    }
}
