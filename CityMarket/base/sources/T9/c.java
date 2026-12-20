package T9;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidLogCrashHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final boolean a(@NotNull StackTraceElement[] stackTrace) {
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (p174kotlin.text.n.q(className, "com.onesignal", false)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final Ca.a b(@NotNull Thread thread, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(thread, "thread");
        String name = thread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String name2 = th.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return new Ca.a(name, name2, message, kotlin.e.b(th));
    }
}
