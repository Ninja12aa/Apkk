package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u.W;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final s f12283a;

    public t(ArrayList arrayList, G.k kVar, W w3) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f12283a = new r(arrayList, kVar, w3);
        } else {
            this.f12283a = new q(arrayList, kVar, w3);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((i) it.next()).f12266a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        return this.f12283a.equals(((t) obj).f12283a);
    }

    public final int hashCode() {
        return this.f12283a.hashCode();
    }
}
