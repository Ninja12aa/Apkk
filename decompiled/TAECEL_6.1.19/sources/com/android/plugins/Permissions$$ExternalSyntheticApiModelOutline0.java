package com.android.plugins;

import android.app.NotificationChannel;
import android.security.keystore.KeyGenParameterSpec;
import java.nio.file.attribute.BasicFileAttributes;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class Permissions$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ NotificationChannel m(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ NotificationChannel m(String str, CharSequence charSequence, int i) {
        return new NotificationChannel(str, charSequence, i);
    }

    public static /* synthetic */ KeyGenParameterSpec.Builder m(String str, int i) {
        return new KeyGenParameterSpec.Builder(str, i);
    }

    /* renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m623m() {
        return BasicFileAttributes.class;
    }
}
