package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import u3.C1283b;

/* loaded from: classes.dex */
public final class J extends B {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f10116g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10117h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(AbstractC0571f abstractC0571f, int i9, IBinder iBinder, Bundle bundle) {
        super(abstractC0571f, i9, bundle);
        this.f10117h = abstractC0571f;
        this.f10116g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.B
    public final boolean a() {
        IBinder iBinder = this.f10116g;
        try {
            D.g(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0571f abstractC0571f = this.f10117h;
            if (!abstractC0571f.getServiceDescriptor().equals(interfaceDescriptor)) {
                String serviceDescriptor = abstractC0571f.getServiceDescriptor();
                StringBuilder sb = new StringBuilder(String.valueOf(serviceDescriptor).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(serviceDescriptor);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface createServiceInterface = abstractC0571f.createServiceInterface(iBinder);
            if (createServiceInterface == null || !(abstractC0571f.zze(2, 4, createServiceInterface) || abstractC0571f.zze(3, 4, createServiceInterface))) {
                return false;
            }
            abstractC0571f.zzn(null);
            InterfaceC0567b zzk = abstractC0571f.zzk();
            abstractC0571f.getConnectionHint();
            if (zzk == null) {
                return true;
            }
            ((InterfaceC0547f) ((C0583s) abstractC0571f.zzk()).f10194a).e();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.B
    public final void b(C1283b c1283b) {
        AbstractC0571f abstractC0571f = this.f10117h;
        if (abstractC0571f.zzl() != null) {
            ((InterfaceC0556o) ((C0583s) abstractC0571f.zzl()).f10194a).g(c1283b);
        }
        abstractC0571f.onConnectionFailed(c1283b);
    }
}
