package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N2 f6974d;

    public L2(N2 n10, int i10, boolean z10, boolean z11) {
        Objects.requireNonNull(n10);
        this.f6974d = n10;
        this.f6971a = i10;
        this.f6972b = z10;
        this.f6973c = z11;
    }

    public final void a(String str) {
        this.f6974d.q(this.f6971a, this.f6972b, this.f6973c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.f6974d.q(this.f6971a, this.f6972b, this.f6973c, str, obj, null, null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.f6974d.q(this.f6971a, this.f6972b, this.f6973c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f6974d.q(this.f6971a, this.f6972b, this.f6973c, str, obj, obj2, obj3);
    }
}
