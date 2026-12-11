package X2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class L4 implements K4 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3682a;

    public L4(Context context, J4 j42) {
        ArrayList arrayList = new ArrayList();
        this.f3682a = arrayList;
        j42.getClass();
        arrayList.add(new N4(context, j42));
    }

    @Override // X2.K4
    public final void a(U.g gVar) {
        Iterator it = this.f3682a.iterator();
        while (it.hasNext()) {
            ((K4) it.next()).a(gVar);
        }
    }
}
