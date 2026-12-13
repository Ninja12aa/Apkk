package com.google.android.material.datepicker;

import N1.B;
import N1.X;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.linn.datcel.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class y extends B {

    /* renamed from: c, reason: collision with root package name */
    public final k f10449c;

    public y(k kVar) {
        this.f10449c = kVar;
    }

    @Override // N1.B
    public final int a() {
        return this.f10449c.f10390m0.f10369f;
    }

    @Override // N1.B
    public final void c(X x8, int i9) {
        k kVar = this.f10449c;
        int i10 = kVar.f10390m0.f10364a.f10429c + i9;
        String format = String.format(Locale.getDefault(), "%d", Integer.valueOf(i10));
        TextView textView = ((x) x8).f10448t;
        textView.setText(format);
        Context context = textView.getContext();
        textView.setContentDescription(w.b().get(1) == i10 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10)));
        c cVar = kVar.f10393p0;
        if (w.b().get(1) == i10) {
            Y7.b bVar = cVar.f10372b;
        } else {
            Y7.b bVar2 = cVar.f10371a;
        }
        throw null;
    }

    @Override // N1.B
    public final X d(ViewGroup viewGroup) {
        return new x((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
