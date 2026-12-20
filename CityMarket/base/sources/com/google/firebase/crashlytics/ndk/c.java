package com.google.firebase.crashlytics.ndk;

import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseCrashlyticsNdk f22113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f22116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p372x7.e f22117e;

    public /* synthetic */ c(FirebaseCrashlyticsNdk firebaseCrashlyticsNdk, String str, String str2, long j10, p372x7.e eVar) {
        this.f22113a = firebaseCrashlyticsNdk;
        this.f22114b = str;
        this.f22115c = str2;
        this.f22116d = j10;
        this.f22117e = eVar;
    }

    public final void a() throws Throwable {
        String str = this.f22115c;
        long j10 = this.f22116d;
        p372x7.e eVar = this.f22117e;
        FirebaseCrashlyticsNdk firebaseCrashlyticsNdk = this.f22113a;
        firebaseCrashlyticsNdk.getClass();
        p293s7.f fVar = p293s7.f.f35828b;
        StringBuilder sb2 = new StringBuilder("Initializing native session: ");
        String str2 = this.f22114b;
        sb2.append(str2);
        fVar.b(sb2.toString(), null);
        b bVar = firebaseCrashlyticsNdk.f22101a;
        try {
            if (((JniNativeApi) bVar.f22111b).b(bVar.f22110a.getAssets(), bVar.f22112c.b(str2).getCanonicalPath())) {
                bVar.d(j10, str2, str);
                bVar.e(str2, eVar.a());
                bVar.h(str2, eVar.c());
                bVar.f(str2, eVar.b());
                return;
            }
        } catch (IOException e10) {
            p293s7.f.f35828b.c("Error initializing Crashlytics NDK", e10);
        }
        p293s7.f.f35828b.g("Failed to initialize Crashlytics NDK for session " + str2, null);
    }
}
