package p339v5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p243p5.j;
import p275r5.C3246o;
import p275r5.C3247p;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class a extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f36630e = e.f36636a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36634d;

    public a(@NonNull List list, boolean z10, String str, String str2) {
        C3247p.h(list);
        this.f36631a = list;
        this.f36632b = z10;
        this.f36633c = str;
        this.f36634d = str2;
    }

    public static a t(List list, boolean z10) {
        TreeSet treeSet = new TreeSet(f36630e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((j) it.next()).getOptionalFeatures());
        }
        return new a(new ArrayList(treeSet), z10, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f36632b == aVar.f36632b && C3246o.a(this.f36631a, aVar.f36631a) && C3246o.a(this.f36633c, aVar.f36633c) && C3246o.a(this.f36634d, aVar.f36634d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f36632b), this.f36631a, this.f36633c, this.f36634d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.n(parcel, 1, this.f36631a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f36632b ? 1 : 0);
        c.j(parcel, 3, this.f36633c);
        c.j(parcel, 4, this.f36634d);
        c.q(iP, parcel);
    }
}
