package p259q5;

import F5.b;
import F5.c;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: q5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3193g extends IInterface {

    /* JADX INFO: renamed from: q5.g$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class a extends b implements InterfaceC3193g {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // F5.b
        public final boolean T3(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2) {
            if (i10 != 1) {
                return false;
            }
            Status status = (Status) c.a(parcel, Status.CREATOR);
            c.d(parcel);
            R0(status);
            return true;
        }
    }

    void R0(@NonNull Status status);
}
