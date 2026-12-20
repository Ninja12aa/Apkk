package com.onesignal;

import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes3.dex */
class x {

    /* renamed from: a, reason: collision with root package name */
    private final GoogleApiClient f25707a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f25708b;

    x(GoogleApiClient googleApiClient) {
        this.f25707a = googleApiClient;
        this.f25708b = googleApiClient.getClass();
    }

    void a() {
        try {
            this.f25708b.getMethod("connect", new Class[0]).invoke(this.f25707a, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    void b() {
        try {
            this.f25708b.getMethod("disconnect", new Class[0]).invoke(this.f25707a, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    GoogleApiClient c() {
        return this.f25707a;
    }
}
