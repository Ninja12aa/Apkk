package H0;

import C0.C0058o;
import X2.E;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class k extends E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f1787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1788b;

    public k(E e6, ThreadPoolExecutor threadPoolExecutor) {
        this.f1787a = e6;
        this.f1788b = threadPoolExecutor;
    }

    @Override // X2.E
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1788b;
        try {
            this.f1787a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // X2.E
    public final void b(C0058o c0058o) {
        ThreadPoolExecutor threadPoolExecutor = this.f1788b;
        try {
            this.f1787a.b(c0058o);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
