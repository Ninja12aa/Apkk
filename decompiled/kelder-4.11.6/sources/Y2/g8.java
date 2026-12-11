package Y2;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g8 extends G2.a {
    public static final Parcelable.Creator<g8> CREATOR = new C0430h1(6);

    /* renamed from: S, reason: collision with root package name */
    public final String f4723S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f4724T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f4725U;

    /* renamed from: V, reason: collision with root package name */
    public final String f4726V;

    /* renamed from: W, reason: collision with root package name */
    public final float f4727W;

    /* renamed from: X, reason: collision with root package name */
    public final float f4728X;

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f4729Y;

    public g8(float f6, float f7, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f4723S = str;
        this.f4724T = rect;
        this.f4725U = arrayList;
        this.f4726V = str2;
        this.f4727W = f6;
        this.f4728X = f7;
        this.f4729Y = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4723S);
        AbstractC0359z.g(parcel, 2, this.f4724T, i5);
        AbstractC0359z.j(parcel, 3, this.f4725U);
        AbstractC0359z.h(parcel, 4, this.f4726V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(this.f4727W);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f4728X);
        AbstractC0359z.j(parcel, 7, this.f4729Y);
        AbstractC0359z.m(parcel, l6);
    }
}
