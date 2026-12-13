package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import u3.C1285d;
import u3.C1287f;

/* renamed from: com.google.android.gms.common.internal.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0576k extends AbstractC0571f implements com.google.android.gms.common.api.g {
    private static volatile Executor zaa;
    private final C0573h zab;
    private final Set zac;
    private final Account zad;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC0576k(Context context, Looper looper, int i9, C0573h c0573h, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        super(context, looper, r3, i9, new C0583s(interfaceC0547f), new C0583s(interfaceC0556o), c0573h.f10152e);
        P a2 = AbstractC0577l.a(context);
        Object obj = C1287f.f16541c;
        D.g(interfaceC0547f);
        D.g(interfaceC0556o);
        this.zab = c0573h;
        this.zad = null;
        Set<Scope> set = c0573h.f10149b;
        Set<Scope> validateScopes = validateScopes(set);
        Iterator<Scope> it = validateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.zac = validateScopes;
    }

    public static void zag(Executor executor) {
        zaa = executor;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public Executor getBindServiceExecutor() {
        return zaa;
    }

    public final C0573h getClientSettings() {
        return this.zab;
    }

    public C1285d[] getRequiredFeatures() {
        return new C1285d[0];
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.g
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.EMPTY_SET;
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }
}
