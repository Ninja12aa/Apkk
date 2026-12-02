package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b extends BaseGmsClient implements Api.Client, zaj {
    private final t1.c F;
    private final Set G;
    private final Account H;

    /* JADX INFO: Access modifiers changed from: protected */
    public b(Context context, Looper looper, int i6, t1.c cVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, i6, cVar, (ConnectionCallbacks) connectionCallbacks, (OnConnectionFailedListener) onConnectionFailedListener);
    }

    private final Set p0(Set set) {
        Set o02 = o0(set);
        Iterator it = o02.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return o02;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Executor B() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Set H() {
        return this.G;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public Set d() {
        if (t()) {
            return this.G;
        }
        return Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Account z() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(Context context, Looper looper, int i6, t1.c cVar, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, c.a(context), com.google.android.gms.common.a.p(), i6, cVar, (ConnectionCallbacks) t1.e.m(connectionCallbacks), (OnConnectionFailedListener) t1.e.m(onConnectionFailedListener));
    }

    protected b(Context context, Looper looper, c cVar, com.google.android.gms.common.a aVar, int i6, t1.c cVar2, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, cVar, aVar, i6, connectionCallbacks == null ? null : new d(connectionCallbacks), onConnectionFailedListener != null ? new e(onConnectionFailedListener) : null, cVar2.h());
        this.F = cVar2;
        this.H = cVar2.a();
        this.G = p0(cVar2.c());
    }

    protected Set o0(Set set) {
        return set;
    }
}
