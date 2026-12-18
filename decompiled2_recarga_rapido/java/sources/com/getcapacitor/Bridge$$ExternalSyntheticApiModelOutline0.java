package com.getcapacitor;

import android.app.NotificationChannel;
import android.app.role.RoleManager;
import android.os.VibratorManager;
import android.telecom.CallScreeningService;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class Bridge$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ NotificationChannel m(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ NotificationChannel m(String str, CharSequence charSequence, int i) {
        return new NotificationChannel(str, charSequence, i);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ RoleManager m468m(Object obj) {
        return (RoleManager) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ VibratorManager m473m(Object obj) {
        return (VibratorManager) obj;
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ CallScreeningService.CallResponse.Builder m474m() {
        return new CallScreeningService.CallResponse.Builder();
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m478m() {
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m481m(Object obj) {
        return obj instanceof RoleManager;
    }
}
