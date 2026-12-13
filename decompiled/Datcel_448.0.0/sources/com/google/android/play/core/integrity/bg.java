package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bg extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f10682a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f10683b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f10684c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10685d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f10686e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bn bnVar, TaskCompletionSource taskCompletionSource, int i9, String str, long j9, long j10, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f10686e = bnVar;
        this.f10682a = str;
        this.f10683b = j9;
        this.f10684c = j10;
        this.f10685d = taskCompletionSource2;
    }

    @Override // v4.z
    public final void b() {
        v4.y yVar;
        if (bn.k(this.f10686e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f10686e;
            v4.o oVar = (v4.o) bnVar.f10701a.f17126n;
            Bundle a2 = bn.a(bnVar, this.f10682a, this.f10683b, this.f10684c, 0);
            bk bkVar = new bk(this.f10686e, this.f10685d, this.f10683b);
            v4.m mVar = (v4.m) oVar;
            mVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(mVar.f17109b);
            int i9 = v4.k.f17131a;
            obtain.writeInt(1);
            a2.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(bkVar);
            mVar.d(3, obtain);
        } catch (RemoteException e9) {
            bn bnVar2 = this.f10686e;
            String str = this.f10682a;
            yVar = bnVar2.f10702b;
            yVar.a(e9, "requestExpressIntegrityToken(%s, %s)", str, Long.valueOf(this.f10683b));
            this.f10685d.trySetException(new StandardIntegrityException(-100, e9));
        }
    }
}
