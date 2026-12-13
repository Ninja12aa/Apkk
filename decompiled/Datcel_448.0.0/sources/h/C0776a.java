package h;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.n;
import kotlin.jvm.internal.k;

/* renamed from: h.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776a implements Parcelable {
    public static final Parcelable.Creator<C0776a> CREATOR = new n(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f12307a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f12308b;

    public C0776a(Intent intent, int i9) {
        this.f12307a = i9;
        this.f12308b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i9 = this.f12307a;
        sb.append(i9 != -1 ? i9 != 0 ? String.valueOf(i9) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f12308b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        k.f(dest, "dest");
        dest.writeInt(this.f12307a);
        Intent intent = this.f12308b;
        dest.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(dest, i9);
        }
    }
}
