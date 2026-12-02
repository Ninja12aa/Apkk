package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i extends BaseAdapter {

    /* renamed from: g, reason: collision with root package name */
    private static final int f9474g;

    /* renamed from: b, reason: collision with root package name */
    private final Calendar f9475b;

    /* renamed from: e, reason: collision with root package name */
    private final int f9476e;

    /* renamed from: f, reason: collision with root package name */
    private final int f9477f;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 26) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        f9474g = i6;
    }

    public i() {
        Calendar q6 = q.q();
        this.f9475b = q6;
        this.f9476e = q6.getMaximum(7);
        this.f9477f = q6.getFirstDayOfWeek();
    }

    private int b(int i6) {
        int i7 = i6 + this.f9477f;
        int i8 = this.f9476e;
        if (i7 > i8) {
            return i7 - i8;
        }
        return i7;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i6) {
        if (i6 >= this.f9476e) {
            return null;
        }
        return Integer.valueOf(b(i6));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f9476e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(t2.h.f14826q, viewGroup, false);
        }
        this.f9475b.set(7, b(i6));
        textView.setText(this.f9475b.getDisplayName(7, f9474g, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(t2.i.f14851q), this.f9475b.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public i(int i6) {
        Calendar q6 = q.q();
        this.f9475b = q6;
        this.f9476e = q6.getMaximum(7);
        this.f9477f = i6;
    }
}
