package O;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: ImmediateSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class T extends K {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Surface f5309o;

    public T(Surface surface) {
        this.f5309o = surface;
    }

    public T(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f5309o = surface;
    }

    @Override // O.K
    public final ListenableFuture<Surface> f() {
        return R.g.c(this.f5309o);
    }
}
