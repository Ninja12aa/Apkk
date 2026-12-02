package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzau extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzau> CREATOR = new t();

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f8899b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzau(Bundle bundle) {
        this.f8899b = bundle;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new s(this);
    }

    public final int t0() {
        return this.f8899b.size();
    }

    public final String toString() {
        return this.f8899b.toString();
    }

    public final Bundle v0() {
        return new Bundle(this.f8899b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Double w0(String str) {
        return Double.valueOf(this.f8899b.getDouble("value"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.e(parcel, 2, v0(), false);
        u1.b.b(parcel, a7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Long x0(String str) {
        return Long.valueOf(this.f8899b.getLong("value"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object y0(String str) {
        return this.f8899b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String z0(String str) {
        return this.f8899b.getString(str);
    }
}
