package X2;

import java.util.List;

/* renamed from: X2.x2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0350x2 {
    public static final boolean a(Object[] objArr, int i5, int i6, List list) {
        if (i6 == list.size()) {
            for (int i7 = 0; i7 < i6; i7++) {
                if (kotlin.jvm.internal.l.a(objArr[i5 + i7], list.get(i7))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final String b(Object[] objArr, int i5, int i6, G4.f fVar) {
        StringBuilder sb = new StringBuilder((i6 * 3) + 2);
        sb.append("[");
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i5 + i7];
            if (obj == fVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "toString(...)");
        return sb2;
    }

    public static final void c(Object[] objArr, int i5, int i6) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        while (i5 < i6) {
            objArr[i5] = null;
            i5++;
        }
    }
}
