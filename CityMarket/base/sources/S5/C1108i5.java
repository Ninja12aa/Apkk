package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1108i5 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5 f7383e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1108i5(H5 h10, X3 x10) {
        super(x10);
        Objects.requireNonNull(h10);
        this.f7383e = h10;
    }

    @Override // S5.AbstractC1174s
    public final void a() {
        H5 h10 = this.f7383e;
        h10.g();
        if (h10.y()) {
            N2 n10 = h10.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Inactivity, disconnecting from the service");
            h10.o();
        }
    }
}
