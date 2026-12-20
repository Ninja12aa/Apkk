package p211n5;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: n5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3113a extends a {

    @NonNull
    public static final Parcelable.Creator<C3113a> CREATOR = new C3118f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Intent f33616a;

    public C3113a(@NonNull Intent intent) {
        this.f33616a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 1, this.f33616a, i10);
        c.q(iP, parcel);
    }
}
