package o3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1030a extends AbstractC1390a {
    public static final Parcelable.Creator<C1030a> CREATOR = new com.google.android.material.datepicker.n(19);

    /* renamed from: a, reason: collision with root package name */
    public final String f14561a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14562b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14563c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14564d;

    /* renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f14565e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f14566f;

    public C1030a(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f14561a = str;
        this.f14562b = str2;
        this.f14563c = str3;
        D.g(arrayList);
        this.f14564d = arrayList;
        this.f14566f = pendingIntent;
        this.f14565e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1030a)) {
            return false;
        }
        C1030a c1030a = (C1030a) obj;
        return D.j(this.f14561a, c1030a.f14561a) && D.j(this.f14562b, c1030a.f14562b) && D.j(this.f14563c, c1030a.f14563c) && D.j(this.f14564d, c1030a.f14564d) && D.j(this.f14566f, c1030a.f14566f) && D.j(this.f14565e, c1030a.f14565e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f14561a, this.f14562b, this.f14563c, this.f14564d, this.f14566f, this.f14565e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f14561a, false);
        p8.a.L(parcel, 2, this.f14562b, false);
        p8.a.L(parcel, 3, this.f14563c, false);
        p8.a.M(parcel, 4, this.f14564d);
        p8.a.K(parcel, 5, this.f14565e, i9, false);
        p8.a.K(parcel, 6, this.f14566f, i9, false);
        p8.a.S(R8, parcel);
    }
}
