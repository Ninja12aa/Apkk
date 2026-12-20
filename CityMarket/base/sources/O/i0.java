package O;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5371a;

    public i0(List<e0> list) {
        this.f5371a = new ArrayList(list);
    }

    public static String d(i0 i0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = i0Var.f5371a.iterator();
        while (it.hasNext()) {
            arrayList.add(((e0) it.next()).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public final boolean a(Class<? extends e0> cls) {
        Iterator it = this.f5371a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((e0) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final <T extends e0> T b(Class<T> cls) {
        for (T t10 : this.f5371a) {
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    public final ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (e0 e0Var : this.f5371a) {
            if (cls.isAssignableFrom(e0Var.getClass())) {
                arrayList.add(e0Var);
            }
        }
        return arrayList;
    }
}
