package p132i5;

import T4.b;
import T4.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: IGetInstallReferrerService.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: i5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IGetInstallReferrerService.java */
    public static abstract class AbstractBinderC0340a extends b implements a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f28726e = 0;

        /* JADX INFO: renamed from: i5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IGetInstallReferrerService.java */
        public static class C0341a extends T4.a implements a {
            public C0341a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // p132i5.a
            public final Bundle c1(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                int i10 = c.f7949a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        this.f7948e.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain.recycle();
                        Bundle bundle2 = (Bundle) (parcelObtain2.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelObtain2));
                        parcelObtain2.recycle();
                        return bundle2;
                    } catch (RuntimeException e10) {
                        parcelObtain2.recycle();
                        throw e10;
                    }
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        @Override // T4.b
        public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
            if (i10 != 1) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            int i11 = c.f7949a;
            Bundle bundleC1 = c1((Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel)));
            parcel2.writeNoException();
            if (bundleC1 == null) {
                parcel2.writeInt(0);
            } else {
                parcel2.writeInt(1);
                bundleC1.writeToParcel(parcel2, 1);
            }
            return true;
        }
    }

    Bundle c1(Bundle bundle);
}
