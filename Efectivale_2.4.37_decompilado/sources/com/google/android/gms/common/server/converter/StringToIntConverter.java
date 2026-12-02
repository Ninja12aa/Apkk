package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    final int f7529b;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f7530e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final SparseArray f7531f = new SparseArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    public StringToIntConverter(int i6, ArrayList arrayList) {
        this.f7529b = i6;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            zac zacVar = (zac) arrayList.get(i7);
            t0(zacVar.f7535e, zacVar.f7536f);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.FieldConverter
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        String str = (String) this.f7531f.get(((Integer) obj).intValue());
        if (str == null && this.f7530e.containsKey("gms_unknown")) {
            return "gms_unknown";
        }
        return str;
    }

    public StringToIntConverter t0(String str, int i6) {
        this.f7530e.put(str, Integer.valueOf(i6));
        this.f7531f.put(i6, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7529b);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f7530e.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.f7530e.get(str)).intValue()));
        }
        u1.b.z(parcel, 2, arrayList, false);
        u1.b.b(parcel, a7);
    }
}
