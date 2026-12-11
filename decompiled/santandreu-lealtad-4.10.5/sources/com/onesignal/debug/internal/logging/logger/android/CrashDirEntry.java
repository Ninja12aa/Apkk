package com.onesignal.debug.internal.logging.logger.android;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.core.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CrashDirCleanup.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/CrashDirEntry;", "", "name", "", "lastModifiedMs", "", "lengthBytes", "(Ljava/lang/String;JJ)V", "getLastModifiedMs", "()J", "getLengthBytes", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CrashDirEntry {
    private final long lastModifiedMs;
    private final long lengthBytes;
    private final String name;

    public static /* synthetic */ CrashDirEntry copy$default(CrashDirEntry crashDirEntry, String str, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = crashDirEntry.name;
        }
        if ((i & 2) != 0) {
            j = crashDirEntry.lastModifiedMs;
        }
        if ((i & 4) != 0) {
            j2 = crashDirEntry.lengthBytes;
        }
        return crashDirEntry.copy(str, j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final long getLastModifiedMs() {
        return this.lastModifiedMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getLengthBytes() {
        return this.lengthBytes;
    }

    public final CrashDirEntry copy(String name, long lastModifiedMs, long lengthBytes) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new CrashDirEntry(name, lastModifiedMs, lengthBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrashDirEntry)) {
            return false;
        }
        CrashDirEntry crashDirEntry = (CrashDirEntry) other;
        return Intrinsics.areEqual(this.name, crashDirEntry.name) && this.lastModifiedMs == crashDirEntry.lastModifiedMs && this.lengthBytes == crashDirEntry.lengthBytes;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + Long.hashCode(this.lastModifiedMs)) * 31) + Long.hashCode(this.lengthBytes);
    }

    public String toString() {
        return "CrashDirEntry(name=" + this.name + ", lastModifiedMs=" + this.lastModifiedMs + ", lengthBytes=" + this.lengthBytes + ')';
    }

    public CrashDirEntry(String name, long j, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.lastModifiedMs = j;
        this.lengthBytes = j2;
    }

    public /* synthetic */ CrashDirEntry(String str, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? 0L : j2);
    }

    public final String getName() {
        return this.name;
    }

    public final long getLastModifiedMs() {
        return this.lastModifiedMs;
    }

    public final long getLengthBytes() {
        return this.lengthBytes;
    }
}
