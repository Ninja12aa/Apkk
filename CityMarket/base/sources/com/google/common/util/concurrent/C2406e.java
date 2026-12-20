package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2406e {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC2403b abstractC2403b, long j10, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC2403b, j10, obj, obj2)) {
            if (unsafe.getObject(abstractC2403b, j10) != obj) {
                return false;
            }
        }
        return true;
    }
}
