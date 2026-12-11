package com.onesignal.logger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ILogFileStore.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/onesignal/logger/StoredLogFile;", "", "id", "", "bytes", "", "(Ljava/lang/String;[B)V", "getBytes", "()[B", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StoredLogFile {
    private final byte[] bytes;
    private final String id;

    public static /* synthetic */ StoredLogFile copy$default(StoredLogFile storedLogFile, String str, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = storedLogFile.id;
        }
        if ((i & 2) != 0) {
            bArr = storedLogFile.bytes;
        }
        return storedLogFile.copy(str, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final byte[] getBytes() {
        return this.bytes;
    }

    public final StoredLogFile copy(String id, byte[] bytes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return new StoredLogFile(id, bytes);
    }

    public String toString() {
        return "StoredLogFile(id=" + this.id + ", bytes=" + Arrays.toString(this.bytes) + ')';
    }

    public StoredLogFile(String id, byte[] bytes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.id = id;
        this.bytes = bytes;
    }

    public final String getId() {
        return this.id;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredLogFile)) {
            return false;
        }
        StoredLogFile storedLogFile = (StoredLogFile) other;
        return Intrinsics.areEqual(this.id, storedLogFile.id) && Arrays.equals(this.bytes, storedLogFile.bytes);
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Arrays.hashCode(this.bytes);
    }
}
