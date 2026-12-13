package t3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1268a extends AbstractC1390a {
    public static final Parcelable.Creator<C1268a> CREATOR = new C1270c(0);

    /* renamed from: a, reason: collision with root package name */
    public final Intent f16255a;

    public C1268a(Intent intent) {
        this.f16255a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f16255a, i9, false);
        p8.a.S(R8, parcel);
    }
}
