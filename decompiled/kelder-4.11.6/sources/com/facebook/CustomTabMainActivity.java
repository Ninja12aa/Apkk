package com.facebook;

import N1.C0163d;
import N1.D;
import N1.K;
import R0.b;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f6666U = 0;

    /* renamed from: S, reason: collision with root package name */
    public boolean f6667S = true;

    /* renamed from: T, reason: collision with root package name */
    public C0163d f6668T;

    public final void a(int i5, Intent intent) {
        Bundle bundle;
        C0163d c0163d = this.f6668T;
        if (c0163d != null) {
            b.a(this).d(c0163d);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("CustomTabMainActivity.extra_url");
            if (stringExtra != null) {
                Uri parse = Uri.parse(stringExtra);
                bundle = K.D(parse.getQuery());
                bundle.putAll(K.D(parse.getFragment()));
            } else {
                bundle = new Bundle();
            }
            Intent intent2 = getIntent();
            l.e(intent2, "intent");
            Intent f6 = D.f(intent2, bundle, null);
            if (f6 != null) {
                intent = f6;
            }
            setResult(i5, intent);
        } else {
            Intent intent3 = getIntent();
            l.e(intent3, "intent");
            setResult(i5, D.f(intent3, null, null));
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.CustomTabMainActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        l.f(intent, "intent");
        super.onNewIntent(intent);
        if ("CustomTabMainActivity.action_refresh".equals(intent.getAction())) {
            b.a(this).c(new Intent("CustomTabActivity.action_destroy"));
            a(-1, intent);
        } else if ("CustomTabActivity.action_customTabRedirect".equals(intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f6667S) {
            a(0, null);
        }
        this.f6667S = true;
    }
}
