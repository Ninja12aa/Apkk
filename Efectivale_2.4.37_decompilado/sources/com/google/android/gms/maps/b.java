package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IUiSettingsDelegate;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final IUiSettingsDelegate f7868a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(IUiSettingsDelegate iUiSettingsDelegate) {
        this.f7868a = iUiSettingsDelegate;
    }

    public void a(boolean z6) {
        try {
            this.f7868a.f0(z6);
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    public void b(boolean z6) {
        try {
            this.f7868a.j(z6);
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }

    public void c(boolean z6) {
        try {
            this.f7868a.i(z6);
        } catch (RemoteException e6) {
            throw new p2.d(e6);
        }
    }
}
