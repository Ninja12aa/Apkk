package r1;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1633a implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final List f12486H;

    /* renamed from: L, reason: collision with root package name */
    public final Boolean f12487L;

    /* renamed from: M, reason: collision with root package name */
    public final String f12488M;

    /* renamed from: Q, reason: collision with root package name */
    public final List f12489Q;

    public C1633a(List list, Boolean bool, String str, List list2) {
        this.f12486H = list;
        this.f12487L = bool;
        this.f12488M = str;
        this.f12489Q = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1633a.class == obj.getClass()) {
            C1633a c1633a = (C1633a) obj;
            List list = c1633a.f12489Q;
            String str = c1633a.f12488M;
            Boolean bool = c1633a.f12487L;
            List list2 = c1633a.f12486H;
            List list3 = this.f12486H;
            if (list3 == null ? list2 != null : !list3.equals(list2)) {
                return false;
            }
            Boolean bool2 = this.f12487L;
            if (bool2 == null ? bool != null : !bool2.equals(bool)) {
                return false;
            }
            String str2 = this.f12488M;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            List list4 = this.f12489Q;
            if (list4 != null) {
                return list4.equals(list);
            }
            if (list == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        List list = this.f12486H;
        if (list != null) {
            i6 = list.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = i6 * 31;
        Boolean bool = this.f12487L;
        if (bool != null) {
            i7 = bool.hashCode();
        } else {
            i7 = 0;
        }
        int i11 = (i10 + i7) * 31;
        String str = this.f12488M;
        if (str != null) {
            i8 = str.hashCode();
        } else {
            i8 = 0;
        }
        int i12 = (i11 + i8) * 31;
        List list2 = this.f12489Q;
        if (list2 != null) {
            i9 = list2.hashCode();
        }
        return i12 + i9;
    }
}
