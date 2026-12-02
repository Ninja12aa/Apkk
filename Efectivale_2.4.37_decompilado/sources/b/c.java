package b;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import b.a;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends a {
    @Override // b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String str) {
        h.f(context, "context");
        h.f(str, "input");
        return b.f5358a.a(new String[]{str});
    }

    @Override // b.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a.C0072a b(Context context, String str) {
        h.f(context, "context");
        h.f(str, "input");
        if (ContextCompat.a(context, str) == 0) {
            return new a.C0072a(Boolean.TRUE);
        }
        return null;
    }

    @Override // b.a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean c(int i6, Intent intent) {
        if (intent != null && i6 == -1) {
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            boolean z6 = false;
            if (intArrayExtra != null) {
                int length = intArrayExtra.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    if (intArrayExtra[i7] == 0) {
                        z6 = true;
                        break;
                    }
                    i7++;
                }
            }
            return Boolean.valueOf(z6);
        }
        return Boolean.FALSE;
    }
}
