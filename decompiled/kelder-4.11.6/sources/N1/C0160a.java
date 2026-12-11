package N1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: N1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160a implements IInterface {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2627c;

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f2628d;

    public /* synthetic */ C0160a(IBinder iBinder, int i5) {
        this.f2627c = i5;
        this.f2628d = iBinder;
    }

    public static String d(C0160a c0160a) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            c0160a.f2628d.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public static boolean e(C0160a c0160a) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            obtain.writeInt(1);
            c0160a.f2628d.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public boolean J() {
        Parcel obtain = Parcel.obtain();
        kotlin.jvm.internal.l.e(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        kotlin.jvm.internal.l.e(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            obtain.writeInt(1);
            this.f2628d.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f2627c) {
        }
        return this.f2628d;
    }

    public String f() {
        Parcel obtain = Parcel.obtain();
        kotlin.jvm.internal.l.e(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        kotlin.jvm.internal.l.e(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.f2628d.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
