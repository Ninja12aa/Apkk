package V9;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: FlutterMessengerResponder.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f8567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8570d;

    public c(a aVar, MethodChannel.Result result, String str, String str2, Object obj) {
        this.f8567a = result;
        this.f8568b = str;
        this.f8569c = str2;
        this.f8570d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8567a.error(this.f8568b, this.f8569c, this.f8570d);
    }
}
