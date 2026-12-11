package Y2;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f8 extends G2.a {
    public static final Parcelable.Creator<f8> CREATOR = new C0430h1(5);

    /* renamed from: S, reason: collision with root package name */
    public final String f4702S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f4703T;

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f4704U;

    /* renamed from: V, reason: collision with root package name */
    public final String f4705V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f4706W;

    public f8(String str, Rect rect, ArrayList arrayList, String str2, ArrayList arrayList2) {
        this.f4702S = str;
        this.f4703T = rect;
        this.f4704U = arrayList;
        this.f4705V = str2;
        this.f4706W = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4702S);
        AbstractC0359z.g(parcel, 2, this.f4703T, i5);
        AbstractC0359z.j(parcel, 3, this.f4704U);
        AbstractC0359z.h(parcel, 4, this.f4705V);
        AbstractC0359z.j(parcel, 5, this.f4706W);
        AbstractC0359z.m(parcel, l6);
    }
}
