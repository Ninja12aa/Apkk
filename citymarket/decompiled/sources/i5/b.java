package i5;

import com.genexus.android.core.activities.GenexusActivity;
import e3.g;
import e3.h0;
import e5.i;
import e5.k;
import java.util.Arrays;
import java.util.Locale;
import u3.a0;
import u3.g0;
import x3.n;
import x3.v;

/* loaded from: classes.dex */
public class b implements k {

    /* renamed from: a, reason: collision with root package name */
    private static final Integer[] f29281a = {0, 1, -1};

    static int c(String str) {
        a0 a0Var;
        int length;
        int i10;
        if (v.d(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("tab[") && lowerCase.endsWith("]")) {
                a0Var = g0.f34473r;
                length = lowerCase.length() - 1;
                i10 = 4;
            } else if (lowerCase.startsWith("target[") && lowerCase.endsWith("]")) {
                a0Var = g0.f34473r;
                length = lowerCase.length() - 1;
                i10 = 7;
            }
            return a0Var.t(lowerCase.substring(i10, length), -1);
        }
        return -1;
    }

    @Override // e5.k
    public i a(GenexusActivity genexusActivity, h0 h0Var) {
        return new d(genexusActivity, (g) h0Var);
    }

    @Override // e5.k
    public boolean b(GenexusActivity genexusActivity, h0 h0Var) {
        return Arrays.asList(f29281a).contains(Integer.valueOf(n.f())) && (h0Var instanceof g) && ((g) h0Var).k().equalsIgnoreCase("Tabs");
    }
}
