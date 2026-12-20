package com.onesignal.common.threading;

import p174kotlin.Metadata;

/* JADX INFO: renamed from: com.onesignal.common.threading.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatcherChoiceReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/common/threading/c;", "LM9/b;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2641c implements M9.b {
    @Override // M9.b
    public final void start() {
        A a10;
        z.f25743a.getClass();
        synchronized (z.f25747e) {
            z.f25748f = true;
            a10 = z.f25749g;
            z.f25749g = null;
        }
        if (a10 != null) {
            z.g(a10);
        }
    }
}
