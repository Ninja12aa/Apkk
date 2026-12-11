package X2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import h.C1426e;
import h.C1427f;
import h.C1428g;
import h.InterfaceC1429h;

/* renamed from: X2.p4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0305p4 {
    public static ResolveInfo a(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static String b(InterfaceC1429h input) {
        kotlin.jvm.internal.l.f(input, "input");
        if (input instanceof C1427f) {
            return "image/*";
        }
        if (input instanceof C1428g) {
            return "video/*";
        }
        if (input instanceof C1426e) {
            return null;
        }
        throw new F4.f();
    }
}
