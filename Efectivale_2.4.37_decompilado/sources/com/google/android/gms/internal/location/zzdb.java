package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.zzu;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzdb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdb> CREATOR = new w();

    /* renamed from: b, reason: collision with root package name */
    private final int f7677b;

    /* renamed from: e, reason: collision with root package name */
    private final IBinder f7678e;

    /* renamed from: f, reason: collision with root package name */
    private final IBinder f7679f;

    /* renamed from: g, reason: collision with root package name */
    private final PendingIntent f7680g;

    /* renamed from: h, reason: collision with root package name */
    private final String f7681h;

    /* renamed from: i, reason: collision with root package name */
    private final String f7682i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdb(int i6, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str, String str2) {
        this.f7677b = i6;
        this.f7678e = iBinder;
        this.f7679f = iBinder2;
        this.f7680g = pendingIntent;
        this.f7681h = Build.VERSION.SDK_INT >= 30 ? null : str;
        this.f7682i = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.google.android.gms.location.zzu, android.os.IBinder] */
    public static zzdb t0(IInterface iInterface, zzu zzuVar, String str, String str2) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new zzdb(1, iInterface, zzuVar, null, null, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7677b);
        u1.b.l(parcel, 2, this.f7678e, false);
        u1.b.l(parcel, 3, this.f7679f, false);
        u1.b.t(parcel, 4, this.f7680g, i6, false);
        u1.b.v(parcel, 5, this.f7681h, false);
        u1.b.v(parcel, 6, this.f7682i, false);
        u1.b.b(parcel, a7);
    }
}
