package com.google.common.util.concurrent;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Uninterruptibles.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {
    private F() {
    }

    public static <V> V a(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }
}
