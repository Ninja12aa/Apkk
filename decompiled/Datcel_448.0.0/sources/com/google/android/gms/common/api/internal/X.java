package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class X extends Fragment implements InterfaceC0553l {

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f10039b = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final D0.k f10040a = new D0.k();

    @Override // com.google.android.gms.common.api.internal.InterfaceC0553l
    public final void c(String str, AbstractC0552k abstractC0552k) {
        this.f10040a.t(str, abstractC0552k);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0553l
    public final AbstractC0552k d(Class cls, String str) {
        return (AbstractC0552k) cls.cast(((Map) this.f10040a.f1285b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f10040a.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0553l
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        Iterator it = ((Map) this.f10040a.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onActivityResult(i9, i10, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10040a.v(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        D0.k kVar = this.f10040a;
        kVar.f1284a = 5;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        D0.k kVar = this.f10040a;
        kVar.f1284a = 3;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f10040a.w(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        D0.k kVar = this.f10040a;
        kVar.f1284a = 2;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        D0.k kVar = this.f10040a;
        kVar.f1284a = 4;
        Iterator it = ((Map) kVar.f1285b).values().iterator();
        while (it.hasNext()) {
            ((AbstractC0552k) it.next()).onStop();
        }
    }
}
