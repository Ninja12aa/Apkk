package e5;

import java.util.ArrayList;
import java.util.HashMap;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11622a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f11623b;

    public r(ArrayList arrayList, HashMap hashMap) {
        this.f11622a = arrayList;
        this.f11623b = hashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f11622a.equals(rVar.f11622a)) {
            return this.f11623b.equals(rVar.f11623b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11623b.hashCode() + (this.f11622a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC1195i.o(this.f11622a) + " (params: " + this.f11623b + ")";
    }
}
