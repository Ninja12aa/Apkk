package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bf extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f10679a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10680b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10681c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(bn bnVar, TaskCompletionSource taskCompletionSource, int i9, long j9, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f10681c = bnVar;
        this.f10679a = j9;
        this.f10680b = taskCompletionSource2;
    }

    @Override // v4.z
    public final void b() {
        v4.y yVar;
        if (bn.k(this.f10681c)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f10681c;
            v4.o oVar = (v4.o) bnVar.f10701a.f17126n;
            Bundle b9 = bn.b(bnVar, this.f10679a, 0);
            bl blVar = new bl(this.f10681c, this.f10680b);
            v4.m mVar = (v4.m) oVar;
            mVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(mVar.f17109b);
            int i9 = v4.k.f17131a;
            obtain.writeInt(1);
            b9.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(blVar);
            mVar.d(2, obtain);
        } catch (RemoteException e9) {
            bn bnVar2 = this.f10681c;
            long j9 = this.f10679a;
            yVar = bnVar2.f10702b;
            yVar.a(e9, "warmUpIntegrityToken(%s)", Long.valueOf(j9));
            this.f10680b.trySetException(new StandardIntegrityException(-100, e9));
        }
    }
}
