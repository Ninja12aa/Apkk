package com.google.firebase.iid;

import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;

/* loaded from: classes2.dex */
interface IMessengerCompat extends IInterface {

    public static class Impl extends Binder implements IMessengerCompat {
        private final Handler handler;

        Impl(Handler handler) {
            this.handler = handler;
            attachInterface(this, com.google.android.gms.cloudmessaging.IMessengerCompat.DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            parcel.enforceInterface(getInterfaceDescriptor());
            if (i10 != 1) {
                return false;
            }
            send(parcel.readInt() != 0 ? (Message) Message.CREATOR.createFromParcel(parcel) : null);
            return true;
        }

        @Override // com.google.firebase.iid.IMessengerCompat
        public void send(Message message) {
            message.arg2 = Binder.getCallingUid();
            this.handler.dispatchMessage(message);
        }
    }

    public static class Proxy implements IMessengerCompat {
        private final IBinder remote;

        Proxy(IBinder iBinder) {
            this.remote = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.remote;
        }

        @Override // com.google.firebase.iid.IMessengerCompat
        public void send(Message message) {
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(com.google.android.gms.cloudmessaging.IMessengerCompat.DESCRIPTOR);
            obtain.writeInt(1);
            message.writeToParcel(obtain, 0);
            try {
                this.remote.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        }
    }

    void send(Message message);
}
