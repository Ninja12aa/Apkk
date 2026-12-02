package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new n0();

    /* renamed from: b, reason: collision with root package name */
    private final int f7669b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7670e;

    /* renamed from: f, reason: collision with root package name */
    private final String f7671f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7672g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7673h;

    /* renamed from: i, reason: collision with root package name */
    private final String f7674i;

    /* renamed from: j, reason: collision with root package name */
    private final zzd f7675j;

    /* renamed from: k, reason: collision with root package name */
    private final List f7676k;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(int i6, int i7, String str, String str2, String str3, int i8, List list, zzd zzdVar) {
        this.f7669b = i6;
        this.f7670e = i7;
        this.f7671f = str;
        this.f7672g = str2;
        this.f7674i = str3;
        this.f7673h = i8;
        this.f7676k = j0.i(list);
        this.f7675j = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzd) {
            zzd zzdVar = (zzd) obj;
            if (this.f7669b == zzdVar.f7669b && this.f7670e == zzdVar.f7670e && this.f7673h == zzdVar.f7673h && this.f7671f.equals(zzdVar.f7671f) && c0.a(this.f7672g, zzdVar.f7672g) && c0.a(this.f7674i, zzdVar.f7674i) && c0.a(this.f7675j, zzdVar.f7675j) && this.f7676k.equals(zzdVar.f7676k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7669b), this.f7671f, this.f7672g, this.f7674i});
    }

    public final String toString() {
        int length = this.f7671f.length() + 18;
        String str = this.f7672g;
        if (str != null) {
            length += str.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.f7669b);
        sb.append("/");
        sb.append(this.f7671f);
        if (this.f7672g != null) {
            sb.append("[");
            if (this.f7672g.startsWith(this.f7671f)) {
                sb.append((CharSequence) this.f7672g, this.f7671f.length(), this.f7672g.length());
            } else {
                sb.append(this.f7672g);
            }
            sb.append("]");
        }
        if (this.f7674i != null) {
            sb.append("/");
            sb.append(Integer.toHexString(this.f7674i.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7669b);
        u1.b.m(parcel, 2, this.f7670e);
        u1.b.v(parcel, 3, this.f7671f, false);
        u1.b.v(parcel, 4, this.f7672g, false);
        u1.b.m(parcel, 5, this.f7673h);
        u1.b.v(parcel, 6, this.f7674i, false);
        u1.b.t(parcel, 7, this.f7675j, i6, false);
        u1.b.z(parcel, 8, this.f7676k, false);
        u1.b.b(parcel, a7);
    }
}
