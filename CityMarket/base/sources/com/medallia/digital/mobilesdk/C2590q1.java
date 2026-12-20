package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2590q1 extends D0<Boolean> {
    public C2590q1(M m10) {
        super(m10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(Boolean bool) {
        super.a(bool);
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > IsSessionSampledEventsCollector : ", bool.toString()));
    }

    @Override // com.medallia.digital.mobilesdk.L
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24352V;
    }
}
