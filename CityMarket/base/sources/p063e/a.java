package p063e;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import e.b.c;

/* JADX INFO: compiled from: IResultReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f26612d = "android$support$v4$os$IResultReceiver".replace('$', '.');

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IResultReceiver.java */
    public static abstract class AbstractBinderC0315a extends Binder implements a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f26613e = 0;

        /* JADX INFO: renamed from: e.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IResultReceiver.java */
        public static class C0316a implements a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final IBinder f26614e;

            public C0316a(IBinder iBinder) {
                this.f26614e = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f26614e;
            }
        }

        public AbstractBinderC0315a() {
            attachInterface(this, a.f26612d);
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = a.f26612d;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            int i12 = parcel.readInt();
            Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
            b bVar = b.this;
            Handler handler = bVar.f26615a;
            if (handler != null) {
                handler.post(bVar.new c(i12, bundle));
            } else {
                bVar.a(i12, bundle);
            }
            return true;
        }
    }
}
