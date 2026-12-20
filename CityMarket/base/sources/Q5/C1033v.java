package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Q5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1033v extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1033v> CREATOR = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f6303k;

    public C1033v() {
        this.f6295c = 10.0f;
        this.f6296d = -16777216;
        this.f6297e = 0;
        this.f6298f = 0.0f;
        this.f6299g = true;
        this.f6300h = false;
        this.f6301i = false;
        this.f6302j = 0;
        this.f6303k = null;
        this.f6293a = new ArrayList();
        this.f6294b = new ArrayList();
    }

    public C1033v(List list, List list2, float f10, int i10, int i11, float f11, boolean z10, boolean z11, boolean z12, int i12, List list3) {
        this.f6293a = list;
        this.f6294b = list2;
        this.f6295c = f10;
        this.f6296d = i10;
        this.f6297e = i11;
        this.f6298f = f11;
        this.f6299g = z10;
        this.f6300h = z11;
        this.f6301i = z12;
        this.f6302j = i12;
        this.f6303k = list3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 2, this.f6293a);
        List list = this.f6294b;
        if (list != null) {
            int iP2 = p291s5.c.p(3, parcel);
            parcel.writeList(list);
            p291s5.c.q(iP2, parcel);
        }
        float f10 = this.f6295c;
        p291s5.c.o(parcel, 4, 4);
        parcel.writeFloat(f10);
        int i11 = this.f6296d;
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(i11);
        int i12 = this.f6297e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(i12);
        float f11 = this.f6298f;
        p291s5.c.o(parcel, 7, 4);
        parcel.writeFloat(f11);
        boolean z10 = this.f6299g;
        p291s5.c.o(parcel, 8, 4);
        parcel.writeInt(z10 ? 1 : 0);
        boolean z11 = this.f6300h;
        p291s5.c.o(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        boolean z12 = this.f6301i;
        p291s5.c.o(parcel, 10, 4);
        parcel.writeInt(z12 ? 1 : 0);
        p291s5.c.o(parcel, 11, 4);
        parcel.writeInt(this.f6302j);
        p291s5.c.n(parcel, 12, this.f6303k);
        p291s5.c.q(iP, parcel);
    }
}
