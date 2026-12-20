package N3;

import java.util.concurrent.CountDownLatch;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p304t2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4983c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f4981a = i10;
        this.f4982b = obj;
        this.f4983c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p304t2.a
    public final void a(Throwable th) {
        switch (this.f4981a) {
            case 0:
                p304t2.a aVar = (p304t2.a) this.f4982b;
                if (aVar != null) {
                    aVar.a(th);
                }
                ((f) this.f4983c).f4989d.b(new e(0));
                break;
            default:
                ((I) this.f4982b).f31220a = th;
                ((CountDownLatch) this.f4983c).countDown();
                break;
        }
    }
}
