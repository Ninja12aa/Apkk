package androidx.camera.camera2.pipe;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Requests.kt */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final void a(@NotNull p013ad.d dVar, @NotNull Map metadata) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        dVar.putAll(metadata);
    }

    public static final void b(@NotNull CaptureRequest.Builder builder, @Nullable Object obj, @Nullable Object obj2) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (obj == null || !(obj instanceof CaptureRequest.Key)) {
            return;
        }
        try {
            builder.set((CaptureRequest.Key) obj, obj2);
        } catch (IllegalArgumentException e10) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to set [" + ((CaptureRequest.Key) obj).getName() + ": " + obj2 + "] on CaptureRequest.Builder", e10);
            }
        }
    }

    public static final void c(@NotNull CaptureRequest.Builder builder, @NotNull Map<?, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        for (Map.Entry<?, ? extends Object> entry : parameters.entrySet()) {
            b(builder, entry.getKey(), entry.getValue());
        }
    }
}
