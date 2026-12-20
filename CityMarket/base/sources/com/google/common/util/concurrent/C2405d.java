package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2405d {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC2403b abstractC2403b, long j10, AbstractC2403b.e eVar, AbstractC2403b.e eVar2) {
        while (!unsafe.compareAndSwapObject(abstractC2403b, j10, eVar, eVar2)) {
            if (unsafe.getObject(abstractC2403b, j10) != eVar) {
                return false;
            }
        }
        return true;
    }
}
