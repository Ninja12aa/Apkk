package p031c;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p333v.c;
import p333v.d;
import p333v.e;
import p333v.f;
import p333v.g;
import p333v.h;
import p333v.i;
import p333v.j;
import p333v.k;
import p333v.l;
import p333v.m;

/* JADX INFO: compiled from: ICustomTabsCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16409a = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ICustomTabsCallback.java */
    public static abstract class AbstractBinderC0211a extends Binder implements a {

        /* JADX INFO: renamed from: c.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ICustomTabsCallback.java */
        public static class C0212a implements a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final IBinder f16410e;

            public C0212a(IBinder iBinder) {
                this.f16410e = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f16410e;
            }
        }

        public AbstractBinderC0211a() {
            attachInterface(this, a.f16409a);
        }

        public static a l(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f16409a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0212a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = a.f16409a;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    int i12 = parcel.readInt();
                    Bundle bundle = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar = (m) this;
                    if (mVar.f36600f != null) {
                        mVar.f36599e.post(new d(mVar, i12, bundle));
                    }
                    return true;
                case 3:
                    String string = parcel.readString();
                    Bundle bundle2 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar2 = (m) this;
                    if (mVar2.f36600f != null) {
                        mVar2.f36599e.post(new e(mVar2, string, bundle2));
                    }
                    return true;
                case 4:
                    Bundle bundle3 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar3 = (m) this;
                    if (mVar3.f36600f != null) {
                        mVar3.f36599e.post(new f(mVar3, bundle3));
                    }
                    parcel2.writeNoException();
                    return true;
                case 5:
                    String string2 = parcel.readString();
                    Bundle bundle4 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar4 = (m) this;
                    if (mVar4.f36600f != null) {
                        mVar4.f36599e.post(new g(mVar4, string2, bundle4));
                    }
                    parcel2.writeNoException();
                    return true;
                case 6:
                    int i13 = parcel.readInt();
                    Uri uri = (Uri) b.a(parcel, Uri.CREATOR);
                    boolean z10 = parcel.readInt() != 0;
                    Bundle bundle5 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar5 = (m) this;
                    if (mVar5.f36600f != null) {
                        mVar5.f36599e.post(new h(mVar5, i13, uri, z10, bundle5));
                    }
                    return true;
                case 7:
                    parcel.readString();
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 8:
                    int i14 = parcel.readInt();
                    int i15 = parcel.readInt();
                    Bundle bundle6 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar6 = (m) this;
                    if (mVar6.f36600f != null) {
                        mVar6.f36599e.post(new i(mVar6, i14, i15, bundle6));
                    }
                    return true;
                case 9:
                    Bundle bundle7 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar7 = (m) this;
                    if (mVar7.f36600f != null) {
                        mVar7.f36599e.post(new j(mVar7, bundle7));
                    }
                    return true;
                case 10:
                    int i16 = parcel.readInt();
                    int i17 = parcel.readInt();
                    int i18 = parcel.readInt();
                    int i19 = parcel.readInt();
                    int i20 = parcel.readInt();
                    Bundle bundle8 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar8 = (m) this;
                    if (mVar8.f36600f != null) {
                        mVar8.f36599e.post(new k(mVar8, i16, i17, i18, i19, i20, bundle8));
                    }
                    return true;
                case 11:
                    Bundle bundle9 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar9 = (m) this;
                    if (mVar9.f36600f != null) {
                        mVar9.f36599e.post(new l(mVar9, bundle9));
                    }
                    return true;
                case 12:
                    Bundle bundle10 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    m mVar10 = (m) this;
                    if (mVar10.f36600f != null) {
                        mVar10.f36599e.post(new c(mVar10, bundle10));
                    }
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    /* JADX INFO: compiled from: ICustomTabsCallback.java */
    public static class b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }
}
