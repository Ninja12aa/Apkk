package p098g3;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogEntry.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    @NotNull
    public static final String a(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return "topic='" + eVar.a() + "', data=" + eVar.getData();
    }
}
