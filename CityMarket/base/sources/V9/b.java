package V9;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: FlutterMessengerResponder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f8565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8566b;

    public b(a aVar, MethodChannel.Result result, Object obj) {
        this.f8565a = result;
        this.f8566b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8565a.success(this.f8566b);
    }
}
