package p211n5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: n5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3116d extends a {

    @NonNull
    public static final Parcelable.Creator<C3116d> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33625g;

    public C3116d(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, int i10, @NonNull String str6) {
        this.f33619a = str;
        this.f33620b = str2;
        this.f33621c = str3;
        this.f33622d = str4;
        this.f33623e = str5;
        this.f33624f = i10;
        this.f33625g = str6;
    }

    public C3116d(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        this.f33619a = str;
        this.f33620b = str2;
        this.f33621c = str3;
        this.f33622d = str4;
        this.f33623e = str5;
        this.f33625g = str6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 1, this.f33619a);
        c.j(parcel, 2, this.f33620b);
        c.j(parcel, 3, this.f33621c);
        c.j(parcel, 4, this.f33622d);
        c.j(parcel, 5, this.f33623e);
        int i11 = this.f33624f;
        c.o(parcel, 6, 4);
        parcel.writeInt(i11);
        c.j(parcel, 7, this.f33625g);
        c.q(iP, parcel);
    }
}
