package io.sentry;

import io.sentry.Scope;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class G0 implements Scope.IWithPropagationContext {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8555H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ IScope f8556L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ PropagationContext f8557M;

    public /* synthetic */ G0(IScope iScope, PropagationContext propagationContext, int i6) {
        this.f8555H = i6;
        this.f8556L = iScope;
        this.f8557M = propagationContext;
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public final void accept(PropagationContext propagationContext) {
        switch (this.f8555H) {
            case 0:
                this.f8556L.setPropagationContext(this.f8557M);
                return;
            default:
                this.f8556L.setPropagationContext(this.f8557M);
                return;
        }
    }
}
