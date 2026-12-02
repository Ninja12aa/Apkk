package A2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import t2.InterfaceC1715k;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC1868a {
    public static final Parcelable.Creator<a> CREATOR = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final List f29H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f30L;

    /* renamed from: M, reason: collision with root package name */
    public final String f31M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f32Q;

    public a(ArrayList arrayList, boolean z3, String str, String str2) {
        v.g(arrayList);
        this.f29H = arrayList;
        this.f30L = z3;
        this.f31M = str;
        this.f32Q = str2;
    }

    public static a b(List list, boolean z3) {
        TreeSet treeSet = new TreeSet(b.f33a);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC1715k) it.next()).a());
        }
        return new a(new ArrayList(treeSet), z3, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f30L != aVar.f30L || !v.k(this.f29H, aVar.f29H) || !v.k(this.f31M, aVar.f31M) || !v.k(this.f32Q, aVar.f32Q)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f30L), this.f29H, this.f31M, this.f32Q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.j(parcel, 1, this.f29H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f30L ? 1 : 0);
        AbstractC0332r8.g(parcel, 3, this.f31M);
        AbstractC0332r8.g(parcel, 4, this.f32Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
