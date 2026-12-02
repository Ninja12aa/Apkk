package A4;

import L0.C0121h;
import androidx.recyclerview.widget.RecyclerView;
import io.sentry.android.replay.l;
import io.sentry.rrweb.RRWebEvent;
import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45a;

    public /* synthetic */ c(int i6) {
        this.f45a = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r0 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r0 != false) goto L35;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        boolean z3;
        boolean z4;
        switch (this.f45a) {
            case 0:
                return ((f) obj).f56d - ((f) obj2).f56d;
            case 1:
                C0121h c0121h = (C0121h) obj;
                C0121h c0121h2 = (C0121h) obj2;
                RecyclerView recyclerView = c0121h.f1829d;
                if (recyclerView == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (c0121h2.f1829d == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 == z4) {
                    boolean z6 = c0121h.f1826a;
                    if (z6 == c0121h2.f1826a) {
                        int i6 = c0121h2.f1827b - c0121h.f1827b;
                        if (i6 != 0) {
                            return i6;
                        }
                        int i7 = c0121h.f1828c - c0121h2.f1828c;
                        if (i7 == 0) {
                            return 0;
                        }
                        return i7;
                    }
                }
                break;
            case 2:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 3:
                Long valueOf = Long.valueOf(((l) obj).f9620b);
                Long valueOf2 = Long.valueOf(((l) obj2).f9620b);
                if (valueOf == valueOf2) {
                    return 0;
                }
                return valueOf.compareTo(valueOf2);
            case 4:
                Long valueOf3 = Long.valueOf(((RRWebEvent) obj).getTimestamp());
                Long valueOf4 = Long.valueOf(((RRWebEvent) obj2).getTimestamp());
                if (valueOf3 == valueOf4) {
                    return 0;
                }
                return valueOf3.compareTo(valueOf4);
            default:
                Long valueOf5 = Long.valueOf(((RRWebEvent) obj).getTimestamp());
                Long valueOf6 = Long.valueOf(((RRWebEvent) obj2).getTimestamp());
                if (valueOf5 == valueOf6) {
                    return 0;
                }
                return valueOf5.compareTo(valueOf6);
        }
    }
}
