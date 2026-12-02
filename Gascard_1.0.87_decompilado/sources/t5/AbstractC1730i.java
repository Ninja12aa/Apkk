package t5;

import O2.U7;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1730i extends U7 {
    public static ArrayList b(Object... objArr) {
        G5.i.f("elements", objArr);
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new C1726e(objArr, true));
    }

    public static int c(List list) {
        G5.i.f("<this>", list);
        return list.size() - 1;
    }

    public static List d(Object... objArr) {
        if (objArr.length > 0) {
            return AbstractC1728g.a(objArr);
        }
        return p.f13078H;
    }

    public static ArrayList e(Object... objArr) {
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new C1726e(objArr, true));
    }
}
