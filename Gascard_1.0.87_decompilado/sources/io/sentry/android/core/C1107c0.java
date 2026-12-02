package io.sentry.android.core;

import O2.AbstractC0339s5;
import android.content.Context;
import android.content.SharedPreferences;
import io.sentry.IScope;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;
import io.sentry.Session;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1107c0 implements Scope.IWithSession, ScopeCallback, b3.f {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Object f9091H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ boolean f9092L;

    public /* synthetic */ C1107c0(Object obj, boolean z3) {
        this.f9091H = obj;
        this.f9092L = z3;
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
        InternalSentrySdk.lambda$updateSessionNonTerminating$1((SentryOptions) this.f9091H, this.f9092L, session);
    }

    @Override // b3.f
    public void c(Object obj) {
        SharedPreferences.Editor edit = AbstractC0339s5.a((Context) this.f9091H).edit();
        edit.putBoolean("proxy_retention", this.f9092L);
        edit.apply();
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        InternalSentrySdk.lambda$updateSessionNonTerminating$2((SentryOptions) this.f9091H, this.f9092L, iScope);
    }
}
