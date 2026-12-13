package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.Arrays;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public class SaveAccountLinkingTokenRequest extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new n(28);

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f9925a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9926b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9927c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9928d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9929e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9930f;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, ArrayList arrayList, String str3, int i9) {
        this.f9925a = pendingIntent;
        this.f9926b = str;
        this.f9927c = str2;
        this.f9928d = arrayList;
        this.f9929e = str3;
        this.f9930f = i9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        ArrayList arrayList = this.f9928d;
        return arrayList.size() == saveAccountLinkingTokenRequest.f9928d.size() && arrayList.containsAll(saveAccountLinkingTokenRequest.f9928d) && D.j(this.f9925a, saveAccountLinkingTokenRequest.f9925a) && D.j(this.f9926b, saveAccountLinkingTokenRequest.f9926b) && D.j(this.f9927c, saveAccountLinkingTokenRequest.f9927c) && D.j(this.f9929e, saveAccountLinkingTokenRequest.f9929e) && this.f9930f == saveAccountLinkingTokenRequest.f9930f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9925a, this.f9926b, this.f9927c, this.f9928d, this.f9929e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.K(parcel, 1, this.f9925a, i9, false);
        a.L(parcel, 2, this.f9926b, false);
        a.L(parcel, 3, this.f9927c, false);
        a.M(parcel, 4, this.f9928d);
        a.L(parcel, 5, this.f9929e, false);
        a.Q(parcel, 6, 4);
        parcel.writeInt(this.f9930f);
        a.S(R8, parcel);
    }
}
