package androidx.camera.camera2.impl;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ImplConfig.kt */
/* JADX INFO: loaded from: classes.dex */
public final class C1304b {
    @NotNull
    public static final androidx.camera.core.impl.d a(@NotNull CaptureRequest.Key key) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        androidx.camera.core.impl.d dVar = new androidx.camera.core.impl.d("camera2.captureRequest.option." + key.getName(), Object.class, key);
        Intrinsics.checkNotNullExpressionValue(dVar, "create(...)");
        return dVar;
    }

    @NotNull
    public static final LinkedHashMap b(@NotNull Config config) {
        Object objA;
        Intrinsics.checkNotNullParameter(config, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Config.a<?> aVar : config.d()) {
            Object objC = aVar.c();
            CaptureRequest.Key key = objC instanceof CaptureRequest.Key ? (CaptureRequest.Key) objC : null;
            if (key != null && (objA = config.a(aVar)) != null) {
                linkedHashMap.put(key, objA);
            }
        }
        return linkedHashMap;
    }
}
