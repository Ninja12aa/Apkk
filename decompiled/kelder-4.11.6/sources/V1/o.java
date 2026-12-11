package V1;

import H1.C0144a;
import H1.C0155l;
import N1.K;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class o implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new U2.x(10);

    /* renamed from: S, reason: collision with root package name */
    public final int f3486S;

    /* renamed from: T, reason: collision with root package name */
    public final C0144a f3487T;

    /* renamed from: U, reason: collision with root package name */
    public final C0155l f3488U;

    /* renamed from: V, reason: collision with root package name */
    public final String f3489V;

    /* renamed from: W, reason: collision with root package name */
    public final String f3490W;

    /* renamed from: X, reason: collision with root package name */
    public final n f3491X;

    /* renamed from: Y, reason: collision with root package name */
    public Map f3492Y;

    /* renamed from: Z, reason: collision with root package name */
    public HashMap f3493Z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(n nVar, int i5, C0144a c0144a, String str, String str2) {
        this(nVar, i5, c0144a, null, str, str2);
        android.support.v4.media.session.a.p(i5, "code");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        String str;
        kotlin.jvm.internal.l.f(dest, "dest");
        int i6 = this.f3486S;
        if (i6 == 1) {
            str = "SUCCESS";
        } else if (i6 == 2) {
            str = "CANCEL";
        } else {
            if (i6 != 3) {
                throw null;
            }
            str = "ERROR";
        }
        dest.writeString(str);
        dest.writeParcelable(this.f3487T, i5);
        dest.writeParcelable(this.f3488U, i5);
        dest.writeString(this.f3489V);
        dest.writeString(this.f3490W);
        dest.writeParcelable(this.f3491X, i5);
        K.K(dest, this.f3492Y);
        K.K(dest, this.f3493Z);
    }

    public o(n nVar, int i5, C0144a c0144a, C0155l c0155l, String str, String str2) {
        android.support.v4.media.session.a.p(i5, "code");
        this.f3491X = nVar;
        this.f3487T = c0144a;
        this.f3488U = c0155l;
        this.f3489V = str;
        this.f3486S = i5;
        this.f3490W = str2;
    }

    public o(Parcel parcel) {
        int i5;
        String readString = parcel.readString();
        readString = readString == null ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : readString;
        if (readString == null) {
            throw new NullPointerException("Name is null");
        }
        if (readString.equals("SUCCESS")) {
            i5 = 1;
        } else if (readString.equals("CANCEL")) {
            i5 = 2;
        } else {
            if (!readString.equals("ERROR")) {
                throw new IllegalArgumentException("No enum constant com.facebook.login.LoginClient.Result.Code.".concat(readString));
            }
            i5 = 3;
        }
        this.f3486S = i5;
        this.f3487T = (C0144a) parcel.readParcelable(C0144a.class.getClassLoader());
        this.f3488U = (C0155l) parcel.readParcelable(C0155l.class.getClassLoader());
        this.f3489V = parcel.readString();
        this.f3490W = parcel.readString();
        this.f3491X = (n) parcel.readParcelable(n.class.getClassLoader());
        this.f3492Y = K.F(parcel);
        this.f3493Z = K.F(parcel);
    }
}
