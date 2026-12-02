package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new b();

    /* renamed from: b, reason: collision with root package name */
    final int f7057b;

    /* renamed from: e, reason: collision with root package name */
    private final String f7058e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Scope(int i6, String str) {
        e.h(str, "scopeUri must not be null or empty");
        this.f7057b = i6;
        this.f7058e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f7058e.equals(((Scope) obj).f7058e);
    }

    public int hashCode() {
        return this.f7058e.hashCode();
    }

    public String t0() {
        return this.f7058e;
    }

    public String toString() {
        return this.f7058e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f7057b;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, i7);
        u1.b.v(parcel, 2, t0(), false);
        u1.b.b(parcel, a7);
    }

    public Scope(String str) {
        this(1, str);
    }
}
