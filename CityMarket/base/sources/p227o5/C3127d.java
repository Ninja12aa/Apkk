package p227o5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;
import p275r5.C3246o;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: o5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3127d extends a {

    @NonNull
    public static final Parcelable.Creator<C3127d> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f33896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33898d;

    public C3127d(@NonNull String str, int i10, long j10) {
        this(str, i10, j10, false);
    }

    public C3127d(@NonNull String str, int i10, long j10, boolean z10) {
        this.f33895a = str;
        this.f33896b = i10;
        this.f33897c = j10;
        this.f33898d = z10;
    }

    public C3127d(@NonNull String str, long j10) {
        this(str, -1, j10, false);
    }

    public C3127d(@NonNull String str, long j10, boolean z10) {
        this(str, -1, j10, z10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3127d) {
            C3127d c3127d = (C3127d) obj;
            if (C3246o.a(this.f33895a, c3127d.f33895a) && t() == c3127d.t() && this.f33898d == c3127d.f33898d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f33895a, Long.valueOf(t()), Boolean.valueOf(this.f33898d)});
    }

    public final long t() {
        long j10 = this.f33897c;
        return j10 == -1 ? this.f33896b : j10;
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f33895a, Constants.NAME);
        aVarB.a(Long.valueOf(t()), "version");
        aVarB.a(Boolean.valueOf(this.f33898d), "is_fully_rolled_out");
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 1, this.f33895a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f33896b);
        long jT = t();
        c.o(parcel, 3, 8);
        parcel.writeLong(jT);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f33898d ? 1 : 0);
        c.q(iP, parcel);
    }
}
