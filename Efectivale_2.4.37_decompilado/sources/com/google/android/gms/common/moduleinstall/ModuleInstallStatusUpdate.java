package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import t1.e;
import u1.b;
import w1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new d();

    /* renamed from: b, reason: collision with root package name */
    private final int f7501b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7502e;

    /* renamed from: f, reason: collision with root package name */
    private final Long f7503f;

    /* renamed from: g, reason: collision with root package name */
    private final Long f7504g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7505h;

    /* renamed from: i, reason: collision with root package name */
    private final a f7506i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes.dex */
    public @interface InstallState {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final long f7507a;

        /* renamed from: b, reason: collision with root package name */
        private final long f7508b;

        a(long j6, long j7) {
            e.p(j7);
            this.f7507a = j6;
            this.f7508b = j7;
        }
    }

    public ModuleInstallStatusUpdate(int i6, int i7, Long l6, Long l7, int i8) {
        a aVar;
        this.f7501b = i6;
        this.f7502e = i7;
        this.f7503f = l6;
        this.f7504g = l7;
        this.f7505h = i8;
        if (l6 != null && l7 != null && l7.longValue() != 0) {
            aVar = new a(l6.longValue(), l7.longValue());
        } else {
            aVar = null;
        }
        this.f7506i = aVar;
    }

    public int t0() {
        return this.f7505h;
    }

    public int u0() {
        return this.f7502e;
    }

    public int v0() {
        return this.f7501b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = b.a(parcel);
        b.m(parcel, 1, v0());
        b.m(parcel, 2, u0());
        b.r(parcel, 3, this.f7503f, false);
        b.r(parcel, 4, this.f7504g, false);
        b.m(parcel, 5, t0());
        b.b(parcel, a7);
    }
}
