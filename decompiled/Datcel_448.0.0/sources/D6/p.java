package D6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f1596a;

    /* renamed from: b, reason: collision with root package name */
    public final List f1597b;

    public p(String str, List list) {
        this.f1596a = str;
        this.f1597b = list == null ? new ArrayList() : list;
    }

    public static Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        byte[] bArr = new byte[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            bArr[i9] = (byte) ((Integer) list.get(i9)).intValue();
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        String str = this.f1596a;
        if (str != null) {
            if (!str.equals(pVar.f1596a)) {
                return false;
            }
        } else if (pVar.f1596a != null) {
            return false;
        }
        List list = this.f1597b;
        if (list.size() != pVar.f1597b.size()) {
            return false;
        }
        for (int i9 = 0; i9 < list.size(); i9++) {
            boolean z8 = list.get(i9) instanceof byte[];
            List list2 = pVar.f1597b;
            if (z8 && (list2.get(i9) instanceof byte[])) {
                if (!Arrays.equals((byte[]) list.get(i9), (byte[]) list2.get(i9))) {
                    return false;
                }
            } else if (!list.get(i9).equals(list2.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f1596a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1596a);
        List list = this.f1597b;
        if (list == null || list.isEmpty()) {
            str = StringUtils.EMPTY;
        } else {
            str = StringUtils.SPACE + list;
        }
        sb.append(str);
        return sb.toString();
    }
}
