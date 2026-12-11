package io.flutter.embedding.engine.dart;

import io.flutter.embedding.engine.dart.DartMessenger;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ DartMessenger.SerialTaskQueue f10034S;

    public /* synthetic */ b(DartMessenger.SerialTaskQueue serialTaskQueue) {
        this.f10034S = serialTaskQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10034S.flush();
    }
}
