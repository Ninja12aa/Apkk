package Q;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: CompareSizesByArea.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparator<Size> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6073a;

    public d() {
        this(false);
    }

    public d(boolean z10) {
        this.f6073a = z10;
    }

    @Override // java.util.Comparator
    public final int compare(Size size, Size size2) {
        Size size3 = size;
        Size size4 = size2;
        int iSignum = Long.signum((((long) size3.getWidth()) * ((long) size3.getHeight())) - (((long) size4.getWidth()) * ((long) size4.getHeight())));
        return this.f6073a ? iSignum * (-1) : iSignum;
    }
}
