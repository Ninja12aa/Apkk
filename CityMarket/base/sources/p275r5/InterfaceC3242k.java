package p275r5;

import H5.n;
import android.accounts.Account;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: r5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3242k extends IInterface {

    /* JADX INFO: renamed from: r5.k$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static abstract class a extends n implements InterfaceC3242k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f35604e = 0;

        public a() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        @Override // H5.n
        public final boolean l(int i10, @NonNull Parcel parcel, @NonNull Parcel parcel2) {
            if (i10 != 2) {
                return false;
            }
            throw null;
        }
    }

    @NonNull
    Account zzb();
}
