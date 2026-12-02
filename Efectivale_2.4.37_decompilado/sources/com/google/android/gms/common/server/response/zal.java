package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new d();

    /* renamed from: b, reason: collision with root package name */
    final int f7555b;

    /* renamed from: e, reason: collision with root package name */
    final String f7556e;

    /* renamed from: f, reason: collision with root package name */
    final ArrayList f7557f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zal(int i6, String str, ArrayList arrayList) {
        this.f7555b = i6;
        this.f7556e = str;
        this.f7557f = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7555b);
        u1.b.v(parcel, 2, this.f7556e, false);
        u1.b.z(parcel, 3, this.f7557f, false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zal(String str, Map map) {
        ArrayList arrayList;
        this.f7555b = 1;
        this.f7556e = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f7557f = arrayList;
    }
}
