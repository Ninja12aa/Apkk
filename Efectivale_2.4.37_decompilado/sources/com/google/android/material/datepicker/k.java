package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k extends BaseAdapter {

    /* renamed from: j, reason: collision with root package name */
    static final int f9482j = q.q().getMaximum(4);

    /* renamed from: k, reason: collision with root package name */
    private static final int f9483k = (q.q().getMaximum(5) + q.q().getMaximum(7)) - 1;

    /* renamed from: b, reason: collision with root package name */
    final Month f9484b;

    /* renamed from: e, reason: collision with root package name */
    final DateSelector f9485e;

    /* renamed from: f, reason: collision with root package name */
    private Collection f9486f;

    /* renamed from: g, reason: collision with root package name */
    b f9487g;

    /* renamed from: h, reason: collision with root package name */
    final CalendarConstraints f9488h;

    /* renamed from: i, reason: collision with root package name */
    final DayViewDecorator f9489i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f9484b = month;
        this.f9485e = dateSelector;
        this.f9488h = calendarConstraints;
        this.f9489i = dayViewDecorator;
        this.f9486f = dateSelector.b0();
    }

    private String c(Context context, long j6) {
        return h.e(context, j6, l(j6), k(j6), g(j6));
    }

    private void f(Context context) {
        if (this.f9487g == null) {
            this.f9487g = new b(context);
        }
    }

    private boolean j(long j6) {
        Iterator it = this.f9485e.b0().iterator();
        while (it.hasNext()) {
            if (q.a(j6) == q.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j6) {
        if (q.o().getTimeInMillis() == j6) {
            return true;
        }
        return false;
    }

    private void o(TextView textView, long j6, int i6) {
        boolean z6;
        a aVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String c7 = c(context, j6);
        textView.setContentDescription(c7);
        boolean T = this.f9488h.i().T(j6);
        if (T) {
            textView.setEnabled(true);
            z6 = j(j6);
            textView.setSelected(z6);
            if (z6) {
                aVar = this.f9487g.f9456b;
            } else if (l(j6)) {
                aVar = this.f9487g.f9457c;
            } else {
                aVar = this.f9487g.f9455a;
            }
        } else {
            z6 = false;
            textView.setEnabled(false);
            aVar = this.f9487g.f9461g;
        }
        boolean z7 = z6;
        DayViewDecorator dayViewDecorator = this.f9489i;
        if (dayViewDecorator != null && i6 != -1) {
            Month month = this.f9484b;
            int i7 = month.f9422f;
            int i8 = month.f9421e;
            aVar.e(textView, dayViewDecorator.a(context, i7, i8, i6, T, z7));
            textView.setCompoundDrawables(this.f9489i.e(context, i7, i8, i6, T, z7), this.f9489i.g(context, i7, i8, i6, T, z7), this.f9489i.f(context, i7, i8, i6, T, z7), this.f9489i.d(context, i7, i8, i6, T, z7));
            textView.setContentDescription(this.f9489i.h(context, i7, i8, i6, T, z7, c7));
            return;
        }
        aVar.d(textView);
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j6) {
        if (Month.e(j6).equals(this.f9484b)) {
            int i6 = this.f9484b.i(j6);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(i6) - materialCalendarGridView.getFirstVisiblePosition()), j6, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i6) {
        return b() + (i6 - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f9484b.g(this.f9488h.k());
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i6) {
        if (i6 >= b() && i6 <= m()) {
            return Long.valueOf(this.f9484b.h(n(i6)));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    @Override // android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i6, View view, ViewGroup viewGroup) {
        int i7;
        Long item;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(t2.h.f14825p, viewGroup, false);
        }
        int b7 = i6 - b();
        if (b7 >= 0) {
            Month month = this.f9484b;
            if (b7 < month.f9424h) {
                i7 = b7 + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i7)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i6);
                if (item != null) {
                    return textView;
                }
                o(textView, item.longValue(), i7);
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        i7 = -1;
        item = getItem(i6);
        if (item != null) {
        }
    }

    boolean g(long j6) {
        Iterator it = this.f9485e.c().iterator();
        while (it.hasNext()) {
            Object obj = ((androidx.core.util.c) it.next()).f2893b;
            if (obj != null && ((Long) obj).longValue() == j6) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f9483k;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6 / this.f9484b.f9423g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(int i6) {
        if (i6 % this.f9484b.f9423g == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(int i6) {
        if ((i6 + 1) % this.f9484b.f9423g == 0) {
            return true;
        }
        return false;
    }

    boolean k(long j6) {
        Iterator it = this.f9485e.c().iterator();
        while (it.hasNext()) {
            Object obj = ((androidx.core.util.c) it.next()).f2892a;
            if (obj != null && ((Long) obj).longValue() == j6) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m() {
        return (b() + this.f9484b.f9424h) - 1;
    }

    int n(int i6) {
        return (i6 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f9486f.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f9485e;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.b0().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f9486f = this.f9485e.b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(int i6) {
        if (i6 >= b() && i6 <= m()) {
            return true;
        }
        return false;
    }
}
