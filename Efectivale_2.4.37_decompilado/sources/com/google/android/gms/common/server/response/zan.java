package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zan> CREATOR = new c();

    /* renamed from: b, reason: collision with root package name */
    final int f7561b;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f7562e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7563f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zan(int i6, ArrayList arrayList, String str) {
        this.f7561b = i6;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            zal zalVar = (zal) arrayList.get(i7);
            String str2 = zalVar.f7556e;
            HashMap hashMap2 = new HashMap();
            int size2 = ((ArrayList) t1.e.m(zalVar.f7557f)).size();
            for (int i8 = 0; i8 < size2; i8++) {
                zam zamVar = (zam) zalVar.f7557f.get(i8);
                hashMap2.put(zamVar.f7559e, zamVar.f7560f);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f7562e = hashMap;
        this.f7563f = (String) t1.e.m(str);
        v0();
    }

    public final String t0() {
        return this.f7563f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f7562e.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.f7562e.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    public final Map u0(String str) {
        return (Map) this.f7562e.get(str);
    }

    public final void v0() {
        Iterator it = this.f7562e.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f7562e.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).z0(this);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7561b);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f7562e.keySet()) {
            arrayList.add(new zal(str, (Map) this.f7562e.get(str)));
        }
        u1.b.z(parcel, 2, arrayList, false);
        u1.b.v(parcel, 3, this.f7563f, false);
        u1.b.b(parcel, a7);
    }
}
