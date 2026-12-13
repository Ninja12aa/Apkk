package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0103f extends AbstractC1390a {
    public static final Parcelable.Creator<C0103f> CREATOR = new H3.b(25);

    /* renamed from: a, reason: collision with root package name */
    public final C0118v f3717a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f3718b;

    /* renamed from: c, reason: collision with root package name */
    public final M f3719c;

    /* renamed from: d, reason: collision with root package name */
    public final c0 f3720d;

    /* renamed from: e, reason: collision with root package name */
    public final P f3721e;

    /* renamed from: f, reason: collision with root package name */
    public final Q f3722f;

    /* renamed from: t, reason: collision with root package name */
    public final b0 f3723t;

    /* renamed from: u, reason: collision with root package name */
    public final S f3724u;

    /* renamed from: v, reason: collision with root package name */
    public final C0119w f3725v;

    /* renamed from: w, reason: collision with root package name */
    public final T f3726w;

    public C0103f(C0118v c0118v, a0 a0Var, M m, c0 c0Var, P p9, Q q4, b0 b0Var, S s5, C0119w c0119w, T t5) {
        this.f3717a = c0118v;
        this.f3719c = m;
        this.f3718b = a0Var;
        this.f3720d = c0Var;
        this.f3721e = p9;
        this.f3722f = q4;
        this.f3723t = b0Var;
        this.f3724u = s5;
        this.f3725v = c0119w;
        this.f3726w = t5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0103f)) {
            return false;
        }
        C0103f c0103f = (C0103f) obj;
        return com.google.android.gms.common.internal.D.j(this.f3717a, c0103f.f3717a) && com.google.android.gms.common.internal.D.j(this.f3718b, c0103f.f3718b) && com.google.android.gms.common.internal.D.j(this.f3719c, c0103f.f3719c) && com.google.android.gms.common.internal.D.j(this.f3720d, c0103f.f3720d) && com.google.android.gms.common.internal.D.j(this.f3721e, c0103f.f3721e) && com.google.android.gms.common.internal.D.j(this.f3722f, c0103f.f3722f) && com.google.android.gms.common.internal.D.j(this.f3723t, c0103f.f3723t) && com.google.android.gms.common.internal.D.j(this.f3724u, c0103f.f3724u) && com.google.android.gms.common.internal.D.j(this.f3725v, c0103f.f3725v) && com.google.android.gms.common.internal.D.j(this.f3726w, c0103f.f3726w);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3717a, this.f3718b, this.f3719c, this.f3720d, this.f3721e, this.f3722f, this.f3723t, this.f3724u, this.f3725v, this.f3726w});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 2, this.f3717a, i9, false);
        p8.a.K(parcel, 3, this.f3718b, i9, false);
        p8.a.K(parcel, 4, this.f3719c, i9, false);
        p8.a.K(parcel, 5, this.f3720d, i9, false);
        p8.a.K(parcel, 6, this.f3721e, i9, false);
        p8.a.K(parcel, 7, this.f3722f, i9, false);
        p8.a.K(parcel, 8, this.f3723t, i9, false);
        p8.a.K(parcel, 9, this.f3724u, i9, false);
        p8.a.K(parcel, 10, this.f3725v, i9, false);
        p8.a.K(parcel, 11, this.f3726w, i9, false);
        p8.a.S(R8, parcel);
    }
}
