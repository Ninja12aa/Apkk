package X5;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: renamed from: X5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1269i extends p291s5.a implements InterfaceC1261a {

    @NonNull
    public static final Parcelable.Creator<C1269i> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1263c f9485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UserAddress f9486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1271k f9487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f9489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f9491h;

    private C1269i() {
    }

    public C1269i(String str, C1263c c1263c, UserAddress userAddress, C1271k c1271k, String str2, Bundle bundle, String str3, Bundle bundle2) {
        this.f9484a = str;
        this.f9485b = c1263c;
        this.f9486c = userAddress;
        this.f9487d = c1271k;
        this.f9488e = str2;
        this.f9489f = bundle;
        this.f9490g = str3;
        this.f9491h = bundle2;
    }

    @Override // X5.InterfaceC1261a
    public final void d(@NonNull Intent intent) {
        Parcel parcelObtain = Parcel.obtain();
        writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent.putExtra("com.google.android.gms.wallet.PaymentData", bArrMarshall);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f9484a);
        p291s5.c.i(parcel, 2, this.f9485b, i10);
        p291s5.c.i(parcel, 3, this.f9486c, i10);
        p291s5.c.i(parcel, 4, this.f9487d, i10);
        p291s5.c.j(parcel, 5, this.f9488e);
        p291s5.c.a(parcel, 6, this.f9489f);
        p291s5.c.j(parcel, 7, this.f9490g);
        p291s5.c.a(parcel, 8, this.f9491h);
        p291s5.c.q(iP, parcel);
    }
}
