package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import l0.AbstractComponentCallbacksC0965x;

/* loaded from: classes.dex */
public final class Y extends AbstractComponentCallbacksC0965x implements InterfaceC0553l {

    /* renamed from: l0, reason: collision with root package name */
    public static final WeakHashMap f10041l0 = new WeakHashMap();

    /* renamed from: k0, reason: collision with root package name */
    public final D0.k f10042k0 = new D0.k();

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void B(int i9, int i10, Intent intent) {
        super.B(i9, i10, intent);
        Iterator it = ((Map) this.f10042k0.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onActivityResult(i9, i10, intent);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        this.f10042k0.v(bundle);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void F() {
        this.f13982S = true;
        D0.k kVar = this.f10042k0;
        kVar.f1284a = 5;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onDestroy();
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void L() {
        this.f13982S = true;
        D0.k kVar = this.f10042k0;
        kVar.f1284a = 3;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onResume();
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        this.f10042k0.w(bundle);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void N() {
        this.f13982S = true;
        D0.k kVar = this.f10042k0;
        kVar.f1284a = 2;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onStart();
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void O() {
        this.f13982S = true;
        D0.k kVar = this.f10042k0;
        kVar.f1284a = 4;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onStop();
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0553l
    public final void c(String str, AbstractC0552k abstractC0552k) {
        this.f10042k0.t(str, abstractC0552k);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0553l
    public final AbstractC0552k d(Class cls, String str) {
        return (AbstractC0552k) cls.cast(((Map) this.f10042k0.f1285b).get(str));
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.m(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f10042k0.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }
}
