package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p243p5.v;
import p275r5.C3247p;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17117b;

    public Scope(int i10, String str) {
        C3247p.f(str, "scopeUri must not be null or empty");
        this.f17116a = i10;
        this.f17117b = str;
    }

    public Scope(@NonNull String str) {
        this(1, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f17117b.equals(((Scope) obj).f17117b);
    }

    public final int hashCode() {
        return this.f17117b.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.f17117b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f17116a);
        c.j(parcel, 2, this.f17117b);
        c.q(iP, parcel);
    }
}
