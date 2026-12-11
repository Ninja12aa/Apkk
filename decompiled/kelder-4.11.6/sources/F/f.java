package F;

import android.util.Size;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class f implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final boolean f1430S;

    public f(boolean z2) {
        this.f1430S = z2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Size size = (Size) obj;
        Size size2 = (Size) obj2;
        int signum = Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        return this.f1430S ? signum * (-1) : signum;
    }
}
