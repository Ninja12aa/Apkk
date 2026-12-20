package io.flutter.embedding.engine.dart;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DartMessenger.SerialTaskQueue f28946a;

    public /* synthetic */ b(DartMessenger.SerialTaskQueue serialTaskQueue) {
        this.f28946a = serialTaskQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28946a.flush();
    }
}
