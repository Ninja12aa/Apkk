package com.onesignal.internal;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InitState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/onesignal/internal/InitState;", "", "(Ljava/lang/String;I)V", "isSDKAccessible", "", "NOT_STARTED", "IN_PROGRESS", "SUCCESS", "FAILED", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum InitState {
    NOT_STARTED,
    IN_PROGRESS,
    SUCCESS,
    FAILED;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<InitState> getEntries() {
        return $ENTRIES;
    }

    public final boolean isSDKAccessible() {
        return this == IN_PROGRESS || this == SUCCESS;
    }
}
