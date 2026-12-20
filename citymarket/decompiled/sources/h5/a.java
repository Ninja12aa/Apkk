package h5;

import android.content.res.Configuration;
import com.genexus.android.core.activities.GenexusActivity;
import e3.h0;
import e5.c;
import e5.i;
import e5.k;
import x3.n;

/* loaded from: classes.dex */
public class a implements k {

    /* renamed from: a, reason: collision with root package name */
    static final c f28681a = new c("Center", "Content", "Detail", "Target[2]", "Split[2]");

    /* renamed from: b, reason: collision with root package name */
    static final c f28682b = new c("Left", "Master", "Target[1]", "Split[1]");

    /* renamed from: h5.a$a, reason: collision with other inner class name */
    public enum EnumC0223a {
        Left,
        Content
    }

    public static e3.a c(h0 h0Var) {
        return h0Var.f("Split.Start");
    }

    private static boolean d(Configuration configuration) {
        return configuration != null && configuration.smallestScreenWidthDp >= 600;
    }

    @Override // e5.k
    public i a(GenexusActivity genexusActivity, h0 h0Var) {
        return new b(genexusActivity, h0Var);
    }

    @Override // e5.k
    public boolean b(GenexusActivity genexusActivity, h0 h0Var) {
        return n.f() == 2 && d(genexusActivity.getResources().getConfiguration());
    }
}
