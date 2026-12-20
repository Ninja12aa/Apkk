package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;
import java.util.UUID;

/* loaded from: classes3.dex */
class x6 {

    /* renamed from: a, reason: collision with root package name */
    private long f24767a = -1;

    x6() {
    }

    protected long a() {
        return this.f24767a;
    }

    protected void b() {
        c7 b10 = c7.b();
        c7.a aVar = c7.a.PREVIOUS_SESSION_ID;
        c7 b11 = c7.b();
        c7.a aVar2 = c7.a.SESSION_ID;
        b10.b(aVar, b11.a(aVar2, (String) null));
        c7.b().b(aVar2, UUID.randomUUID().toString());
        c7 b12 = c7.b();
        c7.a aVar3 = c7.a.SESSION_COUNTER;
        c7.b().b(aVar3, b12.a(aVar3, 0) + 1);
    }

    void c() {
        CollectorsInfrastructure.getInstance().setSessionNumber(Integer.valueOf(c7.b().a(c7.a.SESSION_COUNTER, 0)));
        CollectorsInfrastructure.getInstance().setSessionId(c7.b().a(c7.a.SESSION_ID, (String) null));
    }

    protected void a(ConfigurationContract configurationContract) {
        this.f24767a = (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue() <= 0) ? 60000L : configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getSessionInactivityTime().longValue();
    }

    protected boolean a(long j10) {
        return j10 > this.f24767a;
    }
}
