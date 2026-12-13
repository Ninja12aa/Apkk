package p4;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.tasks.TaskCompletionSource;
import o4.AbstractBinderC1038h;
import s4.C1238b;

/* loaded from: classes.dex */
public abstract class d extends Binder implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14919a;

    public /* synthetic */ d(int i9) {
        this.f14919a = i9;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i9 = this.f14919a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
        int i11 = 0;
        switch (this.f14919a) {
            case 0:
                if (i9 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i9, parcel, parcel2, i10)) {
                    return true;
                }
                AbstractBinderC1038h abstractBinderC1038h = (AbstractBinderC1038h) this;
                if (i9 == 2) {
                    Parcelable.Creator creator = Bundle.CREATOR;
                    int i12 = e.f14920a;
                    Bundle bundle = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator.createFromParcel(parcel) : null);
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(h.e.i(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    abstractBinderC1038h.a(bundle);
                    return true;
                }
                if (i9 != 3) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                int i13 = e.f14920a;
                Bundle bundle2 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator2.createFromParcel(parcel) : null);
                int dataAvail2 = parcel.dataAvail();
                if (dataAvail2 > 0) {
                    throw new BadParcelableException(h.e.i(dataAvail2, "Parcel data not fully consumed, unread size: "));
                }
                abstractBinderC1038h.f(bundle2);
                return true;
            default:
                if (i9 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i9, parcel, parcel2, i10)) {
                    return true;
                }
                s4.e eVar = (s4.e) this;
                if (i9 != 2) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                int i14 = t4.a.f16302a;
                Bundle bundle3 = (Bundle) (parcel.readInt() != 0 ? (Parcelable) creator3.createFromParcel(parcel) : null);
                int dataAvail3 = parcel.dataAvail();
                if (dataAvail3 > 0) {
                    throw new BadParcelableException(h.e.i(dataAvail3, "Parcel data not fully consumed, unread size: "));
                }
                t4.h hVar = eVar.f16033d.f16035a;
                if (hVar != null) {
                    TaskCompletionSource taskCompletionSource = eVar.f16032c;
                    synchronized (hVar.f16317f) {
                        hVar.f16316e.remove(taskCompletionSource);
                    }
                    hVar.a().post(new t4.g(hVar, i11));
                }
                eVar.f16031b.d("onGetLaunchReviewFlowInfo", new Object[0]);
                eVar.f16032c.trySetResult(new C1238b((PendingIntent) bundle3.get("confirmation_intent"), bundle3.getBoolean("is_review_no_op")));
                return true;
        }
    }
}
