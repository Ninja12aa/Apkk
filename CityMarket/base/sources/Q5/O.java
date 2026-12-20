package Q5;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I5.s f6225b;

    public O(G g10) {
        Objects.requireNonNull(g10);
        this.f6225b = g10.f6214a;
    }

    @Override // Q5.H
    public final E getTile(int i10, int i11, int i12) {
        try {
            return this.f6225b.z2(i10, i11, i12);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
