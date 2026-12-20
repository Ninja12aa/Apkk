package S5;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1566b;
import com.google.android.gms.internal.measurement.C1944x5;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f6881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E6 f6882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U3 f6883c;

    public G3(U3 u10, C c10, E6 e10) {
        this.f6881a = c10;
        this.f6882b = e10;
        Objects.requireNonNull(u10);
        this.f6883c = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1223z c1223z;
        U3 u10 = this.f6883c;
        u10.getClass();
        C c10 = this.f6881a;
        boolean zEquals = "_cmp".equals(c10.f6771a);
        p6 p6Var = u10.f7108e;
        if (zEquals && (c1223z = c10.f6772b) != null) {
            Bundle bundle = c1223z.f7839a;
            if (bundle.size() != 0) {
                String string = bundle.getString("_cis");
                if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                    p6Var.c().f7001l.b(c10.toString(), "Event has been filtered ");
                    c10 = new C("_cmpx", c1223z, c10.f6773c, c10.f6774d, c10.f6775e);
                }
            }
        }
        String str = c10.f6771a;
        C1151o3 c1151o3 = p6Var.f7505a;
        t6 t6Var = p6Var.f7511g;
        p6.V(c1151o3);
        E6 e10 = this.f6882b;
        String str2 = e10.f6838a;
        com.google.android.gms.internal.measurement.Z4 z10 = TextUtils.isEmpty(str2) ? null : (com.google.android.gms.internal.measurement.Z4) c1151o3.f7472k.b(str2);
        if (z10 == null) {
            p6Var.c().f7003n.b(e10.f6838a, "EES not loaded for");
            p6Var.W();
            p6Var.j(c10, e10);
            return;
        }
        try {
            com.google.android.gms.internal.measurement.B b10 = z10.f17858c;
            p6.V(t6Var);
            HashMap mapM = t6.m(c10.f6772b.y(), true);
            String strB = Z3.b(str, Z3.f7176d, Z3.f7173a);
            if (strB == null) {
                strB = str;
            }
            if (z10.a(new C1566b(strB, c10.f6774d, mapM))) {
                if (b10.f17284b.equals(b10.f17283a)) {
                    p6Var.W();
                    p6Var.j(c10, e10);
                } else {
                    p6Var.c().f7003n.b(str, "EES edited event");
                    p6.V(t6Var);
                    C cN = t6.n(b10.f17284b);
                    p6Var.W();
                    p6Var.j(cN, e10);
                }
                if (b10.f17285c.isEmpty()) {
                    return;
                }
                for (C1566b c1566b : b10.f17285c) {
                    p6Var.c().f7003n.b(c1566b.f17888a, "EES logging created event");
                    p6.V(t6Var);
                    C cN2 = t6.n(c1566b);
                    p6Var.W();
                    p6Var.j(cN2, e10);
                }
                return;
            }
        } catch (C1944x5 unused) {
            p6Var.c().f6995f.c(e10.f6839b, str, "EES error. appId, eventName");
        }
        p6Var.c().f7003n.b(str, "EES was not applied to event");
        p6Var.W();
        p6Var.j(c10, e10);
    }
}
