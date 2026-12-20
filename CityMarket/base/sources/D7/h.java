package D7;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final Object a(@NotNull T0.b bVar, @NotNull T0.f.a key, Serializable serializable) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objB = bVar.b(key);
        return objB == null ? serializable : objB;
    }
}
