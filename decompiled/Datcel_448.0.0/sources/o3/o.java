package o3;

import J3.C0120x;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class o extends AbstractC1390a {
    public static final Parcelable.Creator<o> CREATOR = new s(2);

    /* renamed from: a, reason: collision with root package name */
    public final String f14600a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14601b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14602c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14603d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f14604e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14605f;

    /* renamed from: t, reason: collision with root package name */
    public final String f14606t;

    /* renamed from: u, reason: collision with root package name */
    public final String f14607u;

    /* renamed from: v, reason: collision with root package name */
    public final C0120x f14608v;

    public o(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, C0120x c0120x) {
        D.g(str);
        this.f14600a = str;
        this.f14601b = str2;
        this.f14602c = str3;
        this.f14603d = str4;
        this.f14604e = uri;
        this.f14605f = str5;
        this.f14606t = str6;
        this.f14607u = str7;
        this.f14608v = c0120x;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return D.j(this.f14600a, oVar.f14600a) && D.j(this.f14601b, oVar.f14601b) && D.j(this.f14602c, oVar.f14602c) && D.j(this.f14603d, oVar.f14603d) && D.j(this.f14604e, oVar.f14604e) && D.j(this.f14605f, oVar.f14605f) && D.j(this.f14606t, oVar.f14606t) && D.j(this.f14607u, oVar.f14607u) && D.j(this.f14608v, oVar.f14608v);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14600a, this.f14601b, this.f14602c, this.f14603d, this.f14604e, this.f14605f, this.f14606t, this.f14607u, this.f14608v});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f14600a, false);
        p8.a.L(parcel, 2, this.f14601b, false);
        p8.a.L(parcel, 3, this.f14602c, false);
        p8.a.L(parcel, 4, this.f14603d, false);
        p8.a.K(parcel, 5, this.f14604e, i9, false);
        p8.a.L(parcel, 6, this.f14605f, false);
        p8.a.L(parcel, 7, this.f14606t, false);
        p8.a.L(parcel, 8, this.f14607u, false);
        p8.a.K(parcel, 9, this.f14608v, i9, false);
        p8.a.S(R8, parcel);
    }
}
