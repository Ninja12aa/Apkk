package com.google.firebase.crashlytics.ndk;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class FirebaseCrashlyticsNdk implements p293s7.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static FirebaseCrashlyticsNdk f22100e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f22101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f22104d;

    public FirebaseCrashlyticsNdk(@NonNull b bVar, boolean z10) {
        this.f22101a = bVar;
        this.f22102b = z10;
    }

    @NonNull
    public static FirebaseCrashlyticsNdk getInstance() {
        FirebaseCrashlyticsNdk firebaseCrashlyticsNdk = f22100e;
        if (firebaseCrashlyticsNdk != null) {
            return firebaseCrashlyticsNdk;
        }
        throw new NullPointerException("FirebaseCrashlyticsNdk component is not present.");
    }

    @Override // p293s7.a
    @NonNull
    public p293s7.g getSessionFileProvider(@NonNull String str) {
        return new g(this.f22101a.b(str));
    }

    @Override // p293s7.a
    public boolean hasCrashDataForCurrentSession() {
        String str = this.f22103c;
        return str != null && hasCrashDataForSession(str);
    }

    @Override // p293s7.a
    public boolean hasCrashDataForSession(@NonNull String str) {
        File file;
        f.c cVar = this.f22101a.b(str).f22118a;
        return cVar != null && (((file = cVar.f22130a) != null && file.exists()) || cVar.f22131b != null);
    }

    public synchronized void installSignalHandler() {
        try {
            c cVar = this.f22104d;
            if (cVar != null) {
                cVar.a();
                return;
            }
            if (this.f22102b) {
                p293s7.f.f35828b.g("Native signal handler already installed; skipping re-install.", null);
            } else {
                p293s7.f.f35828b.b("Deferring signal handler installation until the FirebaseCrashlyticsNdk session has been prepared", null);
                this.f22102b = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p293s7.a
    public synchronized void prepareNativeSession(@NonNull String str, @NonNull String str2, long j10, @NonNull p372x7.e eVar) {
        this.f22103c = str;
        c cVar = new c(this, str, str2, j10, eVar);
        this.f22104d = cVar;
        if (this.f22102b) {
            cVar.a();
        }
    }
}
