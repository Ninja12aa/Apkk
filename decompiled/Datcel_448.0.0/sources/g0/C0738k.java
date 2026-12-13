package g0;

import J5.B;
import java.util.concurrent.ThreadPoolExecutor;
import o4.AbstractC1032b;

/* renamed from: g0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0738k extends AbstractC1032b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC1032b f12064g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f12065h;

    public C0738k(AbstractC1032b abstractC1032b, ThreadPoolExecutor threadPoolExecutor) {
        this.f12064g = abstractC1032b;
        this.f12065h = threadPoolExecutor;
    }

    @Override // o4.AbstractC1032b
    public final void I(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f12065h;
        try {
            this.f12064g.I(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // o4.AbstractC1032b
    public final void J(B b9) {
        ThreadPoolExecutor threadPoolExecutor = this.f12065h;
        try {
            this.f12064g.J(b9);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
