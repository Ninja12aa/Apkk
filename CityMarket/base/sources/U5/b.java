package U5;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p243p5.o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p291s5.a implements o {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f8323c;

    public b() {
        this(2, 0, null);
    }

    public b(int i10, int i11, Intent intent) {
        this.f8321a = i10;
        this.f8322b = i11;
        this.f8323c = intent;
    }

    @Override // p243p5.o
    public final Status q() {
        return this.f8322b == 0 ? Status.f17118e : Status.f17121h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f8321a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f8322b);
        p291s5.c.i(parcel, 3, this.f8323c, i10);
        p291s5.c.q(iP, parcel);
    }
}
