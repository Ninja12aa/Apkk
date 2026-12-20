package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* loaded from: classes.dex */
public class LoadingIndicatorView extends RelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    private static d f6692f = new b();

    /* renamed from: g, reason: collision with root package name */
    private static HashMap f6693g = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private View f6694a;

    /* renamed from: b, reason: collision with root package name */
    private c f6695b;

    /* renamed from: c, reason: collision with root package name */
    private d f6696c;

    /* renamed from: d, reason: collision with root package name */
    private String f6697d;

    /* renamed from: e, reason: collision with root package name */
    private GxTextBlockTextView f6698e;

    private static class b implements d {
        private b() {
        }

        @Override // com.genexus.android.core.controls.LoadingIndicatorView.d
        public View a(Context context, c cVar, RelativeLayout.LayoutParams layoutParams, String str) {
            ProgressBar progressBar = new ProgressBar(context, null, cVar == c.LARGE ? R.attr.progressBarStyleLarge : R.attr.progressBarStyle);
            progressBar.setIndeterminate(true);
            return progressBar;
        }

        @Override // com.genexus.android.core.controls.LoadingIndicatorView.d
        public String getType() {
            return "default";
        }
    }

    public enum c {
        SMALL,
        LARGE
    }

    public interface d {
        View a(Context context, c cVar, RelativeLayout.LayoutParams layoutParams, String str);

        String getType();
    }

    public LoadingIndicatorView(Context context) {
        super(context);
        a();
    }

    private void a() {
        setStyle(c.LARGE);
        GxTextBlockTextView gxTextBlockTextView = new GxTextBlockTextView(getContext(), null, R.style.TextAppearance.Material);
        this.f6698e = gxTextBlockTextView;
        gxTextBlockTextView.setVisibility(8);
        addView(this.f6698e, getCenteredLayoutParams());
    }

    public static void b(d dVar) {
        f6693g.put(dVar.getType(), dVar);
    }

    private RelativeLayout.LayoutParams getCenteredLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        if (!isInEditMode()) {
            int f10 = u3.g0.f34458c.f(10);
            layoutParams.topMargin = f10;
            layoutParams.bottomMargin = f10;
            layoutParams.leftMargin = f10;
            layoutParams.rightMargin = f10;
        }
        return layoutParams;
    }

    public void c() {
        View view = this.f6694a;
        if (view == null || this.f6696c == null) {
            return;
        }
        removeView(view);
        RelativeLayout.LayoutParams centeredLayoutParams = getCenteredLayoutParams();
        View a10 = f6692f.a(getContext(), this.f6695b, centeredLayoutParams, "");
        this.f6694a = a10;
        addView(a10, centeredLayoutParams);
    }

    public void d() {
        View view = this.f6694a;
        if (view == null || this.f6696c == null) {
            return;
        }
        removeView(view);
        RelativeLayout.LayoutParams centeredLayoutParams = getCenteredLayoutParams();
        View a10 = this.f6696c.a(getContext(), this.f6695b, centeredLayoutParams, this.f6697d);
        this.f6694a = a10;
        addView(a10, centeredLayoutParams);
    }

    public void setStyle(c cVar) {
        View view = this.f6694a;
        if (view == null || this.f6695b != cVar) {
            if (view != null) {
                removeView(view);
            }
            RelativeLayout.LayoutParams centeredLayoutParams = getCenteredLayoutParams();
            View a10 = f6692f.a(getContext(), cVar, centeredLayoutParams, "");
            this.f6694a = a10;
            addView(a10, centeredLayoutParams);
            this.f6695b = cVar;
        }
    }

    public void setText(CharSequence charSequence) {
        this.f6694a.setVisibility(8);
        this.f6698e.setVisibility(0);
        this.f6698e.setText(charSequence);
    }

    public void setThemeClass(p3.j jVar) {
        d dVar;
        if (jVar == null || !f6693g.containsKey(jVar.S0()) || (dVar = (d) f6693g.get(jVar.S0())) == null || dVar.equals(this.f6696c)) {
            return;
        }
        RelativeLayout.LayoutParams centeredLayoutParams = getCenteredLayoutParams();
        String name = jVar.getName();
        View a10 = dVar.a(getContext(), this.f6695b, centeredLayoutParams, name);
        if (a10 == null) {
            u3.g0.f34465j.c(String.format("'%s' animation couldn't be loaded", name));
            return;
        }
        View view = this.f6694a;
        if (view != null) {
            removeView(view);
        }
        addView(a10, centeredLayoutParams);
        this.f6696c = dVar;
        this.f6697d = jVar.getName();
        this.f6694a = a10;
    }

    public LoadingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
