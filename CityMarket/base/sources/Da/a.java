package Da;

import java.util.LinkedHashMap;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogFields.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Set<String> f1190a;

    static {
        String[] elements = {"install_id", "sdk_base", "sdk_base_version", "kmp_version", "app_package_id", "app_version", "sdk_wrapper", "sdk_wrapper_version", "kotlin_version", "swift_version"};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f1190a = C2978n.I(elements);
    }

    @NotNull
    public static final void a(String str, @Nullable String str2, @NotNull LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (str2 != null) {
            linkedHashMap.put(str, str2);
        }
    }
}
