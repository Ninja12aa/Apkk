package com.onesignal.logger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CrashData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/onesignal/logger/CrashData;", "", "threadName", "", "exceptionType", "exceptionMessage", "stacktrace", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExceptionMessage", "()Ljava/lang/String;", "getExceptionType", "getStacktrace", "getThreadName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CrashData {
    private final String exceptionMessage;
    private final String exceptionType;
    private final String stacktrace;
    private final String threadName;

    public static /* synthetic */ CrashData copy$default(CrashData crashData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = crashData.threadName;
        }
        if ((i & 2) != 0) {
            str2 = crashData.exceptionType;
        }
        if ((i & 4) != 0) {
            str3 = crashData.exceptionMessage;
        }
        if ((i & 8) != 0) {
            str4 = crashData.stacktrace;
        }
        return crashData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getThreadName() {
        return this.threadName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getExceptionMessage() {
        return this.exceptionMessage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getStacktrace() {
        return this.stacktrace;
    }

    public final CrashData copy(String threadName, String exceptionType, String exceptionMessage, String stacktrace) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        return new CrashData(threadName, exceptionType, exceptionMessage, stacktrace);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrashData)) {
            return false;
        }
        CrashData crashData = (CrashData) other;
        return Intrinsics.areEqual(this.threadName, crashData.threadName) && Intrinsics.areEqual(this.exceptionType, crashData.exceptionType) && Intrinsics.areEqual(this.exceptionMessage, crashData.exceptionMessage) && Intrinsics.areEqual(this.stacktrace, crashData.stacktrace);
    }

    public int hashCode() {
        return (((((this.threadName.hashCode() * 31) + this.exceptionType.hashCode()) * 31) + this.exceptionMessage.hashCode()) * 31) + this.stacktrace.hashCode();
    }

    public String toString() {
        return "CrashData(threadName=" + this.threadName + ", exceptionType=" + this.exceptionType + ", exceptionMessage=" + this.exceptionMessage + ", stacktrace=" + this.stacktrace + ')';
    }

    public CrashData(String threadName, String exceptionType, String exceptionMessage, String stacktrace) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        this.threadName = threadName;
        this.exceptionType = exceptionType;
        this.exceptionMessage = exceptionMessage;
        this.stacktrace = stacktrace;
    }

    public final String getThreadName() {
        return this.threadName;
    }

    public final String getExceptionType() {
        return this.exceptionType;
    }

    public final String getExceptionMessage() {
        return this.exceptionMessage;
    }

    public final String getStacktrace() {
        return this.stacktrace;
    }
}
