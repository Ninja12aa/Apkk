package p076ec;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: SqflitePlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f26981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f26982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f26983c;

    public s(u uVar, f fVar, MethodChannel.Result result) {
        this.f26983c = uVar;
        this.f26981a = fVar;
        this.f26982b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (u.f26991f) {
            u.a(this.f26983c, this.f26981a);
        }
        this.f26982b.success(null);
    }
}
