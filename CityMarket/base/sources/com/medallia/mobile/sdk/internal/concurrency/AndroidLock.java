package com.medallia.mobile.sdk.internal.concurrency;

import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: AndroidLock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/concurrency/AndroidLock;", "Lcom/medallia/mobile/sdk/internal/concurrency/Lockable;", "<init>", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "unlock", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class AndroidLock implements Lockable {

    @NotNull
    private final ReentrantLock lock = new ReentrantLock();

    @Override // com.medallia.mobile.sdk.internal.concurrency.Lockable
    public void lock() {
        this.lock.lock();
    }

    @Override // com.medallia.mobile.sdk.internal.concurrency.Lockable
    public void unlock() {
        this.lock.unlock();
    }
}
