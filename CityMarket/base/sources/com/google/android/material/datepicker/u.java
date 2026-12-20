package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19988g = C.e(null).getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f19989h = (C.e(null).getMaximum(7) + C.e(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f19990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2362d<?> f19991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection<Long> f19992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2361c f19993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2359a f19994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f19995f;

    public u(t tVar, InterfaceC2362d<?> interfaceC2362d, C2359a c2359a, f fVar) {
        this.f19990a = tVar;
        this.f19991b = interfaceC2362d;
        this.f19994e = c2359a;
        this.f19995f = fVar;
        this.f19992c = interfaceC2362d.L0();
    }

    public final int a() {
        int firstDayOfWeek = this.f19994e.f19899e;
        t tVar = this.f19990a;
        Calendar calendar = tVar.f19981a;
        int i10 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i11 = i10 - firstDayOfWeek;
        return i11 < 0 ? i11 + tVar.f19984d : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        if (i10 < a() || i10 > d()) {
            return null;
        }
        int iA = (i10 - a()) + 1;
        Calendar calendarC = C.c(this.f19990a.f19981a);
        calendarC.set(5, iA);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    public final int d() {
        return (a() + this.f19990a.f19985e) - 1;
    }

    public final void e(TextView textView, long j10, int i10) {
        boolean z10;
        boolean z11;
        C2360b c2360b;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z12 = false;
        boolean z13 = C.d().getTimeInMillis() == j10;
        InterfaceC2362d<?> interfaceC2362d = this.f19991b;
        Iterator<D0.c<Long, Long>> it = interfaceC2362d.E().iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            Long l9 = it.next().f1127a;
            if (l9 != null && l9.longValue() == j10) {
                z10 = true;
                break;
            }
        }
        Iterator<D0.c<Long, Long>> it2 = interfaceC2362d.E().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            Long l10 = it2.next().f1128b;
            if (l10 != null && l10.longValue() == j10) {
                z11 = true;
                break;
            }
        }
        Calendar calendarD = C.d();
        Calendar calendarE = C.e(null);
        calendarE.setTimeInMillis(j10);
        String str = calendarD.get(1) == calendarE.get(1) ? C.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j10)) : C.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j10));
        if (z13) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z10) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z11) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.f19994e.f19897c.s0(j10)) {
            textView.setEnabled(true);
            Iterator<Long> it3 = interfaceC2362d.L0().iterator();
            while (it3.hasNext()) {
                if (C.a(j10) == C.a(it3.next().longValue())) {
                    z12 = true;
                    break;
                }
            }
            textView.setSelected(z12);
            if (z12) {
                c2360b = this.f19993d.f19916b;
            } else {
                c2360b = C.d().getTimeInMillis() == j10 ? this.f19993d.f19917c : this.f19993d.f19915a;
            }
        } else {
            textView.setEnabled(false);
            c2360b = this.f19993d.f19921g;
        }
        if (this.f19995f == null || i10 == -1) {
            c2360b.b(textView);
            return;
        }
        int i11 = this.f19990a.f19983c;
        c2360b.b(textView);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setContentDescription(str);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j10) {
        t tVarD = t.d(j10);
        t tVar = this.f19990a;
        if (tVarD.equals(tVar)) {
            Calendar calendarC = C.c(tVar.f19981a);
            calendarC.setTimeInMillis(j10);
            int i10 = calendarC.get(5);
            e((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a() + (i10 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j10, i10);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f19989h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f19990a.f19984d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    @NonNull
    public final View getView(int i10, View view, @NonNull ViewGroup viewGroup) {
        int i11;
        Context context = viewGroup.getContext();
        if (this.f19993d == null) {
            this.f19993d = new C2361c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i10 - a();
        if (iA >= 0) {
            t tVar = this.f19990a;
            if (iA >= tVar.f19985e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iA + 1;
                textView.setTag(tVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item != null) {
            e(textView, item.longValue(), i11);
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
