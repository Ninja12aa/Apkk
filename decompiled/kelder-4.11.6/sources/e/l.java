package e;

import X2.AbstractC0328t4;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.M;
import g.AbstractC1337h;
import g.C1339j;
import h.AbstractC1423b;
import h.C1422a;

/* loaded from: classes.dex */
public final class l extends AbstractC1337h {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ M f8482h;

    public l(M m6) {
        this.f8482h = m6;
    }

    @Override // g.AbstractC1337h
    public final void b(int i5, AbstractC1423b contract, Object obj) {
        Bundle bundle;
        int i6;
        kotlin.jvm.internal.l.f(contract, "contract");
        M m6 = this.f8482h;
        C1422a b2 = contract.b(m6, obj);
        if (b2 != null) {
            new Handler(Looper.getMainLooper()).post(new Y0.a(this, i5, b2, 1));
            return;
        }
        Intent a3 = contract.a(m6, obj);
        if (a3.getExtras() != null) {
            Bundle extras = a3.getExtras();
            kotlin.jvm.internal.l.c(extras);
            if (extras.getClassLoader() == null) {
                a3.setExtrasClassLoader(m6.getClassLoader());
            }
        }
        if (a3.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = a3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            a3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a3.getAction())) {
            String[] stringArrayExtra = a3.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0328t4.d(m6, stringArrayExtra, i5);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a3.getAction())) {
            m6.startActivityForResult(a3, i5, bundle2);
            return;
        }
        C1339j c1339j = (C1339j) a3.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            kotlin.jvm.internal.l.c(c1339j);
            i6 = i5;
        } catch (IntentSender.SendIntentException e6) {
            e = e6;
            i6 = i5;
        }
        try {
            m6.startIntentSenderForResult(c1339j.f8933S, i6, c1339j.f8934T, c1339j.f8935U, c1339j.f8936V, 0, bundle2);
        } catch (IntentSender.SendIntentException e7) {
            e = e7;
            new Handler(Looper.getMainLooper()).post(new Y0.a(this, i6, e, 2));
        }
    }
}
