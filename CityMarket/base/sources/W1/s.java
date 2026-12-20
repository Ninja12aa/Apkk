package W1;

import android.content.Context;
import android.os.PowerManager;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WakeLocks.kt */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f8776a;

    static {
        String strG = androidx.work.l.g("WakeLocks");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"WakeLocks\")");
        f8776a = strG;
    }

    @NotNull
    public static final PowerManager.WakeLock a(@NotNull Context context, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strK = B.l.k("WorkManager: ", tag);
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, strK);
        t tVar = t.f8777a;
        synchronized (tVar) {
            tVar.getClass();
            t.f8778b.put(wakeLock, strK);
        }
        Intrinsics.checkNotNullExpressionValue(wakeLock, "wakeLock");
        return wakeLock;
    }
}
