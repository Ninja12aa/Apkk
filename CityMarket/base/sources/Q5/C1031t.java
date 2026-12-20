package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: renamed from: Q5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1031t extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1031t> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f6284c;

    /* JADX INFO: renamed from: Q5.t$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6285a = -1424587;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6286b = -3857889;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f6287c = new b(-5041134);
    }

    /* JADX INFO: renamed from: Q5.t$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static class b extends p291s5.a {

        @NonNull
        public static final Parcelable.Creator<b> CREATOR = new V();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1015c f6289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6291d;

        public b(int i10) {
            this.f6291d = -16777216;
            this.f6290c = i10;
        }

        public b(C1015c c1015c) {
            this.f6290c = -5041134;
            this.f6291d = -16777216;
            this.f6289b = c1015c;
        }

        public b(@NonNull String str) {
            this(str, -16777216);
        }

        public b(@NonNull String str, int i10) {
            this.f6290c = -5041134;
            this.f6288a = str;
            this.f6291d = i10;
        }

        public b(String str, IBinder iBinder, int i10, int i11) {
            this.f6290c = -5041134;
            this.f6291d = -16777216;
            this.f6288a = str;
            this.f6289b = iBinder == null ? null : new C1015c(A5.b.a.M3(iBinder));
            this.f6290c = i10;
            this.f6291d = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f6290c != bVar.f6290c || !Objects.equals(this.f6288a, bVar.f6288a) || this.f6291d != bVar.f6291d) {
                return false;
            }
            C1015c c1015c = bVar.f6289b;
            C1015c c1015c2 = this.f6289b;
            if ((c1015c2 == null && c1015c != null) || (c1015c2 != null && c1015c == null)) {
                return false;
            }
            if (c1015c2 == null || c1015c == null) {
                return true;
            }
            return Objects.equals(A5.c.T3(c1015c2.f6227a), A5.c.T3(c1015c.f6227a));
        }

        public final int hashCode() {
            return Objects.hash(this.f6288a, this.f6289b, Integer.valueOf(this.f6290c));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int iP = p291s5.c.p(20293, parcel);
            p291s5.c.j(parcel, 2, this.f6288a);
            C1015c c1015c = this.f6289b;
            p291s5.c.e(parcel, 3, c1015c == null ? null : c1015c.f6227a.asBinder());
            p291s5.c.o(parcel, 4, 4);
            parcel.writeInt(this.f6290c);
            p291s5.c.o(parcel, 5, 4);
            parcel.writeInt(this.f6291d);
            p291s5.c.q(iP, parcel);
        }
    }

    public C1031t(int i10, int i11, b bVar) {
        this.f6282a = i10;
        this.f6283b = i11;
        this.f6284c = bVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f6282a);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f6283b);
        p291s5.c.i(parcel, 4, this.f6284c, i10);
        p291s5.c.q(iP, parcel);
    }
}
