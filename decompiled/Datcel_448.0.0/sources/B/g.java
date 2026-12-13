package B;

import N1.C0153n;
import U.D;
import U.L;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j5.AbstractC0876n;
import java.util.Comparator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class g implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g f208b = new g(7);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f209a;

    public /* synthetic */ g(int i9) {
        this.f209a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f209a) {
            case 1:
                WeakHashMap weakHashMap = L.f6624a;
                float g2 = D.g((View) obj);
                float g9 = D.g((View) obj2);
                if (g2 <= g9) {
                    if (g2 >= g9) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 2:
                C0153n c0153n = (C0153n) obj;
                C0153n c0153n2 = (C0153n) obj2;
                RecyclerView recyclerView = c0153n.f4637d;
                if ((recyclerView == null) == (c0153n2.f4637d == null)) {
                    boolean z8 = c0153n.f4634a;
                    if (z8 == c0153n2.f4634a) {
                        int i9 = c0153n2.f4635b - c0153n.f4635b;
                        if (i9 == 0) {
                            int i10 = c0153n.f4636c - c0153n2.f4636c;
                            if (i10 == 0) {
                                break;
                            }
                        }
                    } else if (!z8) {
                    }
                } else if (recyclerView == null) {
                }
                break;
            case 5:
                long j9 = ((i5.d) obj).f12567c;
                long j10 = ((i5.d) obj2).f12567c;
                char[] cArr = AbstractC0876n.f13403a;
                if (j9 >= j10) {
                    if (j9 == j10) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return ((Scope) obj).f9973b.compareTo(((Scope) obj2).f9973b);
    }
}
