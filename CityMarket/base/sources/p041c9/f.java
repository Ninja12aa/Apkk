package p041c9;

import S9.a;
import androidx.camera.camera2.pipe.internal.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: InputGuard.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    public static final boolean a(@NotNull String api, @NotNull Map values, boolean z10) {
        boolean z11;
        boolean zC;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(api, "api");
        if (values.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : values.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (c(str, api.concat(": key"))) {
                z11 = true;
            } else {
                String strConcat = api.concat(": value");
                if (z10) {
                    if (str2 == null) {
                        a.c(strConcat + " is required", null);
                    }
                    zC = str2 == null;
                } else {
                    zC = c(str2, strConcat);
                }
                if (zC) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(@Nullable String str) {
        return str != null && StringsKt.C(str, (char) 0);
    }

    public static final boolean c(@Nullable String str, @NotNull String api) {
        String strL;
        Intrinsics.checkNotNullParameter(api, "api");
        if (b(str)) {
            strL = j.l(api, " contains a null byte");
        } else {
            strL = (str == null || str.length() == 0) ? j.l(api, " is required") : null;
        }
        if (strL != null) {
            a.c(strL, null);
        }
        return strL != null;
    }

    public static final boolean d(@NotNull String api, @NotNull Collection values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(api, "api");
        Collection collection = values;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (c((String) it.next(), api)) {
                return true;
            }
        }
        return false;
    }
}
