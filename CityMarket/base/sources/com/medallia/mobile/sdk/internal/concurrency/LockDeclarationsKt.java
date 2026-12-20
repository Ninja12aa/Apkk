package com.medallia.mobile.sdk.internal.concurrency;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockDeclarations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"withLock", "T", "Lcom/medallia/mobile/sdk/internal/concurrency/Lockable;", "block", "Lkotlin/Function0;", "(Lcom/medallia/mobile/sdk/internal/concurrency/Lockable;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "medallia-mobile-bridge-sdk_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LockDeclarationsKt {
    public static final <T> T withLock(@NotNull Lockable lockable, @NotNull Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(lockable, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        lockable.lock();
        try {
            return block.invoke();
        } finally {
            lockable.unlock();
        }
    }
}
