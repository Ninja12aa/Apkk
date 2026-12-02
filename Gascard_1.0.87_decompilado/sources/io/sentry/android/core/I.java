package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0722u;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I implements DefaultLifecycleObserver {

    /* renamed from: H, reason: collision with root package name */
    public final H f8925H = new H(0, this);

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ J f8926L;

    public I(J j) {
        this.f8926L = j;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC0722u interfaceC0722u) {
        this.f8926L.f8936Q = Boolean.FALSE;
        Iterator it = this.f8925H.iterator();
        while (it.hasNext()) {
            ((G) it.next()).b();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC0722u interfaceC0722u) {
        this.f8926L.f8936Q = Boolean.TRUE;
        Iterator it = this.f8925H.iterator();
        while (it.hasNext()) {
            ((G) it.next()).o();
        }
    }
}
