package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f10236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public final g f10237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public final g f10238e;

    public h() {
    }

    public h(String str, String str2, f fVar, g gVar, g gVar2) {
        this.f10234a = str;
        this.f10235b = str2;
        this.f10236c = fVar;
        this.f10237d = gVar;
        this.f10238e = gVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f10234a);
        p291s5.c.j(parcel, 3, this.f10235b);
        p291s5.c.i(parcel, 4, this.f10236c, i10);
        p291s5.c.i(parcel, 5, this.f10237d, i10);
        p291s5.c.i(parcel, 6, this.f10238e, i10);
        p291s5.c.q(iP, parcel);
    }
}
