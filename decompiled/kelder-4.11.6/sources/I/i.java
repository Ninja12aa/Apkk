package I;

/* loaded from: classes.dex */
public final /* synthetic */ class i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2092b;

    public /* synthetic */ i(int i5, Object obj) {
        this.f2091a = i5;
        this.f2092b = obj;
    }

    public final void a() {
        switch (this.f2091a) {
            case 0:
                j this$0 = (j) this.f2092b;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                synchronized (this$0.f2094b) {
                    try {
                        if (this$0.f2096d == null) {
                            B5.a.h("ScreenFlashWrapper", "apply: pendingListener is null!");
                        }
                        this$0.c();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                B5.a.b("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
                ((androidx.concurrent.futures.k) this.f2092b).b(null);
                return;
        }
    }
}
