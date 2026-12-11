package Y2;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class V {
    public static List a(List list) {
        return list instanceof n3.h ? ((n3.h) list).s() : list instanceof n3.t ? ((n3.t) list).f11378S : list instanceof RandomAccess ? new n3.r(list) : new n3.t(list);
    }
}
