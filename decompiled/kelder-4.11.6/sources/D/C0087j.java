package D;

import java.util.Collections;
import java.util.List;

/* renamed from: D.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087j {

    /* renamed from: a, reason: collision with root package name */
    public final X f1123a;

    /* renamed from: b, reason: collision with root package name */
    public final List f1124b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1125c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1126d;

    /* renamed from: e, reason: collision with root package name */
    public final B.E f1127e;

    public C0087j(X x6, List list, int i5, int i6, B.E e6) {
        this.f1123a = x6;
        this.f1124b = list;
        this.f1125c = i5;
        this.f1126d = i6;
        this.f1127e = e6;
    }

    public static C.l a(X x6) {
        C.l lVar = new C.l();
        if (x6 == null) {
            throw new NullPointerException("Null surface");
        }
        lVar.f430T = x6;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            throw new NullPointerException("Null sharedSurfaces");
        }
        lVar.f431U = list;
        lVar.f432V = -1;
        lVar.f429S = -1;
        lVar.f433W = B.E.f71d;
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0087j)) {
            return false;
        }
        C0087j c0087j = (C0087j) obj;
        return this.f1123a.equals(c0087j.f1123a) && this.f1124b.equals(c0087j.f1124b) && this.f1125c == c0087j.f1125c && this.f1126d == c0087j.f1126d && this.f1127e.equals(c0087j.f1127e);
    }

    public final int hashCode() {
        return ((((((((this.f1123a.hashCode() ^ 1000003) * 1000003) ^ this.f1124b.hashCode()) * (-721379959)) ^ this.f1125c) * 1000003) ^ this.f1126d) * 1000003) ^ this.f1127e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.f1123a + ", sharedSurfaces=" + this.f1124b + ", physicalCameraId=null, mirrorMode=" + this.f1125c + ", surfaceGroupId=" + this.f1126d + ", dynamicRange=" + this.f1127e + "}";
    }
}
