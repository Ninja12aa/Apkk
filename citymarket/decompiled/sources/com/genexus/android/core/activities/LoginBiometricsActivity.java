package com.genexus.android.core.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import x2.h1;
import y3.x1;

/* loaded from: classes.dex */
public class LoginBiometricsActivity extends androidx.fragment.app.e {

    /* renamed from: o, reason: collision with root package name */
    private u3.f0 f6544o;

    /* renamed from: p, reason: collision with root package name */
    private h1 f6545p;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (r4.e(r3.f6545p, new com.genexus.android.core.activities.h0(), r3.f6544o).f() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void e0(com.genexus.android.core.externalapi.m mVar) {
        if (mVar.e() == x2.i.SUCCESS_CONTINUE && ((Boolean) mVar.h()).booleanValue()) {
            x1 A = u3.g0.f34456a.get().A();
            if (this.f6544o == null) {
                Pair d10 = A.d(this.f6545p, new x1.c() { // from class: com.genexus.android.core.activities.g0
                    @Override // y3.x1.c
                    public final String a(String str) {
                        String f10;
                        f10 = y3.l.f(str);
                        return f10;
                    }
                });
                if (!((Boolean) d10.first).booleanValue()) {
                    if (x3.v.d((CharSequence) d10.second)) {
                        u3.f0 D = A.D((String) d10.second);
                        if (D.b()) {
                            this.f6544o = D;
                            y3.l.b(this.f6545p, 1);
                            return;
                        } else {
                            u3.g0.f34465j.i("LoginBiometrics", A.i(D).e());
                        }
                    }
                }
            }
            setResult(-1);
            finish();
        }
        y3.l.e();
        setResult(-1);
        finish();
    }

    public void f0(final com.genexus.android.core.externalapi.m mVar) {
        n5.p.e(new Runnable() { // from class: com.genexus.android.core.activities.f0
            @Override // java.lang.Runnable
            public final void run() {
                LoginBiometricsActivity.this.e0(mVar);
            }
        });
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        f0(y3.l.c(i10, i11, intent));
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        h1 a10 = h1.a(this, f3.b.b(bundle));
        this.f6545p = a10;
        y3.l.b(a10, 2);
    }
}
