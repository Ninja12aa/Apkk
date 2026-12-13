package com.google.android.material.datepicker;

import N1.X;
import U.C0299y;
import U.L;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.linn.datcel.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class r extends X {

    /* renamed from: t, reason: collision with root package name */
    public final TextView f10441t;

    /* renamed from: u, reason: collision with root package name */
    public final MaterialCalendarGridView f10442u;

    public r(LinearLayout linearLayout, boolean z8) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f10441t = textView;
        WeakHashMap weakHashMap = L.f6624a;
        new C0299y(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).d(textView, Boolean.TRUE);
        this.f10442u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z8) {
            return;
        }
        textView.setVisibility(8);
    }
}
