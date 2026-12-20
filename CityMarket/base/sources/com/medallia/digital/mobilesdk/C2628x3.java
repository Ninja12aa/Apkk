package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2628x3 extends D0<Integer> {
    public C2628x3(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(Integer num) {
        super.a(num);
        Locale locale = Locale.US;
        J1.b("Collectors > SessionPercentageSampledEventsCollector : " + num);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24353W;
    }
}
