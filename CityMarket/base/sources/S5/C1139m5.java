package S5;

import java.util.Objects;

/* JADX INFO: renamed from: S5.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1139m5 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5 f7447e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1139m5(H5 h10, X3 x10) {
        super(x10);
        Objects.requireNonNull(h10);
        this.f7447e = h10;
    }

    @Override // S5.AbstractC1174s
    public final void a() {
        N2 n10 = this.f7447e.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f6998i.a("Tasks have been queued for a long time");
    }
}
