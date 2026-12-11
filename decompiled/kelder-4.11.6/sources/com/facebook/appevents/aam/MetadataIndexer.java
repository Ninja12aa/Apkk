package com.facebook.appevents.aam;

import H1.RunnableC0146c;
import H1.w;
import N1.AbstractC0166g;
import N1.C0162c;
import N1.C0178t;
import S1.a;
import android.app.Activity;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MetadataIndexer {
    public static final MetadataIndexer INSTANCE = new MetadataIndexer();
    private static final String TAG = MetadataIndexer.class.getCanonicalName();
    private static boolean enabled;

    private MetadataIndexer() {
    }

    public static final void enable() {
        if (a.b(MetadataIndexer.class)) {
            return;
        }
        try {
            try {
                w.c().execute(new RunnableC0146c(1));
            } catch (Exception unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            a.a(MetadataIndexer.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0() {
        if (a.b(MetadataIndexer.class)) {
            return;
        }
        try {
            C0162c b2 = AbstractC0166g.b(w.a());
            if (b2 == null || !b2.f2637e) {
                INSTANCE.updateRules();
                enabled = true;
            }
        } catch (Throwable th) {
            a.a(MetadataIndexer.class, th);
        }
    }

    public static final void onActivityResumed(Activity activity) {
        if (a.b(MetadataIndexer.class)) {
            return;
        }
        try {
            l.f(activity, "activity");
            try {
                if (enabled && !MetadataRule.Companion.getRules().isEmpty()) {
                    MetadataViewObserver.Companion.startTrackingActivity(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(MetadataIndexer.class, th);
        }
    }

    private final void updateRules() {
        String str;
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = N1.w.k(w.b(), false);
            if (k6 == null || (str = k6.j) == null) {
                return;
            }
            MetadataRule.Companion.updateRules(str);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
