package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X3 f7544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1174s f7545b;

    public r(AbstractC1174s abstractC1174s, X3 x10) {
        this.f7544a = x10;
        Objects.requireNonNull(abstractC1174s);
        this.f7545b = abstractC1174s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X3 x10 = this.f7544a;
        x10.b();
        if (C1078f.a()) {
            x10.e().q(this);
            return;
        }
        AbstractC1174s abstractC1174s = this.f7545b;
        boolean zC = abstractC1174s.c();
        abstractC1174s.f7564c = 0L;
        if (zC) {
            abstractC1174s.a();
        }
    }
}
