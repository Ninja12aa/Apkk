package com.google.firebase.installations;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import k3.AbstractC1497j;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
final class AwaitListener implements InterfaceC1491d {
    private final CountDownLatch latch = new CountDownLatch(1);

    public boolean await(long j, TimeUnit timeUnit) {
        return this.latch.await(j, timeUnit);
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        this.latch.countDown();
    }

    public void onSuccess() {
        this.latch.countDown();
    }
}
