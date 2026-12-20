package r5;

import android.content.Context;
import android.view.View;
import com.genexus.android.core.controls.b0;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.h1;
import f3.f;
import java.util.Locale;
import k3.j;
import k3.w;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class c extends b0 implements h1 {

    /* renamed from: n, reason: collision with root package name */
    private final w f33432n;

    /* renamed from: o, reason: collision with root package name */
    private String f33433o;

    /* renamed from: p, reason: collision with root package name */
    private int f33434p;

    /* renamed from: q, reason: collision with root package name */
    private String f33435q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f33436r;

    /* renamed from: s, reason: collision with root package name */
    private final d5.c f33437s;

    /* renamed from: t, reason: collision with root package name */
    private View f33438t;

    /* renamed from: u, reason: collision with root package name */
    private View.OnClickListener f33439u;

    public c(Context context, d5.c cVar, w wVar) {
        super(context, wVar);
        this.f33438t = null;
        this.f33439u = null;
        this.f33432n = wVar;
        this.f33437s = cVar;
        this.f33436r = true;
        this.f33433o = v.i(wVar.W0().k("@SDGeoLocationMapType"));
        this.f33434p = wVar.W0().H0("@SDGeoLocationMapZoom", 15);
    }

    private void N(boolean z10) {
        int i10;
        int i11;
        if (this.f33435q == null || !this.f33436r) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        boolean z11 = getLayoutParams() != null && getLayoutParams().height == -2 && getLayoutParams().width == -2;
        if (width == 0 && height == 0 && !z11) {
            return;
        }
        if (width == 0) {
            width = ((j) this.f33432n.s1()).O1();
        }
        if (height == 0) {
            height = ((j) this.f33432n.s1()).M1();
        }
        if (width > 1980) {
            height = (height * 1980) / width;
            width = 1980;
        }
        if (height > 1024) {
            i10 = (width * 1024) / height;
            i11 = 1024;
        } else {
            i10 = width;
            i11 = height;
        }
        String g10 = x3.c.g(this.f33435q, this.f33432n.b1());
        String f10 = g0.f34463h.e().f();
        if (v.d(f10)) {
            f10 = f10.toLowerCase(Locale.ROOT);
        }
        String h10 = g0.f34466k.h(g10, i10, i11, this.f33433o, this.f33434p, f10);
        if (v.d(h10)) {
            this.f33436r = false;
            super.setGxValue(h10);
        }
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        b bVar = new b(getContext(), this.f33437s, this.f33432n);
        bVar.setShowMap(true);
        return bVar;
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f33435q;
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (g0.f34456a.e()) {
            return;
        }
        N(true);
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f33435q = str;
        this.f33436r = true;
        setImageScaleType(f.FIT);
        N(false);
        View j10 = g0.f34466k.j(x3.c.g(this.f33435q, this.f33432n.b1()), this.f33433o, this.f33434p);
        this.f33438t = j10;
        if (j10 != null) {
            setCustomView(j10);
            this.f33438t.setOnClickListener(this.f33439u);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        View view = this.f33438t;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        this.f33439u = onClickListener;
    }
}
