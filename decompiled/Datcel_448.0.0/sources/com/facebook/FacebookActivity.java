package com.facebook;

import J2.C0084k;
import J2.E;
import O2.a;
import R2.r;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.linn.datcel.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import l0.C0942a;
import q2.m;
import q2.o;
import q2.s;

/* loaded from: classes.dex */
public class FacebookActivity extends AbstractActivityC0918A {

    /* renamed from: K, reason: collision with root package name */
    public AbstractComponentCallbacksC0965x f9905K;

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        if (a.b(this)) {
            return;
        }
        try {
            k.f(prefix, "prefix");
            k.f(writer, "writer");
            super.dump(prefix, fileDescriptor, writer, strArr);
        } catch (Throwable th) {
            a.a(th, this);
        }
    }

    @Override // f.l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        k.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f9905K;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.onConfigurationChanged(newConfig);
        }
    }

    @Override // l0.AbstractActivityC0918A, f.l, I.AbstractActivityC0059h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        m mVar;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!s.f15577o.get()) {
            Context applicationContext = getApplicationContext();
            k.e(applicationContext, "applicationContext");
            synchronized (s.class) {
                s.i(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (!"PassThrough".equals(intent.getAction())) {
            Intent intent2 = getIntent();
            C0930M supportFragmentManager = p();
            k.e(supportFragmentManager, "supportFragmentManager");
            AbstractComponentCallbacksC0965x C8 = supportFragmentManager.C("SingleFragment");
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = C8;
            if (C8 == null) {
                if ("FacebookDialogFragment".equals(intent2.getAction())) {
                    C0084k c0084k = new C0084k();
                    c0084k.Y();
                    c0084k.c0(supportFragmentManager, "SingleFragment");
                    abstractComponentCallbacksC0965x = c0084k;
                } else {
                    r rVar = new r();
                    rVar.Y();
                    C0942a c0942a = new C0942a(supportFragmentManager);
                    c0942a.f(R.id.com_facebook_fragment_container, rVar, "SingleFragment", 1);
                    c0942a.e(false, true);
                    abstractComponentCallbacksC0965x = rVar;
                }
            }
            this.f9905K = abstractComponentCallbacksC0965x;
            return;
        }
        Intent requestIntent = getIntent();
        k.e(requestIntent, "requestIntent");
        Bundle h9 = E.h(requestIntent);
        if (!a.b(E.class) && h9 != null) {
            try {
                String string = h9.getString("error_type");
                if (string == null) {
                    string = h9.getString("com.facebook.platform.status.ERROR_TYPE");
                }
                String string2 = h9.getString("error_description");
                if (string2 == null) {
                    string2 = h9.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                }
                mVar = (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new m(string2) : new o(string2);
            } catch (Throwable th) {
                a.a(th, E.class);
            }
            Intent intent3 = getIntent();
            k.e(intent3, "intent");
            setResult(0, E.e(intent3, null, mVar));
            finish();
        }
        mVar = null;
        Intent intent32 = getIntent();
        k.e(intent32, "intent");
        setResult(0, E.e(intent32, null, mVar));
        finish();
    }
}
