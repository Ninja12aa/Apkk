package O;

import java.util.List;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    private L() {
    }

    public static void a(List<K> list) throws K.a {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).d();
                i10++;
            } catch (K.a e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).b();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }
}
