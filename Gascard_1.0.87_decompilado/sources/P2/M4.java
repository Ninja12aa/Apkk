package P2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M4 implements L4 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3438a;

    public M4(Context context, K4 k42) {
        ArrayList arrayList = new ArrayList();
        this.f3438a = arrayList;
        k42.getClass();
        arrayList.add(new O4(context, k42));
    }

    @Override // P2.L4
    public final void a(io.sentry.internal.debugmeta.b bVar) {
        Iterator it = this.f3438a.iterator();
        while (it.hasNext()) {
            ((L4) it.next()).a(bVar);
        }
    }
}
