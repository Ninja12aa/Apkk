package U;

import G2.l;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4292a;

    public a(ArrayList arrayList) {
        this.f4292a = arrayList;
    }

    @Override // U.d
    public final l a(SessionConfiguration sessionConfiguration) {
        Iterator it = this.f4292a.iterator();
        while (it.hasNext()) {
            l a6 = ((d) it.next()).a(sessionConfiguration);
            if (a6.f1110H != 0) {
                return a6;
            }
        }
        return new l(0);
    }
}
