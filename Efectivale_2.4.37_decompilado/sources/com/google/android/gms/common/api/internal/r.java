package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r extends v {

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f7272e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ w f7273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(w wVar, ArrayList arrayList) {
        super(wVar, null);
        this.f7273f = wVar;
        this.f7272e = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final void a() {
        e0 e0Var;
        IAccountAccessor iAccountAccessor;
        e0 e0Var2;
        w wVar = this.f7273f;
        e0Var = wVar.f7286a;
        e0Var.f7202q.f7149p = w.x(wVar);
        ArrayList arrayList = this.f7272e;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Api.Client client = (Api.Client) arrayList.get(i6);
            w wVar2 = this.f7273f;
            iAccountAccessor = wVar2.f7300o;
            e0Var2 = wVar2.f7286a;
            client.e(iAccountAccessor, e0Var2.f7202q.f7149p);
        }
    }
}
