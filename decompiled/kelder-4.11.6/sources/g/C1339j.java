package g;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.l;

/* renamed from: g.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1339j implements Parcelable {
    public static final Parcelable.Creator<C1339j> CREATOR = new b3.j(24);

    /* renamed from: S, reason: collision with root package name */
    public final IntentSender f8933S;

    /* renamed from: T, reason: collision with root package name */
    public final Intent f8934T;

    /* renamed from: U, reason: collision with root package name */
    public final int f8935U;

    /* renamed from: V, reason: collision with root package name */
    public final int f8936V;

    public C1339j(IntentSender intentSender, Intent intent, int i5, int i6) {
        this.f8933S = intentSender;
        this.f8934T = intent;
        this.f8935U = i5;
        this.f8936V = i6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        l.f(dest, "dest");
        dest.writeParcelable(this.f8933S, i5);
        dest.writeParcelable(this.f8934T, i5);
        dest.writeInt(this.f8935U);
        dest.writeInt(this.f8936V);
    }
}
