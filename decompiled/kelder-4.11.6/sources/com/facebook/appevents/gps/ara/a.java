package com.facebook.appevents.gps.ara;

import com.facebook.appevents.AppEvent;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6677S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f6678T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AppEvent f6679U;

    public /* synthetic */ a(String str, AppEvent appEvent, int i5) {
        this.f6677S = i5;
        this.f6678T = str;
        this.f6679U = appEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6677S) {
            case 0:
                GpsAraTriggersManager.registerTriggerAsync$lambda$0(this.f6678T, this.f6679U);
                break;
            default:
                OnDeviceProcessingManager.sendCustomEventAsync$lambda$1(this.f6678T, this.f6679U);
                break;
        }
    }
}
