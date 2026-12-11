package com.google.firebase.crashlytics.internal.concurrency;

import D.Y;
import X0.c;
import X2.AbstractC0352x4;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import k3.AbstractC1497j;
import k3.C1488a;
import k3.C1498k;

/* loaded from: classes.dex */
public final class CrashlyticsTasks {
    private static final Executor DIRECT = new c();

    private CrashlyticsTasks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$race$0(C1498k c1498k, AtomicBoolean atomicBoolean, C1488a c1488a, AbstractC1497j abstractC1497j) {
        if (abstractC1497j.k()) {
            c1498k.d(abstractC1497j.i());
        } else if (abstractC1497j.h() != null) {
            c1498k.c(abstractC1497j.h());
        } else if (atomicBoolean.getAndSet(true)) {
            c1488a.a();
        }
        return AbstractC0352x4.e(null);
    }

    public static <T> AbstractC1497j race(AbstractC1497j abstractC1497j, AbstractC1497j abstractC1497j2) {
        C1488a c1488a = new C1488a();
        C1498k c1498k = new C1498k(c1488a.f10494a);
        Y y6 = new Y(c1498k, new AtomicBoolean(false), c1488a, 3);
        Executor executor = DIRECT;
        abstractC1497j.g(executor, y6);
        abstractC1497j2.g(executor, y6);
        return c1498k.f10495a;
    }
}
