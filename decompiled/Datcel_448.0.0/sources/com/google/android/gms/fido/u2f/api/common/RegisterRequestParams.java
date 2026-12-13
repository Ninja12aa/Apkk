package com.google.android.gms.fido.u2f.api.common;

import J3.Y;
import K3.c;
import K3.g;
import K3.h;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p8.a;

@Deprecated
/* loaded from: classes.dex */
public class RegisterRequestParams extends RequestParams {
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new Y(17);

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10218a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f10219b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f10220c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10221d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f10222e;

    /* renamed from: f, reason: collision with root package name */
    public final c f10223f;

    /* renamed from: t, reason: collision with root package name */
    public final String f10224t;

    public RegisterRequestParams(Integer num, Double d4, Uri uri, ArrayList arrayList, ArrayList arrayList2, c cVar, String str) {
        this.f10218a = num;
        this.f10219b = d4;
        this.f10220c = uri;
        D.a("empty list of register requests is provided", (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.f10221d = arrayList;
        this.f10222e = arrayList2;
        this.f10223f = cVar;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            D.a("register request has null appId and no request appId is provided", (uri == null && gVar.f4086d == null) ? false : true);
            String str2 = gVar.f4086d;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            h hVar = (h) it2.next();
            D.a("registered key has null appId and no request appId is provided", (uri == null && hVar.f4088b == null) ? false : true);
            String str3 = hVar.f4088b;
            if (str3 != null) {
                hashSet.add(Uri.parse(str3));
            }
        }
        D.a("Display Hint cannot be longer than 80 characters", str == null || str.length() <= 80);
        this.f10224t = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        if (!D.j(this.f10218a, registerRequestParams.f10218a) || !D.j(this.f10219b, registerRequestParams.f10219b) || !D.j(this.f10220c, registerRequestParams.f10220c) || !D.j(this.f10221d, registerRequestParams.f10221d)) {
            return false;
        }
        ArrayList arrayList = this.f10222e;
        ArrayList arrayList2 = registerRequestParams.f10222e;
        return ((arrayList == null && arrayList2 == null) || (arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList))) && D.j(this.f10223f, registerRequestParams.f10223f) && D.j(this.f10224t, registerRequestParams.f10224t);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10218a, this.f10220c, this.f10219b, this.f10221d, this.f10222e, this.f10223f, this.f10224t});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.I(parcel, 2, this.f10218a);
        a.G(parcel, 3, this.f10219b);
        a.K(parcel, 4, this.f10220c, i9, false);
        a.O(parcel, 5, this.f10221d, false);
        a.O(parcel, 6, this.f10222e, false);
        a.K(parcel, 7, this.f10223f, i9, false);
        a.L(parcel, 8, this.f10224t, false);
        a.S(R8, parcel);
    }
}
