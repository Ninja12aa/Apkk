package u;

import D.C0091l;
import D.Q0;
import D.a1;
import android.util.Size;
import java.util.ArrayList;

/* renamed from: u.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1761c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11932a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f11933b;

    /* renamed from: c, reason: collision with root package name */
    public final Q0 f11934c;

    /* renamed from: d, reason: collision with root package name */
    public final a1 f11935d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f11936e;

    /* renamed from: f, reason: collision with root package name */
    public final C0091l f11937f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f11938g;

    public C1761c(String str, Class cls, Q0 q0, a1 a1Var, Size size, C0091l c0091l, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f11932a = str;
        this.f11933b = cls;
        if (q0 == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f11934c = q0;
        if (a1Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f11935d = a1Var;
        this.f11936e = size;
        this.f11937f = c0091l;
        this.f11938g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1761c)) {
            return false;
        }
        C1761c c1761c = (C1761c) obj;
        if (!this.f11932a.equals(c1761c.f11932a) || !this.f11933b.equals(c1761c.f11933b) || !this.f11934c.equals(c1761c.f11934c) || !this.f11935d.equals(c1761c.f11935d)) {
            return false;
        }
        Size size = c1761c.f11936e;
        Size size2 = this.f11936e;
        if (size2 == null) {
            if (size != null) {
                return false;
            }
        } else if (!size2.equals(size)) {
            return false;
        }
        C0091l c0091l = c1761c.f11937f;
        C0091l c0091l2 = this.f11937f;
        if (c0091l2 == null) {
            if (c0091l != null) {
                return false;
            }
        } else if (!c0091l2.equals(c0091l)) {
            return false;
        }
        ArrayList arrayList = c1761c.f11938g;
        ArrayList arrayList2 = this.f11938g;
        return arrayList2 == null ? arrayList == null : arrayList2.equals(arrayList);
    }

    public final int hashCode() {
        int hashCode = (((((((this.f11932a.hashCode() ^ 1000003) * 1000003) ^ this.f11933b.hashCode()) * 1000003) ^ this.f11934c.hashCode()) * 1000003) ^ this.f11935d.hashCode()) * 1000003;
        Size size = this.f11936e;
        int hashCode2 = (hashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        C0091l c0091l = this.f11937f;
        int hashCode3 = (hashCode2 ^ (c0091l == null ? 0 : c0091l.hashCode())) * 1000003;
        ArrayList arrayList = this.f11938g;
        return hashCode3 ^ (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.f11932a + ", useCaseType=" + this.f11933b + ", sessionConfig=" + this.f11934c + ", useCaseConfig=" + this.f11935d + ", surfaceResolution=" + this.f11936e + ", streamSpec=" + this.f11937f + ", captureTypes=" + this.f11938g + "}";
    }
}
