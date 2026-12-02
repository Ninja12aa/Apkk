package O2;

import B.C0032u;
import B.C0034w;
import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Iterator;
import u.C1753m;
import v.C1821a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.a8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0163a8 {
    public static String a(v.p pVar, Integer num, ArrayList arrayList) {
        if (num != null && arrayList.contains("0") && arrayList.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) pVar.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
                return null;
            }
            if (num.intValue() == 0 && ((Integer) pVar.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
            return null;
        }
        return null;
    }

    public static ArrayList b(C1753m c1753m, C0032u c0032u, ArrayList arrayList) {
        String str;
        try {
            ArrayList arrayList2 = new ArrayList();
            if (c0032u == null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) it.next());
                }
            } else {
                try {
                    str = a(c1753m.f13319e, c0032u.b(), arrayList);
                } catch (IllegalStateException unused) {
                    str = null;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (!str2.equals(str)) {
                        arrayList3.add(c1753m.d(str2));
                    }
                }
                Iterator it3 = c0032u.a(arrayList3).iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((H.C) it3.next()).d());
                }
            }
            return arrayList2;
        } catch (C0034w e5) {
            throw new Exception(e5);
        } catch (C1821a e6) {
            throw new Exception(new Exception(e6));
        }
    }
}
