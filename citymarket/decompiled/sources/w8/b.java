package w8;

import aa.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n9.r;

/* loaded from: classes3.dex */
public abstract class b {
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List a(List list) {
        CharSequence G0;
        Integer valueOf;
        k.g(list, "receiver$0");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                throw new r("null cannot be cast to non-null type kotlin.CharSequence");
            }
            try {
                G0 = ha.r.G0(str);
                valueOf = Integer.valueOf(Integer.parseInt(G0.toString()));
            } catch (NumberFormatException unused) {
                valueOf = null;
            }
            if (valueOf == null) {
                arrayList.add(valueOf);
            }
            valueOf = null;
            if (valueOf == null) {
            }
        }
        return arrayList;
    }
}
