package Y2;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h8 extends G2.a {
    public static final Parcelable.Creator<h8> CREATOR = new C0430h1(7);

    /* renamed from: S, reason: collision with root package name */
    public final String f4734S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f4735T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f4736U;

    /* renamed from: V, reason: collision with root package name */
    public final String f4737V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f4738W;

    /* renamed from: X, reason: collision with root package name */
    public final float f4739X;

    /* renamed from: Y, reason: collision with root package name */
    public final float f4740Y;

    public h8(float f6, float f7, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f4734S = str;
        this.f4735T = rect;
        this.f4736U = arrayList;
        this.f4737V = str2;
        this.f4738W = arrayList2;
        this.f4739X = f6;
        this.f4740Y = f7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4734S);
        AbstractC0359z.g(parcel, 2, this.f4735T, i5);
        AbstractC0359z.j(parcel, 3, this.f4736U);
        AbstractC0359z.h(parcel, 4, this.f4737V);
        AbstractC0359z.j(parcel, 5, this.f4738W);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f4739X);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(this.f4740Y);
        AbstractC0359z.m(parcel, l6);
    }
}
