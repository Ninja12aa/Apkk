package e4;

import android.app.Activity;
import android.content.Context;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import java.util.ArrayList;
import java.util.List;
import k3.p;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
abstract class e extends com.genexus.android.core.controls.l {

    /* renamed from: e, reason: collision with root package name */
    private final k3.f f27287e;

    /* renamed from: f, reason: collision with root package name */
    private final ArrayList f27288f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Context f27289g;

    /* renamed from: h, reason: collision with root package name */
    private int f27290h;

    public e(k3.f fVar, Context context) {
        this.f27287e = fVar;
        this.f27289g = context;
        setEnabled(fVar.S0());
        setCaption(fVar.getCaption());
        setVisible(fVar.T0());
        setThemeClass(getThemeClass());
        f(fVar.P0());
    }

    public p a() {
        return (p) n5.d.a(p.class, this.f27287e);
    }

    public int b() {
        return this.f27290h;
    }

    public List c() {
        return this.f27288f;
    }

    public int e() {
        return this.f27287e.R0();
    }

    public void f(int i10) {
        this.f27290h = i10;
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return this.f27287e.N0();
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        p3.j themeClass = this.f27287e.getThemeClass();
        if (themeClass != null) {
            return themeClass;
        }
        Activity j10 = ActivityHelper.j();
        if (j10 == null) {
            Context context = this.f27289g;
            if (context instanceof Activity) {
                j10 = (Activity) context;
            } else if (context instanceof h1) {
                j10 = ((h1) context).e();
            }
        }
        p3.j h10 = g0.f34475t.h((GenexusActivity) j10);
        return h10 != null ? p3.a.c(h10) : themeClass;
    }
}
