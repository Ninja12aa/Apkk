package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class j extends GxLinearLayout implements c1 {

    /* renamed from: b, reason: collision with root package name */
    private final ViewGroup.LayoutParams f6814b;

    /* renamed from: c, reason: collision with root package name */
    private final GxImageViewStatic f6815c;

    /* renamed from: d, reason: collision with root package name */
    private String f6816d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y3.t1.v(j.this.getContext(), "ViewAudio", j.this.f6816d);
        }
    }

    public j(Context context, k3.w wVar) {
        super(context);
        this.f6816d = "";
        this.f6814b = new LinearLayout.LayoutParams(-1, -1, wVar.Q0());
        this.f6815c = new GxImageViewStatic(getContext(), null, null);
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
        return this.f6816d;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return false;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f6816d = str;
        removeAllViews();
        if (x3.v.d(str)) {
            this.f6815c.setImageDrawable(u3.g0.f34471p.d(getContext(), "ViewAudio"));
            this.f6815c.setOnClickListener(new a());
        } else {
            y4.c.f(this.f6815c, u3.g0.f34471p.d(getContext(), "audioStub"), true);
        }
        addView(this.f6815c, this.f6814b);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
