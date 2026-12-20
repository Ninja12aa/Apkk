package com.genexus.android.core.activities;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MenuItem;
import com.google.common.net.HttpHeaders;
import java.util.Collections;
import java.util.Iterator;
import x2.h1;

/* loaded from: classes.dex */
public class GenexusActivity extends s4.o implements e5.g {
    private boolean D;
    private e5.i E = new f5.b(this);
    private z2.b F;

    /* JADX WARN: Multi-variable type inference failed */
    private void x0(s4.a aVar, z2.a aVar2, z2.b bVar, z2.d dVar, f3.b bVar2) {
        if (aVar != 0) {
            h1 p10 = aVar.p();
            if (p10.e() == null) {
                p10 = p();
            }
            e3.h0 h0Var = bVar.f36699b;
            if (h0Var instanceof e3.c0) {
                s4.n nVar = (s4.n) aVar;
                k0(nVar, aVar2, bVar, dVar, bVar2);
                nVar.F(dVar.f36709c);
            } else if (h0Var instanceof e3.g) {
                s4.d dVar2 = (s4.d) aVar;
                dVar2.M((e3.g) h0Var, p().h());
                q0(dVar2);
                u0(dVar2);
            }
            String Y = bVar.f36699b.Y();
            String l10 = u3.g0.f34456a.get().l();
            if (Y != null && !Y.equals(l10)) {
                d0(p10, bVar);
            }
            u3.g0.f34456a.getLifecycle().i((s4.j) aVar);
        }
    }

    @Override // s4.k
    public void E(s4.a aVar) {
        Iterator it = aVar.t().iterator();
        while (it.hasNext()) {
            E((s4.a) it.next());
        }
        if (aVar instanceof s4.n) {
            f0((s4.n) aVar);
        }
        w0(aVar);
    }

    @Override // s4.k
    public s4.a Q(z2.a aVar, z2.b bVar, z2.d dVar, f3.b bVar2) {
        s4.a a10 = s4.e.a(bVar);
        x0(a10, aVar, bVar, dVar, bVar2);
        r0(a10);
        if (dVar.f36707a && !dVar.f36710d) {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("NotificationAction");
            String stringExtra2 = intent.getStringExtra("NotificationParams");
            String stringExtra3 = intent.getStringExtra("NotificationObject");
            if (!TextUtils.isEmpty(stringExtra)) {
                if (!stringExtra.equals(HttpHeaders.LINK) || stringExtra2.isEmpty()) {
                    u3.g0.f34469n.g(this, stringExtra, stringExtra2, stringExtra3);
                } else {
                    k.A(this, stringExtra2);
                }
            }
        }
        return a10;
    }

    @Override // androidx.appcompat.app.d, androidx.core.app.g, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 160) {
            keyEvent = new KeyEvent(keyEvent.getAction(), 66);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean isActive() {
        return this.D;
    }

    @Override // s4.o
    protected boolean j0(b bVar) {
        e3.g gVar;
        Intent intent = getIntent();
        if (bVar.x(getIntent())) {
            this.F = bVar.q().c().f();
        } else if (x3.v.d(intent.getStringExtra("DashBoardMetadata")) && (gVar = (e3.g) u3.g0.f34456a.getDefinition().s(intent.getStringExtra("DashBoardMetadata"))) != null) {
            this.F = new z2.b(gVar, (short) 0, Collections.emptyList());
        }
        z2.b bVar2 = this.F;
        if (bVar2 != null) {
            this.E = e5.h.a(this, bVar2.f36699b);
        }
        return this.F != null;
    }

    @Override // s4.o
    protected boolean l0(b bVar, Bundle bundle, s4.p pVar) {
        this.E.onCreate(bundle);
        return this.E.h(this.F, pVar);
    }

    @Override // s4.o, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.E.l()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.E.onConfigurationChanged(configuration);
        u3.g0.f34465j.b("Activity on onConfigurationChanged");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.E.onKeyUp(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // s4.o, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.E.a(menuItem)) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // s4.o, androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        this.E.onPause();
        this.D = false;
        super.onPause();
    }

    @Override // androidx.appcompat.app.d, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.E.f(bundle);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.E.k();
    }

    @Override // s4.o, com.genexus.android.core.activities.y, androidx.fragment.app.e, android.app.Activity
    public void onResume() {
        super.onResume();
        this.D = true;
        this.E.onResume();
    }

    @Override // s4.o, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.E.onSaveInstanceState(bundle);
    }

    @Override // s4.o, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        this.E.onStart();
        super.onStart();
    }

    @Override // s4.o, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        this.E.onStop();
        super.onStop();
    }

    @Override // s4.o
    public h1 p() {
        return n().q().e();
    }

    @Override // s4.o
    protected Pair p0(b bVar, Bundle bundle, s4.p pVar) {
        return this.E.e(bundle, this.F);
    }

    @Override // e5.g
    public e5.i s() {
        return this.E;
    }

    @Override // s4.o
    protected void v0(s4.p pVar) {
        super.v0(pVar);
        this.E.c(pVar);
    }

    public void y0(CharSequence charSequence, s4.j jVar) {
        if (this.E.i(jVar, charSequence)) {
            return;
        }
        setTitle(charSequence);
        p3.j f10 = ActivityHelper.f(this);
        if (f10 != null) {
            n5.t.x(this, f10);
        }
    }
}
