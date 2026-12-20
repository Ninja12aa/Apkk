package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public class GxSectionLink extends GxLinearLayout {

    /* renamed from: b, reason: collision with root package name */
    private k3.l f6681b;

    public GxSectionLink(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void m(s4.n nVar) {
        k3.l lVar = this.f6681b;
        if (lVar == null || !(lVar.M1() instanceof e3.c0)) {
            return;
        }
        com.genexus.android.core.activities.k.i(nVar.p(), (e3.c0) this.f6681b.M1(), nVar.d0(this.f6681b), 20, false);
    }

    public void setDefinition(k3.l lVar) {
        this.f6681b = lVar;
        TextView textView = (TextView) findViewById(i2.t.Q);
        TextView textView2 = (TextView) findViewById(i2.t.O);
        LinearLayout linearLayout = (LinearLayout) findViewById(i2.t.N);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(i2.t.P);
        if (lVar.M1() != null) {
            textView.setText(lVar.M1().getCaption());
            textView.setVisibility(0);
            textView2.setVisibility(0);
            linearLayout.setVisibility(0);
            linearLayout2.setVisibility(0);
            textView2.setText("");
            linearLayout.removeAllViews();
            ImageView imageView = new ImageView(getContext());
            y4.c.d(imageView);
            linearLayout.addView(imageView);
        }
    }
}
