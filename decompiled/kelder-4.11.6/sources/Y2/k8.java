package Y2;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k8 extends G2.a {
    public static final Parcelable.Creator<k8> CREATOR = new C0430h1(10);

    /* renamed from: S, reason: collision with root package name */
    public final String f4784S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f4785T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f4786U;

    /* renamed from: V, reason: collision with root package name */
    public final float f4787V;

    /* renamed from: W, reason: collision with root package name */
    public final float f4788W;

    public k8(String str, Rect rect, ArrayList arrayList, float f6, float f7) {
        this.f4784S = str;
        this.f4785T = rect;
        this.f4786U = arrayList;
        this.f4787V = f6;
        this.f4788W = f7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4784S);
        AbstractC0359z.g(parcel, 2, this.f4785T, i5);
        AbstractC0359z.j(parcel, 3, this.f4786U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(this.f4787V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(this.f4788W);
        AbstractC0359z.m(parcel, l6);
    }
}
