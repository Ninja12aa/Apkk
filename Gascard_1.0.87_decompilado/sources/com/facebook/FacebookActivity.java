package com.facebook;

import B0.C;
import B0.C0038a;
import B0.H;
import B0.Y;
import G5.i;
import M1.C0140l;
import M1.J;
import R1.a;
import U1.x;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.github.dart_lang.jni.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import t1.n;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FacebookActivity extends H {

    /* renamed from: q0, reason: collision with root package name */
    public C f6475q0;

    @Override // B0.H, android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (a.b(this)) {
            return;
        }
        try {
            i.f("prefix", str);
            i.f("writer", printWriter);
            super.dump(str, fileDescriptor, printWriter, strArr);
        } catch (Throwable th) {
            a.a(th, this);
        }
    }

    @Override // e.l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        i.f("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        C c6 = this.f6475q0;
        if (c6 != null) {
            c6.onConfigurationChanged(configuration);
        }
    }

    @Override // B0.H, e.l, c0.AbstractActivityC0754c, android.app.Activity
    public final void onCreate(Bundle bundle) {
        n nVar;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!s.f13009o.get()) {
            Context applicationContext = getApplicationContext();
            i.e("applicationContext", applicationContext);
            synchronized (s.class) {
                s.j(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if ("PassThrough".equals(intent.getAction())) {
            Intent intent2 = getIntent();
            i.e("requestIntent", intent2);
            Bundle h6 = J.h(intent2);
            if (!a.b(J.class) && h6 != null) {
                try {
                    String string = h6.getString("error_type");
                    if (string == null) {
                        string = h6.getString("com.facebook.platform.status.ERROR_TYPE");
                    }
                    String string2 = h6.getString("error_description");
                    if (string2 == null) {
                        string2 = h6.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                    }
                    if (string != null && string.equalsIgnoreCase("UserCanceled")) {
                        nVar = new n(string2);
                    } else {
                        nVar = new n(string2);
                    }
                } catch (Throwable th) {
                    a.a(th, J.class);
                }
                Intent intent3 = getIntent();
                i.e("intent", intent3);
                setResult(0, J.e(intent3, null, nVar));
                finish();
                return;
            }
            nVar = null;
            Intent intent32 = getIntent();
            i.e("intent", intent32);
            setResult(0, J.e(intent32, null, nVar));
            finish();
            return;
        }
        Intent intent4 = getIntent();
        Y j = j();
        i.e("supportFragmentManager", j);
        C D4 = j.D("SingleFragment");
        C c6 = D4;
        if (D4 == null) {
            if ("FacebookDialogFragment".equals(intent4.getAction())) {
                C0140l c0140l = new C0140l();
                c0140l.Q();
                c0140l.S(j, "SingleFragment");
                c6 = c0140l;
            } else {
                x xVar = new x();
                xVar.Q();
                C0038a c0038a = new C0038a(j);
                c0038a.e(R.id.com_facebook_fragment_container, xVar, "SingleFragment");
                c0038a.d(false);
                c6 = xVar;
            }
        }
        this.f6475q0 = c6;
    }
}
