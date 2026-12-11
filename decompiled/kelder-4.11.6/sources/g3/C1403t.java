package g3;

import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;

/* renamed from: g3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1403t extends G2.a implements Iterable {
    public static final Parcelable.Creator<C1403t> CREATOR = new b3.j(29);

    /* renamed from: S, reason: collision with root package name */
    public final Bundle f9763S;

    public C1403t(Bundle bundle) {
        this.f9763S = bundle;
    }

    public final Object a(String str) {
        return this.f9763S.get(str);
    }

    public final Double b() {
        return Double.valueOf(this.f9763S.getDouble("value"));
    }

    public final String c() {
        return this.f9763S.getString(FirebaseAnalytics.Param.CURRENCY);
    }

    public final Bundle f() {
        return new Bundle(this.f9763S);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1400s(this);
    }

    public final String toString() {
        return this.f9763S.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.a(parcel, 2, f());
        AbstractC0359z.m(parcel, l6);
    }
}
