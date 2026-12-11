package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.SettingsProvider;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8100S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ CrashlyticsCore f8101T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ SettingsProvider f8102U;

    public /* synthetic */ d(CrashlyticsCore crashlyticsCore, SettingsProvider settingsProvider, int i5) {
        this.f8100S = i5;
        this.f8101T = crashlyticsCore;
        this.f8102U = settingsProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8100S) {
            case 0:
                this.f8101T.lambda$doBackgroundInitializationAsync$0(this.f8102U);
                break;
            default:
                this.f8101T.lambda$finishInitSynchronously$9(this.f8102U);
                break;
        }
    }
}
