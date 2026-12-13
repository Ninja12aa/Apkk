package v0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import y0.AbstractC1527v;

/* renamed from: v0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1369l implements Comparator, Parcelable {
    public static final Parcelable.Creator<C1369l> CREATOR = new C1367j(0);

    /* renamed from: a, reason: collision with root package name */
    public final C1368k[] f16901a;

    /* renamed from: b, reason: collision with root package name */
    public int f16902b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16903c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16904d;

    public C1369l(String str, ArrayList arrayList) {
        this(str, false, (C1368k[]) arrayList.toArray(new C1368k[0]));
    }

    public final C1369l a(String str) {
        return Objects.equals(this.f16903c, str) ? this : new C1369l(str, false, this.f16901a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1368k c1368k = (C1368k) obj;
        C1368k c1368k2 = (C1368k) obj2;
        UUID uuid = AbstractC1363f.f16879a;
        return uuid.equals(c1368k.f16897b) ? uuid.equals(c1368k2.f16897b) ? 0 : 1 : c1368k.f16897b.compareTo(c1368k2.f16897b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1369l.class == obj.getClass()) {
            C1369l c1369l = (C1369l) obj;
            if (Objects.equals(this.f16903c, c1369l.f16903c) && Arrays.equals(this.f16901a, c1369l.f16901a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f16902b == 0) {
            String str = this.f16903c;
            this.f16902b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f16901a);
        }
        return this.f16902b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f16903c);
        parcel.writeTypedArray(this.f16901a, 0);
    }

    public C1369l(C1368k... c1368kArr) {
        this(null, true, c1368kArr);
    }

    public C1369l(String str, boolean z8, C1368k... c1368kArr) {
        this.f16903c = str;
        c1368kArr = z8 ? (C1368k[]) c1368kArr.clone() : c1368kArr;
        this.f16901a = c1368kArr;
        this.f16904d = c1368kArr.length;
        Arrays.sort(c1368kArr, this);
    }

    public C1369l(Parcel parcel) {
        this.f16903c = parcel.readString();
        C1368k[] c1368kArr = (C1368k[]) parcel.createTypedArray(C1368k.CREATOR);
        String str = AbstractC1527v.f17731a;
        this.f16901a = c1368kArr;
        this.f16904d = c1368kArr.length;
    }
}
