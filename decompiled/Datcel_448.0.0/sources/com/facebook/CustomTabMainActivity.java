package com.facebook;

import B.j;
import B2.v;
import C0.C0010c;
import E0.x;
import J2.C0077d;
import J2.E;
import J2.N;
import J2.z;
import O2.a;
import R2.C0249c;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import l5.g;
import o4.C1035e;
import q2.s;
import s0.C1227b;

/* loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9902c = 0;

    /* renamed from: a, reason: collision with root package name */
    public boolean f9903a = true;

    /* renamed from: b, reason: collision with root package name */
    public C0077d f9904b;

    public final void a(Intent intent, int i9) {
        Bundle bundle;
        C0077d c0077d = this.f9904b;
        if (c0077d != null) {
            C1227b.a(this).d(c0077d);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra("CustomTabMainActivity.extra_url");
            if (stringExtra != null) {
                Uri parse = Uri.parse(stringExtra);
                bundle = N.H(parse.getQuery());
                bundle.putAll(N.H(parse.getFragment()));
            } else {
                bundle = new Bundle();
            }
            Intent intent2 = getIntent();
            k.e(intent2, "intent");
            Intent e9 = E.e(intent2, bundle, null);
            if (e9 != null) {
                intent = e9;
            }
            setResult(i9, intent);
        } else {
            Intent intent3 = getIntent();
            k.e(intent3, "intent");
            setResult(i9, E.e(intent3, null, null));
        }
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0110  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        int i9;
        x xVar;
        boolean z8;
        Uri a2;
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
        String stringExtra3 = getIntent().getStringExtra("CustomTabMainActivity.extra_targetApp");
        int[] e9 = j.e(2);
        int length = e9.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i9 = 1;
                break;
            }
            i9 = e9[i10];
            if (v.i(i9).equals(stringExtra3)) {
                break;
            } else {
                i10++;
            }
        }
        if (q2.j.f15549a[j.d(i9)] == 1) {
            xVar = new z(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (stringExtra.equals("oauth")) {
                a2 = N.a(N.r(), "oauth/authorize", bundleExtra);
            } else {
                a2 = N.a(N.r(), s.d() + "/dialog/" + stringExtra, bundleExtra);
            }
            if (!a.b(xVar)) {
                try {
                    xVar.f2012b = a2;
                } catch (Throwable th) {
                    a.a(th, xVar);
                }
            }
        } else {
            xVar = new x(stringExtra, bundleExtra);
        }
        if (!a.b(xVar)) {
            try {
                ReentrantLock reentrantLock = C0249c.f5732d;
                reentrantLock.lock();
                C1035e c1035e = C0249c.f5731c;
                C0249c.f5731c = null;
                reentrantLock.unlock();
                g b9 = new C0010c(c1035e).b();
                Intent intent = (Intent) b9.f14178b;
                intent.setPackage(stringExtra2);
                try {
                    intent.setData((Uri) xVar.f2012b);
                    startActivity(intent, (Bundle) b9.f14179c);
                    z8 = true;
                } catch (ActivityNotFoundException unused) {
                }
            } catch (Throwable th2) {
                a.a(th2, xVar);
            }
            this.f9903a = false;
            if (z8) {
                setResult(0, getIntent().putExtra("CustomTabMainActivity.no_activity_exception", true));
                finish();
                return;
            } else {
                C0077d c0077d = new C0077d(this, 5);
                this.f9904b = c0077d;
                C1227b.a(this).b(c0077d, new IntentFilter("CustomTabActivity.action_customTabRedirect"));
                return;
            }
        }
        z8 = false;
        this.f9903a = false;
        if (z8) {
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        k.f(intent, "intent");
        super.onNewIntent(intent);
        if ("CustomTabMainActivity.action_refresh".equals(intent.getAction())) {
            C1227b.a(this).c(new Intent("CustomTabActivity.action_destroy"));
            a(intent, -1);
        } else if ("CustomTabActivity.action_customTabRedirect".equals(intent.getAction())) {
            a(intent, -1);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f9903a) {
            a(null, 0);
        }
        this.f9903a = true;
    }
}
