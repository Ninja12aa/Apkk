package p031c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p333v.m;

/* JADX INFO: compiled from: ICustomTabsService.java */
/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16411b = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: compiled from: ICustomTabsService.java */
    public static abstract class a extends Binder implements b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f16412e = 0;

        /* JADX INFO: renamed from: c.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ICustomTabsService.java */
        public static class C0213a implements b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final IBinder f16413e;

            public C0213a(IBinder iBinder) {
                this.f16413e = iBinder;
            }

            @Override // p031c.b
            public final boolean S1(p031c.a aVar, Uri uri, Bundle bundle, ArrayList arrayList) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f16411b);
                    parcelObtain.writeStrongInterface(aVar);
                    C0214b.b(parcelObtain, uri, 0);
                    C0214b.b(parcelObtain, bundle, 0);
                    if (arrayList == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        int size = arrayList.size();
                        parcelObtain.writeInt(size);
                        for (int i10 = 0; i10 < size; i10++) {
                            C0214b.b(parcelObtain, (Parcelable) arrayList.get(i10), 0);
                        }
                    }
                    this.f16413e.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f16413e;
            }

            @Override // p031c.b
            public final boolean n3(m mVar, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f16411b);
                    parcelObtain.writeStrongInterface(mVar);
                    C0214b.b(parcelObtain, bundle, 0);
                    this.f16413e.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p031c.b
            public final boolean o1(m mVar) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f16411b);
                    parcelObtain.writeStrongInterface(mVar);
                    this.f16413e.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p031c.b
            public final boolean warmup() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f16411b);
                    parcelObtain.writeLong(0L);
                    this.f16413e.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, b.f16411b);
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = b.f16411b;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    parcel.readLong();
                    boolean zWarmup = warmup();
                    parcel2.writeNoException();
                    parcel2.writeInt(zWarmup ? 1 : 0);
                    return true;
                case 3:
                    boolean zO1 = o1((m) p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zO1 ? 1 : 0);
                    return true;
                case 4:
                    p031c.a aVarL = p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    Uri uri = (Uri) C0214b.a(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean zS1 = S1(aVarL, uri, (Bundle) C0214b.a(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(zS1 ? 1 : 0);
                    return true;
                case 5:
                    parcel.readString();
                    Bundle bundleL2 = L2();
                    parcel2.writeNoException();
                    C0214b.b(parcel2, bundleL2, 1);
                    return true;
                case 6:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    boolean zD1 = D1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zD1 ? 1 : 0);
                    return true;
                case 7:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    boolean zK2 = K2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zK2 ? 1 : 0);
                    return true;
                case 8:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    parcel.readString();
                    int iF1 = F1();
                    parcel2.writeNoException();
                    parcel2.writeInt(iF1);
                    return true;
                case 9:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    parcel.readInt();
                    boolean zU1 = u1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zU1 ? 1 : 0);
                    return true;
                case 10:
                    boolean zN3 = n3((m) p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder()), (Bundle) C0214b.a(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zN3 ? 1 : 0);
                    return true;
                case 11:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    boolean zU2 = U1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zU2 ? 1 : 0);
                    return true;
                case 12:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    parcel.readInt();
                    boolean zY0 = y0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zY0 ? 1 : 0);
                    return true;
                case 13:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    boolean zC0 = C0();
                    parcel2.writeNoException();
                    parcel2.writeInt(zC0 ? 1 : 0);
                    return true;
                case 14:
                    p031c.a.AbstractBinderC0211a.l(parcel.readStrongBinder());
                    parcel.readStrongBinder();
                    boolean zB1 = b1();
                    parcel2.writeNoException();
                    parcel2.writeInt(zB1 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    /* JADX INFO: renamed from: c.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ICustomTabsService.java */
    public static class C0214b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static <T extends Parcelable> void b(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    boolean C0();

    boolean D1();

    int F1();

    boolean K2();

    Bundle L2();

    boolean S1(p031c.a aVar, Uri uri, Bundle bundle, ArrayList arrayList);

    boolean U1();

    boolean b1();

    boolean n3(m mVar, Bundle bundle);

    boolean o1(m mVar);

    boolean u1();

    boolean warmup();

    boolean y0();
}
