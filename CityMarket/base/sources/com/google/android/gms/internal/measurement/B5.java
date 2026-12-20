package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B5 extends p291s5.a {
    public static final Parcelable.Creator<B5> CREATOR = new C5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f17296c;

    public B5(int i10, String str, Intent intent) {
        this.f17294a = i10;
        this.f17295b = str;
        this.f17296c = intent;
    }

    public static B5 t(Activity activity) {
        return new B5(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B5)) {
            return false;
        }
        B5 b10 = (B5) obj;
        return this.f17294a == b10.f17294a && Objects.equals(this.f17295b, b10.f17295b) && Objects.equals(this.f17296c, b10.f17296c);
    }

    public final int hashCode() {
        return this.f17294a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f17294a);
        p291s5.c.j(parcel, 2, this.f17295b);
        p291s5.c.i(parcel, 3, this.f17296c, i10);
        p291s5.c.q(iP, parcel);
    }
}
