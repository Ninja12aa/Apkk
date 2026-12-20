package Q5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P extends I5.r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H f6226f;

    public P(G g10, H h10) {
        this.f6226f = h10;
        Objects.requireNonNull(g10);
    }

    @Override // I5.s
    public final E z2(int i10, int i11, int i12) {
        return this.f6226f.getTile(i10, i11, i12);
    }
}
