package z5;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import u3.g0;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f36864a;

    /* renamed from: b, reason: collision with root package name */
    private RelativeLayout f36865b;

    /* renamed from: c, reason: collision with root package name */
    private final int f36866c;

    public r(ViewGroup viewGroup) {
        this.f36864a = viewGroup;
        Context context = viewGroup.getContext();
        Integer valueOf = Integer.valueOf(R.color.background_dark);
        Integer valueOf2 = Integer.valueOf(R.color.background_light);
        this.f36866c = viewGroup.getContext().getResources().getColor(((Integer) y4.b.c(context, valueOf, valueOf2, valueOf2)).intValue());
    }

    private Context b() {
        return this.f36864a.getContext();
    }

    public void a(View view) {
        RelativeLayout relativeLayout = this.f36865b;
        if (relativeLayout == null) {
            RelativeLayout relativeLayout2 = new RelativeLayout(b());
            this.f36865b = relativeLayout2;
            relativeLayout2.setBackgroundColor(0);
            this.f36864a.addView(this.f36865b, new ViewGroup.LayoutParams(-1, -1));
        } else {
            relativeLayout.removeAllViews();
        }
        LinearLayout linearLayout = new LinearLayout(b());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setAlpha(184);
        gradientDrawable.setColor(this.f36866c);
        gradientDrawable.setCornerRadius(8.0f);
        linearLayout.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(5, 5, 5, 5);
        linearLayout.addView(view, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(12, -1);
        layoutParams2.bottomMargin = ((int) (this.f36864a.getHeight() * 0.3999999985098839d)) + g0.f34458c.f(50);
        this.f36865b.addView(linearLayout, layoutParams2);
    }

    public void c() {
        RelativeLayout relativeLayout = this.f36865b;
        if (relativeLayout == null || relativeLayout.getChildCount() == 0) {
            return;
        }
        this.f36865b.removeAllViews();
    }
}
