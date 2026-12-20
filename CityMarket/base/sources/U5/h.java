package U5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;
import p243p5.o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p291s5.a implements o {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8325b;

    public h(List list, String str) {
        this.f8324a = list;
        this.f8325b = str;
    }

    @Override // p243p5.o
    public final Status q() {
        return this.f8325b != null ? Status.f17118e : Status.f17121h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.l(parcel, 1, this.f8324a);
        p291s5.c.j(parcel, 2, this.f8325b);
        p291s5.c.q(iP, parcel);
    }
}
