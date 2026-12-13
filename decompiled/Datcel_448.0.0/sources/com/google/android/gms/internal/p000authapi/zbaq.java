package com.google.android.gms.internal.p000authapi;

import O6.B;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.C0548g;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;
import o3.b;
import o3.c;
import o3.d;
import o3.e;
import o3.f;
import o3.g;
import o3.n;
import o3.o;
import o3.t;
import r2.AbstractC1192f;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zbaq extends l implements n {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;
    private final String zbd;

    static {
        h hVar = new h();
        zba = hVar;
        zbal zbalVar = new zbal();
        zbb = zbalVar;
        zbc = new i("Auth.Api.Identity.SignIn.API", zbalVar, hVar);
    }

    public zbaq(Activity activity, t tVar) {
        super(activity, activity, zbc, tVar, k.f10088c);
        this.zbd = zbat.zba();
    }

    @Override // o3.n
    public final Task<g> beginSignIn(f fVar) {
        D.g(fVar);
        b bVar = fVar.f14581b;
        D.g(bVar);
        e eVar = fVar.f14580a;
        D.g(eVar);
        d dVar = fVar.f14585f;
        D.g(dVar);
        c cVar = fVar.f14586t;
        D.g(cVar);
        final f fVar2 = new f(eVar, bVar, this.zbd, fVar.f14583d, fVar.f14584e, dVar, cVar);
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zbas.zba};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api.zbaj
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zbam zbamVar = new zbam(zbaq.this, (TaskCompletionSource) obj2);
                zbw zbwVar = (zbw) ((zbar) obj).getService();
                f fVar3 = fVar2;
                D.g(fVar3);
                zbwVar.zbc(zbamVar, fVar3);
            }
        };
        a2.f5047c = false;
        a2.f5046b = 1553;
        return doRead(a2.a());
    }

    public final String getPhoneNumberFromIntent(Intent intent) {
        Status status = Status.f9976t;
        if (intent == null) {
            throw new j(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : AbstractC1192f.c(byteArrayExtra, creator));
        if (status2 == null) {
            throw new j(Status.f9978v);
        }
        if (!status2.h()) {
            throw new j(status2);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new j(status);
    }

    public final Task<PendingIntent> getPhoneNumberHintIntent(final o3.i iVar) {
        D.g(iVar);
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zbas.zbh};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api.zbah
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zbaq.this.zba(iVar, (zbar) obj, (TaskCompletionSource) obj2);
            }
        };
        a2.f5046b = 1653;
        return doRead(a2.a());
    }

    public final o getSignInCredentialFromIntent(Intent intent) {
        Status status = Status.f9976t;
        if (intent == null) {
            throw new j(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : AbstractC1192f.c(byteArrayExtra, creator));
        if (status2 == null) {
            throw new j(Status.f9978v);
        }
        if (!status2.h()) {
            throw new j(status2);
        }
        Parcelable.Creator<o> creator2 = o.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        o oVar = (o) (byteArrayExtra2 != null ? AbstractC1192f.c(byteArrayExtra2, creator2) : null);
        if (oVar != null) {
            return oVar;
        }
        throw new j(status);
    }

    @Override // o3.n
    public final Task<PendingIntent> getSignInIntent(o3.j jVar) {
        D.g(jVar);
        String str = jVar.f14589a;
        D.g(str);
        final o3.j jVar2 = new o3.j(str, jVar.f14590b, this.zbd, jVar.f14592d, jVar.f14593e, jVar.f14594f);
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zbas.zbf};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api.zbak
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zbao zbaoVar = new zbao(zbaq.this, (TaskCompletionSource) obj2);
                zbw zbwVar = (zbw) ((zbar) obj).getService();
                o3.j jVar3 = jVar2;
                D.g(jVar3);
                zbwVar.zbe(zbaoVar, jVar3);
            }
        };
        a2.f5046b = 1555;
        return doRead(a2.a());
    }

    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = com.google.android.gms.common.api.o.f10091a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((com.google.android.gms.common.api.o) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        C0548g.a();
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zbas.zbb};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api.zbai
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zbaq.this.zbb((zbar) obj, (TaskCompletionSource) obj2);
            }
        };
        a2.f5047c = false;
        a2.f5046b = 1554;
        return doWrite(a2.a());
    }

    public final /* synthetic */ void zba(o3.i iVar, zbar zbarVar, TaskCompletionSource taskCompletionSource) {
        ((zbw) zbarVar.getService()).zbd(new zbap(this, taskCompletionSource), iVar, this.zbd);
    }

    public final /* synthetic */ void zbb(zbar zbarVar, TaskCompletionSource taskCompletionSource) {
        ((zbw) zbarVar.getService()).zbf(new zban(this, taskCompletionSource), this.zbd);
    }

    public zbaq(Context context, t tVar) {
        super(context, null, zbc, tVar, k.f10088c);
        this.zbd = zbat.zba();
    }
}
