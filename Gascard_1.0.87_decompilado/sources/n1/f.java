package n1;

import android.content.Context;
import android.content.Intent;
import g5.InterfaceC1020n;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements InterfaceC1020n {

    /* renamed from: L, reason: collision with root package name */
    public static f f12123L;

    /* renamed from: H, reason: collision with root package name */
    public final CopyOnWriteArrayList f12124H = new CopyOnWriteArrayList();

    public static j a(Context context, boolean z3, m mVar) {
        if (z3) {
            return new l(context, mVar);
        }
        try {
            if (s2.e.f12777d.c(context, s2.f.f12778a) == 0) {
                return new e(context, mVar);
            }
        } catch (NoClassDefFoundError unused) {
        }
        return new l(context, mVar);
    }

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        Iterator it = this.f12124H.iterator();
        while (it.hasNext()) {
            if (((j) it.next()).a(i6, i7)) {
                return true;
            }
        }
        return false;
    }
}
