package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bh extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f10687a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f10688b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10689c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f10690d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f10691e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bn bnVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i9) {
        super(bnVar, taskCompletionSource);
        this.f10691e = bnVar;
        this.f10687a = bundle;
        this.f10688b = activity;
        this.f10689c = taskCompletionSource2;
        this.f10690d = i9;
    }

    @Override // v4.z
    public final void b() {
        v4.y yVar;
        at atVar;
        if (bn.k(this.f10691e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f10691e;
            v4.d dVar = bnVar.f10701a;
            v4.o oVar = (v4.o) dVar.f17126n;
            Bundle bundle = this.f10687a;
            atVar = bnVar.f10705e;
            as a2 = atVar.a(this.f10688b, this.f10689c, dVar);
            v4.m mVar = (v4.m) oVar;
            mVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(mVar.f17109b);
            int i9 = v4.k.f17131a;
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a2);
            mVar.d(6, obtain);
        } catch (RemoteException e9) {
            bn bnVar2 = this.f10691e;
            int i10 = this.f10690d;
            yVar = bnVar2.f10702b;
            yVar.a(e9, "requestAndShowDialog(%s)", Integer.valueOf(i10));
            this.f10689c.trySetException(new StandardIntegrityException(-100, e9));
        }
    }
}
