package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class af extends v4.z {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f10624a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Long f10625b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10626c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f10627d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f10628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(aj ajVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f10628e = ajVar;
        this.f10624a = bArr;
        this.f10625b = l;
        this.f10626c = taskCompletionSource2;
        this.f10627d = integrityTokenRequest;
    }

    @Override // v4.z
    public final void a(Exception exc) {
        if (exc instanceof v4.e) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // v4.z
    public final void b() {
        v4.y yVar;
        try {
            aj ajVar = this.f10628e;
            v4.t tVar = (v4.t) ajVar.f10638a.f17126n;
            Bundle a2 = aj.a(ajVar, this.f10624a, this.f10625b, null);
            ai aiVar = new ai(this.f10628e, this.f10626c);
            v4.r rVar = (v4.r) tVar;
            rVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(rVar.f17109b);
            int i9 = v4.k.f17131a;
            obtain.writeInt(1);
            a2.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(aiVar);
            rVar.d(2, obtain);
        } catch (RemoteException e9) {
            aj ajVar2 = this.f10628e;
            IntegrityTokenRequest integrityTokenRequest = this.f10627d;
            yVar = ajVar2.f10639b;
            yVar.a(e9, "requestIntegrityToken(%s)", integrityTokenRequest);
            this.f10626c.trySetException(new IntegrityServiceException(-100, e9));
        }
    }
}
