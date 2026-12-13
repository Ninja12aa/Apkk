package l0;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0398i;
import java.util.LinkedHashMap;
import o0.C1021b;

/* renamed from: l0.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0940X implements InterfaceC0398i, O1.f, androidx.lifecycle.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractComponentCallbacksC0965x f13845a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.Z f13846b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.android.material.timepicker.e f13847c;

    /* renamed from: d, reason: collision with root package name */
    public C0410v f13848d = null;

    /* renamed from: e, reason: collision with root package name */
    public I0.f f13849e = null;

    public C0940X(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, androidx.lifecycle.Z z8, com.google.android.material.timepicker.e eVar) {
        this.f13845a = abstractComponentCallbacksC0965x;
        this.f13846b = z8;
        this.f13847c = eVar;
    }

    @Override // O1.f
    public final O1.e b() {
        d();
        return (O1.e) this.f13849e.f3032d;
    }

    public final void c(EnumC0402m enumC0402m) {
        this.f13848d.e(enumC0402m);
    }

    public final void d() {
        if (this.f13848d == null) {
            this.f13848d = new C0410v(this);
            I0.f fVar = new I0.f(this);
            this.f13849e = fVar;
            fVar.b();
            this.f13847c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC0398i
    public final C1021b g() {
        Application application;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13845a;
        Context applicationContext = abstractComponentCallbacksC0965x.U().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C1021b c1021b = new C1021b(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1021b.f10757a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.W.f9088d, application);
        }
        linkedHashMap.put(androidx.lifecycle.P.f9071a, abstractComponentCallbacksC0965x);
        linkedHashMap.put(androidx.lifecycle.P.f9072b, this);
        Bundle bundle = abstractComponentCallbacksC0965x.f13999f;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.P.f9073c, bundle);
        }
        return c1021b;
    }

    @Override // androidx.lifecycle.a0
    public final androidx.lifecycle.Z j() {
        d();
        return this.f13846b;
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        d();
        return this.f13848d;
    }
}
