package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.internal.common.zzg;
import java.util.Objects;
import u3.C1283b;

/* loaded from: classes.dex */
public final class G extends zzg {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0571f f10111a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(AbstractC0571f abstractC0571f, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC0571f);
        this.f10111a = abstractC0571f;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        B b9;
        AbstractC0571f abstractC0571f = this.f10111a;
        if (abstractC0571f.zzd.get() != message.arg1) {
            int i9 = message.what;
            if ((i9 == 2 || i9 == 1 || i9 == 7) && (b9 = (B) message.obj) != null) {
                synchronized (b9) {
                    b9.f10099a = null;
                }
                AbstractC0571f abstractC0571f2 = b9.f10101c;
                synchronized (abstractC0571f2.zzj()) {
                    abstractC0571f2.zzj().remove(b9);
                }
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !abstractC0571f.enableLocalFallback()) || message.what == 5)) && !abstractC0571f.isConnecting()) {
            B b10 = (B) message.obj;
            if (b10 != null) {
                synchronized (b10) {
                    b10.f10099a = null;
                }
                AbstractC0571f abstractC0571f3 = b10.f10101c;
                synchronized (abstractC0571f3.zzj()) {
                    abstractC0571f3.zzj().remove(b10);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            abstractC0571f.zzn(new C1283b(message.arg2));
            if (abstractC0571f.zzg() && !abstractC0571f.zzo()) {
                abstractC0571f.zzd(3, null);
                return;
            }
            C1283b zzm = abstractC0571f.zzm() != null ? abstractC0571f.zzm() : new C1283b(8);
            abstractC0571f.zzc.a(zzm);
            abstractC0571f.onConnectionFailed(zzm);
            return;
        }
        if (i11 == 5) {
            C1283b zzm2 = abstractC0571f.zzm() != null ? abstractC0571f.zzm() : new C1283b(8);
            abstractC0571f.zzc.a(zzm2);
            abstractC0571f.onConnectionFailed(zzm2);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            C1283b c1283b = new C1283b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC0571f.zzc.a(c1283b);
            abstractC0571f.onConnectionFailed(c1283b);
            return;
        }
        if (i11 == 6) {
            abstractC0571f.zzd(5, null);
            if (abstractC0571f.zzk() != null) {
                ((InterfaceC0547f) ((C0583s) abstractC0571f.zzk()).f10194a).d(message.arg2);
            }
            abstractC0571f.onConnectionSuspended(message.arg2);
            abstractC0571f.zze(5, 1, null);
            return;
        }
        if (i11 == 2 && !abstractC0571f.isConnected()) {
            B b11 = (B) message.obj;
            if (b11 != null) {
                synchronized (b11) {
                    b11.f10099a = null;
                }
                AbstractC0571f abstractC0571f4 = b11.f10101c;
                synchronized (abstractC0571f4.zzj()) {
                    abstractC0571f4.zzj().remove(b11);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 != 2 && i12 != 1 && i12 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i12);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        B b12 = (B) message.obj;
        synchronized (b12) {
            try {
                bool = b12.f10099a;
                if (b12.f10100b) {
                    String obj2 = b12.toString();
                    StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(obj2);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC0571f abstractC0571f5 = b12.f10104f;
            int i13 = b12.f10102d;
            if (i13 != 0) {
                abstractC0571f5.zzd(1, null);
                Bundle bundle = b12.f10103e;
                b12.b(new C1283b(i13, bundle != null ? (PendingIntent) bundle.getParcelable(AbstractC0571f.KEY_PENDING_INTENT) : null));
            } else if (!b12.a()) {
                abstractC0571f5.zzd(1, null);
                b12.b(new C1283b(8, null));
            }
        }
        synchronized (b12) {
            b12.f10100b = true;
        }
        synchronized (b12) {
            b12.f10099a = null;
        }
        AbstractC0571f abstractC0571f6 = b12.f10101c;
        synchronized (abstractC0571f6.zzj()) {
            abstractC0571f6.zzj().remove(b12);
        }
    }
}
