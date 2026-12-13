package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* renamed from: J3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0117u implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED_ERR(9),
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_STATE_ERR(11),
    /* JADX INFO: Fake field, exist only in values array */
    SECURITY_ERR(18),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERR(19),
    /* JADX INFO: Fake field, exist only in values array */
    ABORT_ERR(20),
    /* JADX INFO: Fake field, exist only in values array */
    TIMEOUT_ERR(23),
    /* JADX INFO: Fake field, exist only in values array */
    ENCODING_ERR(27),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_ERR(28),
    /* JADX INFO: Fake field, exist only in values array */
    CONSTRAINT_ERR(29),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_ERR(30),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ALLOWED_ERR(35),
    /* JADX INFO: Fake field, exist only in values array */
    ATTESTATION_NOT_PRIVATE_ERR(36);

    public static final Parcelable.Creator<EnumC0117u> CREATOR = new Y(9);

    /* renamed from: a, reason: collision with root package name */
    public final int f3758a;

    EnumC0117u(int i9) {
        this.f3758a = i9;
    }

    public static EnumC0117u a(int i9) {
        for (EnumC0117u enumC0117u : values()) {
            if (i9 == enumC0117u.f3758a) {
                return enumC0117u;
            }
        }
        Locale locale = Locale.US;
        throw new C0116t(U4.e.g("Error code ", i9, " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f3758a);
    }
}
