package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import u1.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
@Deprecated
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int f7564b;

    /* renamed from: e, reason: collision with root package name */
    private final long f7565e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7566f;

    /* renamed from: g, reason: collision with root package name */
    private final String f7567g;

    /* renamed from: h, reason: collision with root package name */
    private final String f7568h;

    /* renamed from: i, reason: collision with root package name */
    private final String f7569i;

    /* renamed from: j, reason: collision with root package name */
    private final int f7570j;

    /* renamed from: k, reason: collision with root package name */
    private final List f7571k;

    /* renamed from: l, reason: collision with root package name */
    private final String f7572l;

    /* renamed from: m, reason: collision with root package name */
    private final long f7573m;

    /* renamed from: n, reason: collision with root package name */
    private final int f7574n;

    /* renamed from: o, reason: collision with root package name */
    private final String f7575o;

    /* renamed from: p, reason: collision with root package name */
    private final float f7576p;

    /* renamed from: q, reason: collision with root package name */
    private final long f7577q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f7578r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WakeLockEvent(int i6, long j6, int i7, String str, int i8, List list, String str2, long j7, int i9, String str3, String str4, float f6, long j8, String str5, boolean z6) {
        this.f7564b = i6;
        this.f7565e = j6;
        this.f7566f = i7;
        this.f7567g = str;
        this.f7568h = str3;
        this.f7569i = str5;
        this.f7570j = i8;
        this.f7571k = list;
        this.f7572l = str2;
        this.f7573m = j7;
        this.f7574n = i9;
        this.f7575o = str4;
        this.f7576p = f6;
        this.f7577q = j8;
        this.f7578r = z6;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int t0() {
        return this.f7566f;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long u0() {
        return this.f7565e;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String v0() {
        String join;
        List list = this.f7571k;
        String str = "";
        if (list == null) {
            join = "";
        } else {
            join = TextUtils.join(",", list);
        }
        int i6 = this.f7574n;
        String str2 = this.f7568h;
        String str3 = this.f7575o;
        float f6 = this.f7576p;
        String str4 = this.f7569i;
        int i7 = this.f7570j;
        String str5 = this.f7567g;
        boolean z6 = this.f7578r;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(i7);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i6);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append("\t");
        sb.append(f6);
        sb.append("\t");
        if (str4 != null) {
            str = str4;
        }
        sb.append(str);
        sb.append("\t");
        sb.append(z6);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = b.a(parcel);
        b.m(parcel, 1, this.f7564b);
        b.q(parcel, 2, this.f7565e);
        b.v(parcel, 4, this.f7567g, false);
        b.m(parcel, 5, this.f7570j);
        b.x(parcel, 6, this.f7571k, false);
        b.q(parcel, 8, this.f7573m);
        b.v(parcel, 10, this.f7568h, false);
        b.m(parcel, 11, this.f7566f);
        b.v(parcel, 12, this.f7572l, false);
        b.v(parcel, 13, this.f7575o, false);
        b.m(parcel, 14, this.f7574n);
        b.j(parcel, 15, this.f7576p);
        b.q(parcel, 16, this.f7577q);
        b.v(parcel, 17, this.f7569i, false);
        b.c(parcel, 18, this.f7578r);
        b.b(parcel, a7);
    }
}
