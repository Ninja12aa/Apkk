package com.facebook;

import H1.s;
import H1.w;
import N1.C0168i;
import N1.D;
import S1.a;
import V1.q;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.C0643a;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.fragment.app.j0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.l;
import mx.kelder.R;

/* loaded from: classes.dex */
public class FacebookActivity extends M {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f6669T = 0;

    /* renamed from: S, reason: collision with root package name */
    public H f6670S;

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        if (a.b(this)) {
            return;
        }
        try {
            l.f(prefix, "prefix");
            l.f(writer, "writer");
            super.dump(prefix, fileDescriptor, writer, strArr);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // e.m, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        H h6 = this.f6670S;
        if (h6 != null) {
            h6.onConfigurationChanged(newConfig);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v9, types: [N1.i, androidx.fragment.app.H, androidx.fragment.app.v] */
    @Override // androidx.fragment.app.M, e.m, k0.AbstractActivityC1482c, android.app.Activity
    public final void onCreate(Bundle bundle) {
        q qVar;
        H1.q qVar2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!w.f2000o.get()) {
            Context applicationContext = getApplicationContext();
            l.e(applicationContext, "applicationContext");
            synchronized (w.class) {
                w.i(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (!"PassThrough".equals(intent.getAction())) {
            Intent intent2 = getIntent();
            j0 supportFragmentManager = getSupportFragmentManager();
            l.e(supportFragmentManager, "supportFragmentManager");
            H C4 = supportFragmentManager.C("SingleFragment");
            if (C4 == null) {
                if ("FacebookDialogFragment".equals(intent2.getAction())) {
                    ?? c0168i = new C0168i();
                    c0168i.setRetainInstance(true);
                    c0168i.j(supportFragmentManager, "SingleFragment");
                    qVar = c0168i;
                } else {
                    q qVar3 = new q();
                    qVar3.setRetainInstance(true);
                    C0643a c0643a = new C0643a(supportFragmentManager);
                    c0643a.e(R.id.com_facebook_fragment_container, qVar3, "SingleFragment");
                    c0643a.d(false);
                    qVar = qVar3;
                }
                C4 = qVar;
            }
            this.f6670S = C4;
            return;
        }
        Intent requestIntent = getIntent();
        l.e(requestIntent, "requestIntent");
        Bundle i5 = D.i(requestIntent);
        if (!a.b(D.class) && i5 != null) {
            try {
                String string = i5.getString("error_type");
                if (string == null) {
                    string = i5.getString("com.facebook.platform.status.ERROR_TYPE");
                }
                String string2 = i5.getString("error_description");
                if (string2 == null) {
                    string2 = i5.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                }
                qVar2 = (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new H1.q(string2) : new s(string2);
            } catch (Throwable th) {
                a.a(D.class, th);
            }
            Intent intent3 = getIntent();
            l.e(intent3, "intent");
            setResult(0, D.f(intent3, null, qVar2));
            finish();
        }
        qVar2 = null;
        Intent intent32 = getIntent();
        l.e(intent32, "intent");
        setResult(0, D.f(intent32, null, qVar2));
        finish();
    }
}
