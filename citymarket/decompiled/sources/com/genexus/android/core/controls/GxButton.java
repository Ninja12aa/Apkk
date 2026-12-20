package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import y3.t2;

/* loaded from: classes.dex */
public class GxButton extends LinearLayout implements z0, g1, j2.e {

    /* renamed from: a, reason: collision with root package name */
    private d5.c f6669a;

    /* renamed from: b, reason: collision with root package name */
    private k3.t f6670b;

    /* renamed from: c, reason: collision with root package name */
    private r3.b f6671c;

    /* renamed from: d, reason: collision with root package name */
    private View f6672d;

    /* renamed from: e, reason: collision with root package name */
    private Button f6673e;

    /* renamed from: f, reason: collision with root package name */
    private w1 f6674f;

    /* renamed from: g, reason: collision with root package name */
    private w1 f6675g;

    /* renamed from: h, reason: collision with root package name */
    private final View.OnClickListener f6676h;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GxButton.this.f6669a == null || !GxButton.this.f6669a.y(GxButton.this, "Tap")) {
                GxButton.this.callOnClick();
            }
        }
    }

    public GxButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6676h = new a();
        this.f6673e = new androidx.appcompat.widget.g(context);
        this.f6674f = new w1(this, null);
        this.f6675g = new w1(this.f6673e, null);
        this.f6674f.c(true, false, false);
        this.f6675g.c(false, true, true);
    }

    private void b(p3.j jVar) {
        TextView textView = getTextView();
        if (textView != null) {
            n5.t.O(textView, jVar, true);
            if (jVar.l1()) {
                return;
            }
            textView.setAllCaps(false);
        }
    }

    private static View c(Context context, k3.t tVar) {
        Drawable a10;
        String caption = tVar.getCaption();
        if (u3.g0.f34473r.i(tVar.k0()) && !u3.g0.f34473r.i(caption)) {
            Drawable a11 = t2.a(context, tVar);
            if (a11 != null) {
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(a11);
                return imageView;
            }
            caption = tVar.c0();
        }
        if ((tVar.N1() == 48 || tVar.N1() == 80 || tVar.N1() == 8388611 || tVar.N1() == 8388613) && (a10 = t2.a(context, tVar)) != null) {
            return d(context, a10, caption, tVar);
        }
        androidx.appcompat.widget.g gVar = new androidx.appcompat.widget.g(context);
        g4.q.b(gVar, caption, tVar);
        t2.f(context, tVar, tVar.N1(), gVar);
        return gVar;
    }

    private static View d(Context context, Drawable drawable, String str, k3.t tVar) {
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(drawable);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        textView.setLayoutParams(layoutParams2);
        textView.setAllCaps(true);
        textView.setText(str);
        Space space = new Space(context);
        space.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        Space space2 = new Space(context);
        space2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        if (tVar.N1() == 8388611 || tVar.N1() == 8388613) {
            linearLayout.setOrientation(0);
        } else {
            linearLayout.setOrientation(1);
        }
        linearLayout.addView(space);
        if (tVar.N1() == 8388611 || tVar.N1() == 48) {
            linearLayout.addView(imageView);
        }
        linearLayout.addView(textView);
        if (tVar.N1() == 8388613 || tVar.N1() == 80) {
            linearLayout.addView(imageView);
        }
        linearLayout.addView(space2);
        Integer r10 = n5.t.r(context, i2.q.f29047d);
        Integer r11 = n5.t.r(context, i2.q.f29048e);
        if (r10 != null && r11 != null) {
            linearLayout.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{r11.intValue()}), new ColorDrawable(r10.intValue()), new ColorDrawable(-1)));
        }
        Integer r12 = n5.t.r(context, R.attr.textColorPrimary);
        if (r12 != null) {
            textView.setTextColor(r12.intValue());
        }
        return linearLayout;
    }

    private TextView e(ViewGroup viewGroup) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            if (viewGroup.getChildAt(i10) instanceof TextView) {
                return (TextView) viewGroup.getChildAt(i10);
            }
        }
        return null;
    }

    private TextView getTextView() {
        View view = this.f6672d;
        if (view instanceof Button) {
            return (Button) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        for (int i10 = 0; i10 < ((ViewGroup) this.f6672d).getChildCount(); i10++) {
            TextView textView = (TextView) n5.d.a(TextView.class, ((ViewGroup) this.f6672d).getChildAt(i10));
            if (textView != null) {
                return textView;
            }
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        if (this.f6672d != null) {
            this.f6674f.A(jVar);
            this.f6675g.A(jVar);
            b(jVar);
        }
    }

    public void g(int i10, int i11, int i12) {
        this.f6673e.setText(i10);
        this.f6673e.setOnClickListener(this.f6676h);
        this.f6673e.setLayoutParams(new LinearLayout.LayoutParams(i11, i12));
        Button button = this.f6673e;
        this.f6672d = button;
        addView(button);
    }

    @Override // com.genexus.android.core.controls.z0
    public e3.a getAction() {
        return this.f6670b.G();
    }

    public String getCaption() {
        View view = this.f6672d;
        return (view == null || !(view instanceof Button)) ? "" : ((Button) view).getText().toString();
    }

    @Override // com.genexus.android.core.controls.z0
    public r3.b getEntity() {
        return this.f6671c;
    }

    public View getInnerControl() {
        return this.f6672d;
    }

    @Override // j2.e
    public String getLabel() {
        return getCaption();
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6674f.getThemeClass();
    }

    @Override // j2.e
    public long getValue() {
        return 0L;
    }

    public void setCaption(String str) {
        TextView e10;
        View view = this.f6672d;
        if (view != null) {
            if (view instanceof Button) {
                g4.q.b((Button) view, str, this.f6670b);
            }
            View view2 = this.f6672d;
            if (!(view2 instanceof LinearLayout) || (e10 = e((ViewGroup) view2)) == null) {
                return;
            }
            g4.q.b(e10, str, this.f6670b);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        TextView textView = getTextView();
        if (textView != null) {
            textView.setEnabled(z10);
        }
    }

    @Override // com.genexus.android.core.controls.z0
    public void setEntity(r3.b bVar) {
        this.f6671c = bVar;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f6674f.b(layoutParams);
        this.f6675g.b(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6674f.setThemeClass(jVar);
        this.f6675g.setThemeClass(jVar);
        b(jVar);
    }

    public GxButton(Context context, d5.c cVar, k3.t tVar) {
        super(context);
        a aVar = new a();
        this.f6676h = aVar;
        this.f6669a = cVar;
        this.f6670b = tVar;
        View c10 = c(context, tVar);
        this.f6672d = c10;
        c10.setOnClickListener(aVar);
        g4.g.a(this.f6672d, tVar);
        this.f6674f = new w1(this, null);
        this.f6675g = new w1(this.f6672d, tVar);
        this.f6674f.c(true, false, false);
        this.f6675g.c(false, true, true);
        this.f6672d.setLayoutParams(new LinearLayout.LayoutParams(this.f6670b.O1() != 0 ? this.f6670b.O1() : -1, this.f6670b.M1() != 0 ? this.f6670b.M1() : -1));
        setGravity(this.f6670b.Q0());
        addView(this.f6672d);
    }
}
