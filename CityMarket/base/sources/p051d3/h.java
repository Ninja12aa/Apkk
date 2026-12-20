package p051d3;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonUtils.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    @Nullable
    public static final String a(@NotNull String key, @NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return jSONObject.getString(key);
    }
}
