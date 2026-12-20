package com.onesignal.debug.internal.crash;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: AnrCheckEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/debug/internal/crash/BlockClassification;", "", "(Ljava/lang/String;I)V", "RESPONSIVE", "FROZEN_PROCESS", "FOREGROUND_ANR", "BACKGROUND_WARNING", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum BlockClassification {
    RESPONSIVE,
    FROZEN_PROCESS,
    FOREGROUND_ANR,
    BACKGROUND_WARNING;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<BlockClassification> getEntries() {
        return $ENTRIES;
    }
}
