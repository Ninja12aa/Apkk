package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final CrashListener f10367a;

    /* renamed from: b, reason: collision with root package name */
    private final SettingsDataProvider f10368b;

    /* renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f10369c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f10370d = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    interface CrashListener {
        void a(SettingsDataProvider settingsDataProvider, Thread thread, Throwable th);
    }

    public CrashlyticsUncaughtExceptionHandler(CrashListener crashListener, SettingsDataProvider settingsDataProvider, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f10367a = crashListener;
        this.f10368b = settingsDataProvider;
        this.f10369c = uncaughtExceptionHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f10370d.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r3v1, types: [n3.e] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f10370d.set(true);
        ?? r12 = "Completed exception processing. Invoking default exception handler.";
        try {
            try {
                if (thread == 0) {
                    n3.e.f().d("Could not handle uncaught exception; null thread");
                } else if (th == null) {
                    n3.e.f().d("Could not handle uncaught exception; null throwable");
                } else {
                    this.f10367a.a(this.f10368b, thread, th);
                }
            } catch (Exception e6) {
                n3.e.f().e("An error occurred in the uncaught exception handler", e6);
            }
            n3.e.f().b("Completed exception processing. Invoking default exception handler.");
            r12 = this.f10369c;
            r12.uncaughtException(thread, th);
            thread = this.f10370d;
            thread.set(false);
        } catch (Throwable th2) {
            n3.e.f().b(r12);
            this.f10369c.uncaughtException(thread, th);
            this.f10370d.set(false);
            throw th2;
        }
    }
}
