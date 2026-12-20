package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C> CREATOR = new L();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B f6202e;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f6203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f6206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final B f6207e;

        private a() {
            throw null;
        }

        public a(@NonNull C c10) {
            this.f6203a = c10.f6198a;
            Pair pair = new Pair(Integer.valueOf(c10.f6199b), Integer.valueOf(c10.f6200c));
            this.f6204b = ((Integer) pair.first).intValue();
            this.f6205c = ((Integer) pair.second).intValue();
            this.f6206d = c10.f6201d;
            this.f6207e = c10.f6202e;
        }

        public /* synthetic */ a(K k10) {
        }
    }

    public C(float f10, int i10, int i11, boolean z10, B b10) {
        this.f6198a = f10;
        this.f6199b = i10;
        this.f6200c = i11;
        this.f6201d = z10;
        this.f6202e = b10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeFloat(this.f6198a);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f6199b);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f6200c);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f6201d ? 1 : 0);
        p291s5.c.i(parcel, 6, this.f6202e, i10);
        p291s5.c.q(iP, parcel);
    }
}
