package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class f extends AbstractC1390a {
    public static final Parcelable.Creator<f> CREATOR = new com.google.android.material.datepicker.n(20);

    /* renamed from: a, reason: collision with root package name */
    public final e f14580a;

    /* renamed from: b, reason: collision with root package name */
    public final b f14581b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14582c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14583d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14584e;

    /* renamed from: f, reason: collision with root package name */
    public final d f14585f;

    /* renamed from: t, reason: collision with root package name */
    public final c f14586t;

    public f(e eVar, b bVar, String str, boolean z8, int i9, d dVar, c cVar) {
        D.g(eVar);
        this.f14580a = eVar;
        D.g(bVar);
        this.f14581b = bVar;
        this.f14582c = str;
        this.f14583d = z8;
        this.f14584e = i9;
        this.f14585f = dVar == null ? new d(false, null, null) : dVar;
        this.f14586t = cVar == null ? new c(null, false) : cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return D.j(this.f14580a, fVar.f14580a) && D.j(this.f14581b, fVar.f14581b) && D.j(this.f14585f, fVar.f14585f) && D.j(this.f14586t, fVar.f14586t) && D.j(this.f14582c, fVar.f14582c) && this.f14583d == fVar.f14583d && this.f14584e == fVar.f14584e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14580a, this.f14581b, this.f14585f, this.f14586t, this.f14582c, Boolean.valueOf(this.f14583d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f14580a, i9, false);
        p8.a.K(parcel, 2, this.f14581b, i9, false);
        p8.a.L(parcel, 3, this.f14582c, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f14583d ? 1 : 0);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f14584e);
        p8.a.K(parcel, 6, this.f14585f, i9, false);
        p8.a.K(parcel, 7, this.f14586t, i9, false);
        p8.a.S(R8, parcel);
    }
}
