package D;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CaptureRequestConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f1120a;

    static {
        androidx.camera.core.impl.d dVarA = Config.a.a(c.class, "camerax.core.appConfig.captureRequestConfigurator");
        Intrinsics.checkNotNullExpressionValue(dVarA, "create(...)");
        f1120a = dVarA;
    }

    public static final void a(@NotNull c cVar, @NotNull Map<Object, ? extends Object> parameters) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Object, ? extends Object> entry : parameters.entrySet()) {
            if (entry.getKey() instanceof CaptureRequest.Key) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        cVar.a();
    }
}
