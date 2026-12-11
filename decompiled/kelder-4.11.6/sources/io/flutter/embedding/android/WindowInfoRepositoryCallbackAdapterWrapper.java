package io.flutter.embedding.android;

import U.g;
import android.app.Activity;
import c5.AbstractC0767v;
import c5.C0764s;
import c5.E;
import c5.U;
import f5.C1327c;
import g5.h;
import h5.o;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import l1.C1514a;
import m1.C1579a;
import n1.C1630b;
import n1.C1637i;

/* loaded from: classes.dex */
public class WindowInfoRepositoryCallbackAdapterWrapper {
    final C1579a adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(C1579a c1579a) {
        this.adapter = c1579a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [f5.e] */
    public void addWindowLayoutInfoListener(Activity activity, Executor executor, v0.a consumer) {
        C1579a c1579a = this.adapter;
        c1579a.getClass();
        l.f(activity, "activity");
        l.f(executor, "executor");
        l.f(consumer, "consumer");
        C1630b c1630b = c1579a.f10863b;
        c1630b.getClass();
        C1637i c1637i = new C1637i(c1630b, activity, null);
        I4.l lVar = I4.l.f2130S;
        C1327c c1327c = new C1327c(c1637i, lVar, -2, e5.a.f8747S);
        j5.e eVar = E.f6563a;
        d5.d dVar = o.f9947a;
        if (dVar.f(C0764s.f6636T) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + dVar).toString());
        }
        C1327c flow = c1327c;
        if (!dVar.equals(lVar)) {
            flow = h.a(c1327c, dVar, 0, null, 6);
        }
        g gVar = c1579a.f10864c;
        gVar.getClass();
        l.f(flow, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) gVar.f3121T;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) gVar.f3122U;
        try {
            if (linkedHashMap.get(consumer) == null) {
                linkedHashMap.put(consumer, AbstractC0767v.k(AbstractC0767v.a(AbstractC0767v.f(executor)), new C1514a(flow, consumer, null)));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeWindowLayoutInfoListener(v0.a consumer) {
        C1579a c1579a = this.adapter;
        c1579a.getClass();
        l.f(consumer, "consumer");
        g gVar = c1579a.f10864c;
        gVar.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) gVar.f3121T;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) gVar.f3122U;
        try {
            U u3 = (U) linkedHashMap.get(consumer);
            if (u3 != null) {
                u3.c(null);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
