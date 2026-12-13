package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.linn.datcel.R;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class p extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public static final int f10434d = w.c(null).getMaximum(4);

    /* renamed from: e, reason: collision with root package name */
    public static final int f10435e = (w.c(null).getMaximum(7) + w.c(null).getMaximum(5)) - 1;

    /* renamed from: a, reason: collision with root package name */
    public final o f10436a;

    /* renamed from: b, reason: collision with root package name */
    public c f10437b;

    /* renamed from: c, reason: collision with root package name */
    public final b f10438c;

    public p(o oVar, b bVar) {
        this.f10436a = oVar;
        this.f10438c = bVar;
        throw null;
    }

    public final int a() {
        int i9 = this.f10438c.f10368e;
        o oVar = this.f10436a;
        Calendar calendar = oVar.f10427a;
        int i10 = calendar.get(7);
        if (i9 <= 0) {
            i9 = calendar.getFirstDayOfWeek();
        }
        int i11 = i10 - i9;
        return i11 < 0 ? i11 + oVar.f10430d : i11;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i9) {
        if (i9 < a() || i9 > c()) {
            return null;
        }
        int a2 = (i9 - a()) + 1;
        Calendar a4 = w.a(this.f10436a.f10427a);
        a4.set(5, a2);
        return Long.valueOf(a4.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f10436a.f10431e) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f10435e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9 / this.f10436a.f10430d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f10437b == null) {
            this.f10437b = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int a2 = i9 - a();
        if (a2 >= 0) {
            o oVar = this.f10436a;
            if (a2 < oVar.f10431e) {
                textView.setTag(oVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(a2 + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                if (getItem(i9) == null || textView == null) {
                    return textView;
                }
                textView.getContext();
                w.b().getTimeInMillis();
                throw null;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        if (getItem(i9) == null) {
            textView.getContext();
            w.b().getTimeInMillis();
            throw null;
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
