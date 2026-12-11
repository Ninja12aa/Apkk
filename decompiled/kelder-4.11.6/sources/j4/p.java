package j4;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f10353a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10354b;

    public p(String str, List list) {
        this.f10353a = str;
        this.f10354b = list == null ? new ArrayList() : list;
    }

    public static Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        byte[] bArr = new byte[list.size()];
        for (int i5 = 0; i5 < list.size(); i5++) {
            bArr[i5] = (byte) ((Integer) list.get(i5)).intValue();
        }
        return bArr;
    }

    public final Object[] a() {
        ArrayList arrayList = new ArrayList();
        List list = this.f10354b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(b(it.next()));
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        String str = this.f10353a;
        if (str != null) {
            if (!str.equals(pVar.f10353a)) {
                return false;
            }
        } else if (pVar.f10353a != null) {
            return false;
        }
        List list = this.f10354b;
        if (list.size() != pVar.f10354b.size()) {
            return false;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            boolean z2 = list.get(i5) instanceof byte[];
            List list2 = pVar.f10354b;
            if (z2 && (list2.get(i5) instanceof byte[])) {
                if (!Arrays.equals((byte[]) list.get(i5), (byte[]) list2.get(i5))) {
                    return false;
                }
            } else if (!list.get(i5).equals(list2.get(i5))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f10353a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10353a);
        List list = this.f10354b;
        if (list == null || list.isEmpty()) {
            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } else {
            str = " " + list;
        }
        sb.append(str);
        return sb.toString();
    }
}
