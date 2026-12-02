package com.facebook;

import A.j;
import G0.c;
import G5.i;
import M1.AbstractC0138j;
import M1.C0132d;
import M1.J;
import M1.T;
import R1.a;
import U1.C0614d;
import U1.I;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import e3.m;
import f5.C0984g;
import io.sentry.util.q;
import java.util.concurrent.locks.ReentrantLock;
import t1.k;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f6472M = 0;

    /* renamed from: H, reason: collision with root package name */
    public boolean f6473H = true;

    /* renamed from: L, reason: collision with root package name */
    public C0132d f6474L;

    public final void a(Intent intent, int i6) {
        Bundle bundle;
        C0132d c0132d = this.f6474L;
        if (c0132d != null) {
            c.a(this).d(c0132d);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("CustomTabMainActivity.extra_url");
            if (stringExtra != null) {
                Uri parse = Uri.parse(stringExtra);
                bundle = T.E(parse.getQuery());
                bundle.putAll(T.E(parse.getFragment()));
            } else {
                bundle = new Bundle();
            }
            Intent intent2 = getIntent();
            i.e("intent", intent2);
            Intent e5 = J.e(intent2, bundle, null);
            if (e5 != null) {
                intent = e5;
            }
            setResult(i6, intent);
        } else {
            Intent intent3 = getIntent();
            i.e("intent", intent3);
            setResult(i6, J.e(intent3, null, null));
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        U1.J j;
        j jVar;
        boolean z3;
        Uri a6;
        super.onCreate(bundle);
        if ("CustomTabActivity.action_customTabRedirect".equals(getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra("CustomTabMainActivity.extra_action")) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra("CustomTabMainActivity.extra_params");
        String stringExtra2 = getIntent().getStringExtra("CustomTabMainActivity.extra_chromePackage");
        I i6 = U1.J.Companion;
        String stringExtra3 = getIntent().getStringExtra("CustomTabMainActivity.extra_targetApp");
        i6.getClass();
        U1.J[] values = U1.J.values();
        int length = values.length;
        int i7 = 0;
        while (true) {
            if (i7 < length) {
                j = values[i7];
                if (i.a(j.toString(), stringExtra3)) {
                    break;
                } else {
                    i7++;
                }
            } else {
                j = U1.J.FACEBOOK;
                break;
            }
        }
        if (k.f12981a[j.ordinal()] == 1) {
            jVar = new j(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (stringExtra.equals("oauth")) {
                a6 = T.a(AbstractC0138j.e(), "oauth/authorize", bundleExtra);
            } else {
                a6 = T.a(AbstractC0138j.e(), s.d() + "/dialog/" + stringExtra, bundleExtra);
            }
            if (!a.b(jVar)) {
                try {
                    jVar.f24L = a6;
                } catch (Throwable th) {
                    a.a(th, jVar);
                }
            }
        } else {
            jVar = new j(stringExtra, bundleExtra);
        }
        if (!a.b(jVar)) {
            try {
                ReentrantLock reentrantLock = C0614d.f4336d;
                reentrantLock.lock();
                m mVar = C0614d.f4335c;
                C0614d.f4335c = null;
                reentrantLock.unlock();
                q a7 = new C0984g(mVar).a();
                ((Intent) a7.f10417L).setPackage(stringExtra2);
                try {
                    Uri uri = (Uri) jVar.f24L;
                    Intent intent = (Intent) a7.f10417L;
                    intent.setData(uri);
                    startActivity(intent, (Bundle) a7.f10418M);
                    z3 = true;
                } catch (ActivityNotFoundException unused) {
                }
            } catch (Throwable th2) {
                a.a(th2, jVar);
            }
            this.f6473H = false;
            if (z3) {
                setResult(0, getIntent().putExtra("CustomTabMainActivity.no_activity_exception", true));
                finish();
                return;
            } else {
                C0132d c0132d = new C0132d(this, 3);
                this.f6474L = c0132d;
                c.a(this).b(c0132d, new IntentFilter("CustomTabActivity.action_customTabRedirect"));
                return;
            }
        }
        z3 = false;
        this.f6473H = false;
        if (z3) {
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        i.f("intent", intent);
        super.onNewIntent(intent);
        if ("CustomTabMainActivity.action_refresh".equals(intent.getAction())) {
            c.a(this).c(new Intent("CustomTabActivity.action_destroy"));
            a(intent, -1);
        } else if ("CustomTabActivity.action_customTabRedirect".equals(intent.getAction())) {
            a(intent, -1);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f6473H) {
            a(null, 0);
        }
        this.f6473H = true;
    }
}
