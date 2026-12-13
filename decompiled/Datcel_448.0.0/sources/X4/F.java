package X4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class F extends AbstractC1390a {
    public static final Parcelable.Creator<F> CREATOR = new I(8);

    /* renamed from: a, reason: collision with root package name */
    public final String f7487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7488b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7489c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7490d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f7491e;

    public F(String str, String str2, boolean z8, boolean z9) {
        this.f7487a = str;
        this.f7488b = str2;
        this.f7489c = z8;
        this.f7490d = z9;
        this.f7491e = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 2, this.f7487a, false);
        p8.a.L(parcel, 3, this.f7488b, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f7489c ? 1 : 0);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f7490d ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
