package com.google.android.gms.common.api.internal;

import android.content.Context;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.signin.zae;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q extends v {

    /* renamed from: e, reason: collision with root package name */
    private final Map f7266e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ w f7267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, Map map) {
        super(wVar, null);
        this.f7267f = wVar;
        this.f7266e = map;
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final void a() {
        com.google.android.gms.common.b bVar;
        Context context;
        boolean z6;
        Context context2;
        e0 e0Var;
        zae zaeVar;
        zae zaeVar2;
        e0 e0Var2;
        Context context3;
        boolean z7;
        bVar = this.f7267f.f7289d;
        t1.s sVar = new t1.s(bVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Api.Client client : this.f7266e.keySet()) {
            if (client.m()) {
                z7 = ((n) this.f7266e.get(client)).f7249c;
                if (!z7) {
                    arrayList.add(client);
                }
            }
            arrayList2.add(client);
        }
        int i6 = 0;
        int i7 = -1;
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            while (i6 < size) {
                Api.Client client2 = (Api.Client) arrayList2.get(i6);
                context3 = this.f7267f.f7288c;
                i7 = sVar.b(context3, client2);
                i6++;
                if (i7 == 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList.size();
            while (i6 < size2) {
                Api.Client client3 = (Api.Client) arrayList.get(i6);
                context = this.f7267f.f7288c;
                i7 = sVar.b(context, client3);
                i6++;
                if (i7 != 0) {
                    break;
                }
            }
        }
        if (i7 != 0) {
            ConnectionResult connectionResult = new ConnectionResult(i7, null);
            w wVar = this.f7267f;
            e0Var2 = wVar.f7286a;
            e0Var2.k(new o(this, wVar, connectionResult));
            return;
        }
        w wVar2 = this.f7267f;
        z6 = wVar2.f7298m;
        if (z6) {
            zaeVar = wVar2.f7296k;
            if (zaeVar != null) {
                zaeVar2 = wVar2.f7296k;
                zaeVar2.u();
            }
        }
        for (Api.Client client4 : this.f7266e.keySet()) {
            BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks = (BaseGmsClient.ConnectionProgressReportCallbacks) this.f7266e.get(client4);
            if (client4.m()) {
                context2 = this.f7267f.f7288c;
                if (sVar.b(context2, client4) != 0) {
                    w wVar3 = this.f7267f;
                    e0Var = wVar3.f7286a;
                    e0Var.k(new p(this, wVar3, connectionProgressReportCallbacks));
                }
            }
            client4.i(connectionProgressReportCallbacks);
        }
    }
}
