package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Arrays;
import p227o5.C3125b;
import p243p5.e;
import p243p5.o;
import p243p5.w;
import p275r5.C3246o;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends a implements o, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final Status f17118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public static final Status f17119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public static final Status f17120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public static final Status f17121h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f17124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3125b f17125d;

    static {
        new Status(-1);
        f17118e = new Status(0);
        new Status(14);
        f17119f = new Status(8);
        f17120g = new Status(15);
        f17121h = new Status(16);
        new Status(17);
        new Status(18);
        CREATOR = new w();
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    public Status(int i10, String str, PendingIntent pendingIntent, C3125b c3125b) {
        this.f17122a = i10;
        this.f17123b = str;
        this.f17124c = pendingIntent;
        this.f17125d = c3125b;
    }

    public Status(@NonNull C3125b c3125b, @NonNull String str) {
        this(c3125b, str, 17);
    }

    @Deprecated
    public Status(@NonNull C3125b c3125b, @NonNull String str, int i10) {
        this(i10, str, c3125b.f33889c, c3125b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f17122a == status.f17122a && C3246o.a(this.f17123b, status.f17123b) && C3246o.a(this.f17124c, status.f17124c) && C3246o.a(this.f17125d, status.f17125d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17122a), this.f17123b, this.f17124c, this.f17125d});
    }

    @Override // p243p5.o
    @NonNull
    public final Status q() {
        return this;
    }

    public final boolean t() {
        return this.f17122a <= 0;
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        String strA = this.f17123b;
        if (strA == null) {
            strA = e.a(this.f17122a);
        }
        aVarB.a(strA, HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        aVarB.a(this.f17124c, CommonCode.MapKey.HAS_RESOLUTION);
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f17122a);
        c.j(parcel, 2, this.f17123b);
        c.i(parcel, 3, this.f17124c, i10);
        c.i(parcel, 4, this.f17125d, i10);
        c.q(iP, parcel);
    }
}
