package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class ag extends v4.z {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f10629a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f10630b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10631c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f10632d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f10633e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(aj ajVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i9) {
        super(taskCompletionSource);
        this.f10633e = ajVar;
        this.f10629a = bundle;
        this.f10630b = activity;
        this.f10631c = taskCompletionSource2;
        this.f10632d = i9;
    }

    @Override // v4.z
    public final void b() {
        v4.y yVar;
        at atVar;
        try {
            aj ajVar = this.f10633e;
            v4.t tVar = (v4.t) ajVar.f10638a.f17126n;
            Bundle bundle = this.f10629a;
            atVar = ajVar.f10641d;
            as a2 = atVar.a(this.f10630b, this.f10631c, ajVar.f10638a);
            v4.r rVar = (v4.r) tVar;
            rVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(rVar.f17109b);
            int i9 = v4.k.f17131a;
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a2);
            rVar.d(3, obtain);
        } catch (RemoteException e9) {
            aj ajVar2 = this.f10633e;
            int i10 = this.f10632d;
            yVar = ajVar2.f10639b;
            yVar.a(e9, "requestAndShowDialog(%s)", Integer.valueOf(i10));
            this.f10631c.trySetException(new IntegrityServiceException(-100, e9));
        }
    }
}
