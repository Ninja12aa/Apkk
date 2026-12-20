package R9;

import com.huawei.hms.android.SystemUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: AnrCheckEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final Ca.a a(@NotNull String threadName, @NotNull StackTraceElement[] stackTrace, long j10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "Application Not Responding: Main thread blocked for ", "ms");
        String strConcat = str != null ? " | ".concat(str) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        sbM.append(strConcat);
        String string = sbM.toString();
        return new Ca.a(threadName, "ApplicationNotRespondingException", string, c("ApplicationNotRespondingException", string, stackTrace));
    }

    @NotNull
    public static final Ca.a b(@NotNull String threadName, @NotNull StackTraceElement[] stackTrace, long j10, @Nullable String str) {
        String string;
        StackTraceElement stackTraceElement;
        String string2;
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "Background main-thread block for ", "ms | ");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        StackTraceElement stackTraceElement2 = (StackTraceElement) C2978n.v(stackTrace);
        if (stackTraceElement2 == null || (string = stackTraceElement2.toString()) == null) {
            string = SystemUtils.UNKNOWN;
        }
        int length = stackTrace.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i10];
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (n.q(className, "com.onesignal", false)) {
                break;
            }
            i10++;
        }
        if (stackTraceElement == null || (string2 = stackTraceElement.toString()) == null) {
            string2 = "none";
        }
        sbM.append("top=" + string + "|onesignal=" + string2);
        String strConcat = str != null ? " | ".concat(str) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        sbM.append(strConcat);
        String string3 = sbM.toString();
        return new Ca.a(threadName, "BackgroundMainThreadBlockException", string3, c("BackgroundMainThreadBlockException", string3, stackTrace));
    }

    @NotNull
    public static final String c(@NotNull String exceptionType, @NotNull String exceptionMessage, @NotNull StackTraceElement[] stackTrace) {
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        String strLineSeparator = System.lineSeparator();
        StringBuilder sbN = android.support.v4.media.session.c.n(exceptionType);
        if (exceptionMessage.length() > 0) {
            sbN.append(": ");
            sbN.append(exceptionMessage);
        }
        sbN.append(strLineSeparator);
        for (StackTraceElement stackTraceElement : stackTrace) {
            sbN.append("\tat ");
            sbN.append(stackTraceElement);
            sbN.append(strLineSeparator);
        }
        String string = sbN.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
