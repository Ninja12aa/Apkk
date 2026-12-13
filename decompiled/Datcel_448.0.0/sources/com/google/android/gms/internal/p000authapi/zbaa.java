package com.google.android.gms.internal.p000authapi;

import O6.B;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import o3.C1030a;
import o3.q;
import r2.AbstractC1192f;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zbaa extends l {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;

    static {
        h hVar = new h();
        zba = hVar;
        zby zbyVar = new zby();
        zbb = zbyVar;
        zbc = new i("Auth.Api.Identity.Authorization.API", zbyVar, hVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zbaa(Activity activity, q qVar) {
        super(activity, activity, r3, new q(r8), k.f10088c);
        i iVar = zbc;
        String str = qVar.f14611a;
        if (str != null) {
            D.d(str);
        }
        String zba2 = zbat.zba();
        D.d(zba2);
    }

    public final Task<C1030a> authorize(AuthorizationRequest authorizationRequest) {
        String str;
        boolean z8;
        boolean z9;
        boolean z10;
        String str2;
        D.g(authorizationRequest);
        ArrayList arrayList = authorizationRequest.f9917a;
        D.a("requestedScopes cannot be null or empty", (arrayList == null || arrayList.isEmpty()) ? false : true);
        String str3 = null;
        String str4 = authorizationRequest.f9922f;
        if (str4 != null) {
            D.d(str4);
            str = str4;
        } else {
            str = null;
        }
        Account account = authorizationRequest.f9921e;
        Account account2 = account != null ? account : null;
        boolean z11 = authorizationRequest.f9920d;
        String str5 = authorizationRequest.f9918b;
        if (!z11 || str5 == null) {
            z8 = false;
        } else {
            z8 = true;
            str3 = str5;
        }
        if (!authorizationRequest.f9919c || str5 == null) {
            z9 = false;
            z10 = false;
            str2 = str3;
        } else {
            D.a("two different server client ids provided", str3 == null || str3.equals(str5));
            z10 = authorizationRequest.f9924u;
            str2 = str5;
            z9 = true;
        }
        final AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(arrayList, str2, z9, z8, account2, str, ((q) getApiOptions()).f14611a, z10);
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zbas.zbc};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api.zbx
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zbz zbzVar = new zbz(zbaa.this, (TaskCompletionSource) obj2);
                zbk zbkVar = (zbk) ((zbg) obj).getService();
                AuthorizationRequest authorizationRequest3 = authorizationRequest2;
                D.g(authorizationRequest3);
                zbkVar.zbc(zbzVar, authorizationRequest3);
            }
        };
        a2.f5047c = false;
        a2.f5046b = 1534;
        return doRead(a2.a());
    }

    public final C1030a getAuthorizationResultFromIntent(Intent intent) {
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
        Parcelable.Creator<C1030a> creator2 = C1030a.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("authorization_result");
        C1030a c1030a = (C1030a) (byteArrayExtra2 != null ? AbstractC1192f.c(byteArrayExtra2, creator2) : null);
        if (c1030a != null) {
            return c1030a;
        }
        throw new j(status);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zbaa(Context context, q qVar) {
        super(context, null, r3, new q(r8), k.f10088c);
        i iVar = zbc;
        String str = qVar.f14611a;
        if (str != null) {
            D.d(str);
        }
        String zba2 = zbat.zba();
        D.d(zba2);
    }
}
