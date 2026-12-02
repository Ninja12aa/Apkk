package com.facebook;

import G0.c;
import M1.C0132d;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class CustomTabActivity extends Activity {

    /* renamed from: H, reason: collision with root package name */
    public C0132d f6471H;

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i7 == 0) {
            Intent intent2 = new Intent("CustomTabActivity.action_customTabRedirect");
            intent2.putExtra("CustomTabMainActivity.extra_url", getIntent().getDataString());
            c.a(this).c(intent2);
            C0132d c0132d = new C0132d(this, 2);
            c.a(this).b(c0132d, new IntentFilter("CustomTabActivity.action_destroy"));
            this.f6471H = c0132d;
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction("CustomTabActivity.action_customTabRedirect");
        intent.putExtra("CustomTabMainActivity.extra_url", getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0132d c0132d = this.f6471H;
        if (c0132d != null) {
            c.a(this).d(c0132d);
        }
        super.onDestroy();
    }
}
