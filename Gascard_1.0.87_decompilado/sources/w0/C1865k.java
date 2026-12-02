package w0;

import O2.AbstractC0293n8;
import O3.y;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1865k extends AbstractC0293n8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0293n8 f13892a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f13893b;

    public C1865k(AbstractC0293n8 abstractC0293n8, ThreadPoolExecutor threadPoolExecutor) {
        this.f13892a = abstractC0293n8;
        this.f13893b = threadPoolExecutor;
    }

    @Override // O2.AbstractC0293n8
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f13893b;
        try {
            this.f13892a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // O2.AbstractC0293n8
    public final void b(y yVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f13893b;
        try {
            this.f13892a.b(yVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
