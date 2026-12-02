package com.bugsnag.android;

/* compiled from: Logger.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bugsnag/android/Logger;", "", "d", "", "msg", "", "throwable", "", "e", "i", "w", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public interface Logger {

    /* compiled from: Logger.kt */
    @kotlin.Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static void d(Logger logger, String msg) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
        }

        public static void d(Logger logger, String msg, Throwable throwable) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        }

        public static void e(Logger logger, String msg) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
        }

        public static void e(Logger logger, String msg, Throwable throwable) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        }

        public static void i(Logger logger, String msg) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
        }

        public static void i(Logger logger, String msg, Throwable throwable) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        }

        public static void w(Logger logger, String msg) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
        }

        public static void w(Logger logger, String msg, Throwable throwable) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(msg, "msg");
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        }
    }

    void d(String msg);

    void d(String msg, Throwable throwable);

    void e(String msg);

    void e(String msg, Throwable throwable);

    void i(String msg);

    void i(String msg, Throwable throwable);

    void w(String msg);

    void w(String msg, Throwable throwable);
}
