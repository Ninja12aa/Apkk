package M4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f2188a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2189b;

    public q(String str, List list) {
        this.f2188a = str;
        this.f2189b = list == null ? new ArrayList() : list;
    }

    public static Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            for (int i6 = 0; i6 < list.size(); i6++) {
                bArr[i6] = (byte) ((Integer) list.get(i6)).intValue();
            }
            return bArr;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        String str = qVar.f2188a;
        List list = qVar.f2189b;
        String str2 = this.f2188a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        List list2 = this.f2189b;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i6 = 0; i6 < list2.size(); i6++) {
            if ((list2.get(i6) instanceof byte[]) && (list.get(i6) instanceof byte[])) {
                if (!Arrays.equals((byte[]) list2.get(i6), (byte[]) list.get(i6))) {
                    return false;
                }
            } else if (!list2.get(i6).equals(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f2188a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2188a);
        List list = this.f2189b;
        if (list != null && !list.isEmpty()) {
            str = " " + list;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
