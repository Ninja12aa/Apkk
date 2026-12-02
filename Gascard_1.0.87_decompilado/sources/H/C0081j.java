package H;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0081j {

    /* renamed from: a, reason: collision with root package name */
    public final Y f1331a;

    /* renamed from: b, reason: collision with root package name */
    public final List f1332b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1333c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1334d;

    /* renamed from: e, reason: collision with root package name */
    public final B.E f1335e;

    public C0081j(Y y2, List list, int i6, int i7, B.E e5) {
        this.f1331a = y2;
        this.f1332b = list;
        this.f1333c = i6;
        this.f1334d = i7;
        this.f1335e = e5;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [H.i, java.lang.Object] */
    public static C0079i a(Y y2) {
        ?? obj = new Object();
        if (y2 != null) {
            obj.f1326H = y2;
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                obj.f1327L = list;
                obj.f1328M = -1;
                obj.f1329Q = -1;
                obj.f1330X = B.E.f107d;
                return obj;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }
        throw new NullPointerException("Null surface");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0081j) {
                C0081j c0081j = (C0081j) obj;
                if (this.f1331a.equals(c0081j.f1331a) && this.f1332b.equals(c0081j.f1332b) && this.f1333c == c0081j.f1333c && this.f1334d == c0081j.f1334d && this.f1335e.equals(c0081j.f1335e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((this.f1331a.hashCode() ^ 1000003) * 1000003) ^ this.f1332b.hashCode()) * (-721379959)) ^ this.f1333c) * 1000003) ^ this.f1334d) * 1000003) ^ this.f1335e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.f1331a + ", sharedSurfaces=" + this.f1332b + ", physicalCameraId=null, mirrorMode=" + this.f1333c + ", surfaceGroupId=" + this.f1334d + ", dynamicRange=" + this.f1335e + "}";
    }
}
