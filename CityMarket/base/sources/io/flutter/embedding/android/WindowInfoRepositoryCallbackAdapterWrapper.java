package io.flutter.embedding.android;

import H1.m;
import android.app.Activity;
import androidx.annotation.NonNull;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3286j0;
import p316te.H;
import p316te.InterfaceC3301r0;
import p363we.InterfaceC3325e;

/* JADX INFO: loaded from: classes3.dex */
public class WindowInfoRepositoryCallbackAdapterWrapper {

    @NonNull
    final G1.a adapter;

    public WindowInfoRepositoryCallbackAdapterWrapper(@NonNull G1.a aVar) {
        this.adapter = aVar;
    }

    public void addWindowLayoutInfoListener(@NonNull Activity activity, @NonNull Executor executor, @NonNull D0.a<m> consumer) {
        G1.a aVar = this.adapter;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        InterfaceC3325e<m> flow = aVar.f2406b.a(activity);
        F1.b bVar = aVar.f2407c;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(flow, "flow");
        ReentrantLock reentrantLock = bVar.f1965a;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = bVar.f1966b;
        try {
            if (linkedHashMap.get(consumer) == null) {
                linkedHashMap.put(consumer, C3279g.e(H.a(C3286j0.a(executor)), null, null, new F1.a(flow, consumer, null), 3));
            }
            Unit unit = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void removeWindowLayoutInfoListener(@NonNull D0.a<m> consumer) {
        G1.a aVar = this.adapter;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        F1.b bVar = aVar.f2407c;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        ReentrantLock reentrantLock = bVar.f1965a;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = bVar.f1966b;
        try {
            InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) linkedHashMap.get(consumer);
            if (interfaceC3301r0 != null) {
                InterfaceC3301r0.a aVar2 = InterfaceC3301r0.f36340i3;
                interfaceC3301r0.b(null);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
