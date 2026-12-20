package l5;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.usercontrols.rating.SimpleRatingBar;
import d5.c;
import j5.l;
import j5.m;
import k3.w;
import n5.t;
import p3.j;
import u3.g0;

/* loaded from: classes.dex */
public class b extends LinearLayout implements c1 {

    /* renamed from: a, reason: collision with root package name */
    private c f30550a;

    /* renamed from: b, reason: collision with root package name */
    private float f30551b;

    /* renamed from: c, reason: collision with root package name */
    private SimpleRatingBar f30552c;

    public b(Context context, c cVar, w wVar) {
        super(context);
        this.f30550a = cVar;
        j(context);
        setLayoutDefinition(wVar);
    }

    private int f(String str) {
        if (str.length() <= 0) {
            return 5;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            g0.f34465j.a("value", e10);
            return 5;
        }
    }

    private float h(String str) {
        if (str.length() <= 0) {
            return 1.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            g0.f34465j.a("formatStep", e10);
            return 1.0f;
        }
    }

    private void j(Context context) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(m.f29611c, (ViewGroup) this, true);
        }
        SimpleRatingBar simpleRatingBar = (SimpleRatingBar) findViewById(l.f29600l);
        this.f30552c = simpleRatingBar;
        simpleRatingBar.setOnClickListener(new View.OnClickListener() { // from class: l5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.this.k(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        c cVar = this.f30550a;
        if (cVar != null) {
            cVar.x(this, true);
        }
    }

    private void setLayoutDefinition(w wVar) {
        k3.m W0 = wVar.W0();
        if (W0 == null) {
            return;
        }
        this.f30551b = h(W0.k("@RatingStep"));
        int f10 = (int) (f(W0.k("@RatingMaxValue")) / this.f30551b);
        this.f30552c.setStepSize(1.0f);
        this.f30552c.setNumberOfStars(f10);
        j themeClass = wVar.getThemeClass();
        if (themeClass != null) {
            Integer t10 = t.t(themeClass.k("RatingSelectedColor"));
            if (t10 != null) {
                this.f30552c.setFillColor(t10.intValue());
                this.f30552c.setPressedFillColor(t10.intValue());
            }
            Integer t11 = t.t(themeClass.k("RatingUnselectedColor"));
            if (t11 != null) {
                this.f30552c.setStarBackgroundColor(t11.intValue());
                this.f30552c.setPressedStarBackgroundColor(t11.intValue());
            }
            Integer t12 = t.t(themeClass.Y0());
            if (t12 != null) {
                this.f30552c.setBorderColor(t12.intValue());
                this.f30552c.setPressedBorderColor(t12.intValue());
            } else if (t10 != null) {
                this.f30552c.setBorderColor(t10.intValue());
                this.f30552c.setPressedBorderColor(t10.intValue());
            }
            if (themeClass.a1() == 0) {
                this.f30552c.setDrawBorderEnabled(false);
            } else {
                this.f30552c.setDrawBorderEnabled(true);
                this.f30552c.setStarBorderWidth(themeClass.a1());
            }
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return getTag().toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return Integer.toString(Math.round(this.f30552c.getRating() * this.f30551b));
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        this.f30552c.setIndicator(true);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return !this.f30552c.i();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.f30552c.setIndicator(!z10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (g0.f34473r.i(str)) {
            this.f30552c.setRating(Float.parseFloat(str) / this.f30551b);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
