package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.core.BuildConfig;
import com.onesignal.logger.CrashData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AndroidLogCrashHandler.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0002\u0010\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\b\u001a\u00020\t*\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"isOneSignalAtFault", "", "stackTrace", "", "Ljava/lang/StackTraceElement;", "([Ljava/lang/StackTraceElement;)Z", "throwable", "", "toCrashData", "Lcom/onesignal/logger/CrashData;", "thread", "Ljava/lang/Thread;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AndroidLogCrashHandlerKt {
    public static final CrashData toCrashData(Throwable th, Thread thread) {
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
        return new CrashData(name, name2, message, ExceptionsKt.stackTraceToString(th));
    }

    public static final boolean isOneSignalAtFault(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(throwable);
        while (true) {
            if (arrayDeque.isEmpty()) {
                return false;
            }
            Throwable th = (Throwable) arrayDeque.removeFirst();
            if (newSetFromMap.add(th)) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                if (isOneSignalAtFault(stackTrace)) {
                    return true;
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    arrayDeque.add(cause);
                }
                Throwable[] suppressed = th.getSuppressed();
                Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
                for (Throwable th2 : suppressed) {
                    Intrinsics.checkNotNull(th2);
                    arrayDeque.add(th2);
                }
            }
        }
    }

    public static final boolean isOneSignalAtFault(StackTraceElement[] stackTrace) {
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (StringsKt.startsWith$default(className, "com.onesignal", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
