package p323u5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f36529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f36530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36531e;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {
        public a(long j10, long j11) {
            if (j11 == 0) {
                throw new IllegalArgumentException("Given Long is zero");
            }
        }
    }

    public f(int i10, int i11, Long l9, Long l10, int i12) {
        this.f36527a = i10;
        this.f36528b = i11;
        this.f36529c = l9;
        this.f36530d = l10;
        this.f36531e = i12;
        if (l9 == null || l10 == null || l10.longValue() == 0) {
            return;
        }
        new a(l9.longValue(), l10.longValue());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f36527a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f36528b);
        c.h(parcel, 3, this.f36529c);
        c.h(parcel, 4, this.f36530d);
        c.o(parcel, 5, 4);
        parcel.writeInt(this.f36531e);
        c.q(iP, parcel);
    }
}
