package B;

import H.C0077h;
import java.util.ArrayList;
import m0.AbstractC1394c;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031t {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f304a;

    /* renamed from: b, reason: collision with root package name */
    public final C0077h f305b;

    public C0031t(ArrayList arrayList, C0077h c0077h) {
        this.f304a = arrayList;
        this.f305b = c0077h;
        AbstractC1394c.a("Camera ID set cannot be empty.", !arrayList.isEmpty());
    }

    public final String a() {
        ArrayList arrayList = this.f304a;
        boolean z3 = true;
        if (arrayList.size() != 1) {
            z3 = false;
        }
        AbstractC1394c.f("getInternalId() is only available for single-camera identifiers.", z3);
        return (String) AbstractC1729h.n(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0031t) {
                C0031t c0031t = (C0031t) obj;
                if (!this.f304a.equals(c0031t.f304a) || !G5.i.a(this.f305b, c0031t.f305b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f304a.hashCode() * 31;
        C0077h c0077h = this.f305b;
        if (c0077h != null) {
            i6 = c0077h.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0029, code lost:
    
        if (r1 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraIdentifier{cameraIds=");
        sb.append(AbstractC1729h.q(this.f304a, ",", null, null, null, 62));
        C0077h c0077h = this.f305b;
        if (c0077h != null) {
            str = ", compatId=" + c0077h;
        }
        str = "";
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
