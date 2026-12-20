package Q;

import O.l0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: SessionProcessorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    private p() {
    }

    public static boolean a(l0 l0Var, int... iArr) {
        if (l0Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return Collections.emptySet().containsAll(arrayList);
    }
}
