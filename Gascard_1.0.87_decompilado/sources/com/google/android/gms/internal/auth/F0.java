package com.google.android.gms.internal.auth;

import android.util.Base64;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 implements E0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0809p f6561a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0809p f6562b;

    static {
        R4.s sVar = new R4.s(AbstractC0808o.a(), true, true);
        Double valueOf = Double.valueOf(0.0d);
        new C0809p(sVar, "getTokenRefactor__account_data_service_sample_percentage", valueOf, 2);
        sVar.i("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        sVar.h("getTokenRefactor__account_manager_timeout_seconds", 20L);
        sVar.h("getTokenRefactor__android_id_shift", 0L);
        try {
            f6561a = new C0809p(sVar, "getTokenRefactor__blocked_packages", z0.j(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), 3);
            sVar.i("getTokenRefactor__chimera_get_token_evolved", true);
            sVar.h("getTokenRefactor__clear_token_timeout_seconds", 20L);
            sVar.h("getTokenRefactor__default_task_timeout_seconds", 20L);
            sVar.i("getTokenRefactor__gaul_accounts_api_evolved", false);
            f6562b = sVar.i("getTokenRefactor__gaul_token_api_evolved", false);
            sVar.h("getTokenRefactor__get_token_timeout_seconds", 120L);
            sVar.i("getTokenRefactor__gms_account_authenticator_evolved", true);
            new C0809p(sVar, "getTokenRefactor__gms_account_authenticator_sample_percentage", valueOf, 2);
        } catch (Exception e5) {
            throw new AssertionError(e5);
        }
    }
}
