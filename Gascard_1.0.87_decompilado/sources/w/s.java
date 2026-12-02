package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u.J;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final r f13876a;

    public s(int i6, ArrayList arrayList, J.i iVar, J j) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f13876a = new q(i6, arrayList, iVar, j);
        } else {
            this.f13876a = new p(i6, arrayList, iVar, j);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((h) it.next()).f13858a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        return this.f13876a.equals(((s) obj).f13876a);
    }

    public final int hashCode() {
        return this.f13876a.hashCode();
    }
}
