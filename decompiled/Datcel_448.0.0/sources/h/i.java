package h;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.n;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new n(3);

    /* renamed from: a, reason: collision with root package name */
    public final IntentSender f12321a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f12322b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12323c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12324d;

    public i(IntentSender intentSender, Intent intent, int i9, int i10) {
        this.f12321a = intentSender;
        this.f12322b = intent;
        this.f12323c = i9;
        this.f12324d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        k.f(dest, "dest");
        dest.writeParcelable(this.f12321a, i9);
        dest.writeParcelable(this.f12322b, i9);
        dest.writeInt(this.f12323c);
        dest.writeInt(this.f12324d);
    }
}
