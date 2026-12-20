package com.appsflyer.internal;

import com.android.billingclient.BuildConfig;
import java.io.Serializable;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1jSDK implements AFj1hSDK {
    @Override // com.appsflyer.internal.AFj1hSDK
    @NotNull
    public final String getMediationNetwork() {
        Serializable serializableA;
        try {
            Result.a aVar = Result.f10350b;
            Field declaredField = BuildConfig.class.getDeclaredField("VERSION_NAME");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Intrinsics.d(obj, "");
            serializableA = (String) obj;
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            serializableA = q.a(th);
        }
        return (String) (Result.c(serializableA) ? "" : serializableA);
    }
}
