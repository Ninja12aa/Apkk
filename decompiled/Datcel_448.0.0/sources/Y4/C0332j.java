package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import v3.AbstractC1390a;

/* renamed from: Y4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0332j extends AbstractC1390a {
    public static final Parcelable.Creator<C0332j> CREATOR = new C0325c(3);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7981a;

    /* renamed from: b, reason: collision with root package name */
    public final C0333k f7982b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7983c;

    /* renamed from: d, reason: collision with root package name */
    public final X4.K f7984d;

    /* renamed from: e, reason: collision with root package name */
    public final C0329g f7985e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f7986f;

    public C0332j(ArrayList arrayList, C0333k c0333k, String str, X4.K k2, C0329g c0329g, ArrayList arrayList2) {
        com.google.android.gms.common.internal.D.g(arrayList);
        this.f7981a = arrayList;
        com.google.android.gms.common.internal.D.g(c0333k);
        this.f7982b = c0333k;
        com.google.android.gms.common.internal.D.d(str);
        this.f7983c = str;
        this.f7984d = k2;
        this.f7985e = c0329g;
        com.google.android.gms.common.internal.D.g(arrayList2);
        this.f7986f = arrayList2;
    }

    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f7981a.iterator();
        while (it.hasNext()) {
            arrayList.add((X4.z) it.next());
        }
        Iterator it2 = this.f7986f.iterator();
        while (it2.hasNext()) {
            arrayList.add((X4.C) it2.next());
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.O(parcel, 1, this.f7981a, false);
        p8.a.K(parcel, 2, this.f7982b, i9, false);
        p8.a.L(parcel, 3, this.f7983c, false);
        p8.a.K(parcel, 4, this.f7984d, i9, false);
        p8.a.K(parcel, 5, this.f7985e, i9, false);
        p8.a.O(parcel, 6, this.f7986f, false);
        p8.a.S(R8, parcel);
    }
}
