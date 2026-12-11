package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC0691p;
import g.AbstractC1337h;
import g.InterfaceC1338i;
import w0.InterfaceC1823h;
import w0.InterfaceC1827l;

/* loaded from: classes.dex */
public final class L extends T implements l0.d, l0.e, k0.s, k0.t, androidx.lifecycle.e0, e.x, InterfaceC1338i, b1.g, n0, InterfaceC1823h {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ M f5869W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(M m6) {
        super(m6);
        this.f5869W = m6;
    }

    @Override // androidx.fragment.app.n0
    public final void a(H h6) {
        this.f5869W.onAttachFragment(h6);
    }

    @Override // w0.InterfaceC1823h
    public final void addMenuProvider(InterfaceC1827l interfaceC1827l) {
        this.f5869W.addMenuProvider(interfaceC1827l);
    }

    @Override // l0.d
    public final void addOnConfigurationChangedListener(v0.a aVar) {
        this.f5869W.addOnConfigurationChangedListener(aVar);
    }

    @Override // k0.s
    public final void addOnMultiWindowModeChangedListener(v0.a aVar) {
        this.f5869W.addOnMultiWindowModeChangedListener(aVar);
    }

    @Override // k0.t
    public final void addOnPictureInPictureModeChangedListener(v0.a aVar) {
        this.f5869W.addOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // l0.e
    public final void addOnTrimMemoryListener(v0.a aVar) {
        this.f5869W.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.P
    public final View b(int i5) {
        return this.f5869W.findViewById(i5);
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        Window window = this.f5869W.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // g.InterfaceC1338i
    public final AbstractC1337h getActivityResultRegistry() {
        return this.f5869W.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.InterfaceC0695u
    public final AbstractC0691p getLifecycle() {
        return this.f5869W.mFragmentLifecycleRegistry;
    }

    @Override // e.x
    public final e.w getOnBackPressedDispatcher() {
        return this.f5869W.getOnBackPressedDispatcher();
    }

    @Override // b1.g
    public final b1.e getSavedStateRegistry() {
        return this.f5869W.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.e0
    public final androidx.lifecycle.d0 getViewModelStore() {
        return this.f5869W.getViewModelStore();
    }

    @Override // w0.InterfaceC1823h
    public final void removeMenuProvider(InterfaceC1827l interfaceC1827l) {
        this.f5869W.removeMenuProvider(interfaceC1827l);
    }

    @Override // l0.d
    public final void removeOnConfigurationChangedListener(v0.a aVar) {
        this.f5869W.removeOnConfigurationChangedListener(aVar);
    }

    @Override // k0.s
    public final void removeOnMultiWindowModeChangedListener(v0.a aVar) {
        this.f5869W.removeOnMultiWindowModeChangedListener(aVar);
    }

    @Override // k0.t
    public final void removeOnPictureInPictureModeChangedListener(v0.a aVar) {
        this.f5869W.removeOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // l0.e
    public final void removeOnTrimMemoryListener(v0.a aVar) {
        this.f5869W.removeOnTrimMemoryListener(aVar);
    }
}
