package com.google.android.gms.fido.u2f.api.common;

import J3.Y;
import K3.c;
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
public class SignRequestParams extends RequestParams {
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new Y(19);

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10225a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f10226b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f10227c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10228d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f10229e;

    /* renamed from: f, reason: collision with root package name */
    public final c f10230f;

    /* renamed from: t, reason: collision with root package name */
    public final String f10231t;

    public SignRequestParams(Integer num, Double d4, Uri uri, byte[] bArr, ArrayList arrayList, c cVar, String str) {
        this.f10225a = num;
        this.f10226b = d4;
        this.f10227c = uri;
        this.f10228d = bArr;
        D.a("registeredKeys must not be null or empty", (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.f10229e = arrayList;
        this.f10230f = cVar;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            D.a("registered key has null appId and no request appId is provided", (hVar.f4088b == null && uri == null) ? false : true);
            String str2 = hVar.f4088b;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        D.a("Display Hint cannot be longer than 80 characters", str == null || str.length() <= 80);
        this.f10231t = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        if (!D.j(this.f10225a, signRequestParams.f10225a) || !D.j(this.f10226b, signRequestParams.f10226b) || !D.j(this.f10227c, signRequestParams.f10227c) || !Arrays.equals(this.f10228d, signRequestParams.f10228d)) {
            return false;
        }
        ArrayList arrayList = this.f10229e;
        ArrayList arrayList2 = signRequestParams.f10229e;
        return arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList) && D.j(this.f10230f, signRequestParams.f10230f) && D.j(this.f10231t, signRequestParams.f10231t);
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(Arrays.hashCode(this.f10228d));
        return Arrays.hashCode(new Object[]{this.f10225a, this.f10227c, this.f10226b, this.f10229e, this.f10230f, this.f10231t, valueOf});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.I(parcel, 2, this.f10225a);
        a.G(parcel, 3, this.f10226b);
        a.K(parcel, 4, this.f10227c, i9, false);
        a.F(parcel, 5, this.f10228d, false);
        a.O(parcel, 6, this.f10229e, false);
        a.K(parcel, 7, this.f10230f, i9, false);
        a.L(parcel, 8, this.f10231t, false);
        a.S(R8, parcel);
    }
}
