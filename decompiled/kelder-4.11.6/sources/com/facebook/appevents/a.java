package com.facebook.appevents;

import com.facebook.appevents.codeless.CodelessManager;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6671S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f6672T;

    public /* synthetic */ a(String str, int i5) {
        this.f6671S = i5;
        this.f6672T = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6671S) {
            case 0:
                AnalyticsUserIDStore.setUserID$lambda$1(this.f6672T);
                break;
            default:
                CodelessManager.checkCodelessSession$lambda$1(this.f6672T);
                break;
        }
    }
}
