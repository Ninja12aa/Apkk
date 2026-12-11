package Y2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class O7 implements N7 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4558a;

    public O7(Context context, M7 m7) {
        ArrayList arrayList = new ArrayList();
        this.f4558a = arrayList;
        m7.getClass();
        arrayList.add(new V7(context, m7));
    }

    @Override // Y2.N7
    public final void a(B4.a aVar) {
        Iterator it = this.f4558a.iterator();
        while (it.hasNext()) {
            ((N7) it.next()).a(aVar);
        }
    }
}
