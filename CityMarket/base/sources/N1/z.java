package N1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabasePathHelper.kt */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f4975b;

    static {
        String strG = androidx.work.l.g("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"WrkDbPathHelper\")");
        f4974a = strG;
        f4975b = new String[]{"-journal", "-shm", "-wal"};
    }
}
