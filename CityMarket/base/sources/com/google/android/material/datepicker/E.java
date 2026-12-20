package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.citymarket.nuevaapp.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class E extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialCalendar<?> f19875d;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class a extends RecyclerView.A {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f19876u;

        public a(TextView textView) {
            super(textView);
            this.f19876u = textView;
        }
    }

    public E(MaterialCalendar<?> materialCalendar) {
        this.f19875d = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int a() {
        return this.f19875d.f19879d.f19900f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void c(@NonNull RecyclerView.A a10, int i10) {
        MaterialCalendar<?> materialCalendar = this.f19875d;
        int i11 = materialCalendar.f19879d.f19895a.f19983c + i10;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        TextView textView = ((a) a10).f19876u;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(C.d().get(1) == i11 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i11)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i11)));
        C2361c c2361c = materialCalendar.f19883h;
        Calendar calendarD = C.d();
        C2360b c2360b = calendarD.get(1) == i11 ? c2361c.f19920f : c2361c.f19918d;
        Iterator<Long> it = materialCalendar.f19878c.L0().iterator();
        while (it.hasNext()) {
            calendarD.setTimeInMillis(it.next().longValue());
            if (calendarD.get(1) == i11) {
                c2360b = c2361c.f19919e;
            }
        }
        c2360b.b(textView);
        textView.setOnClickListener(new D(this, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.A d(@NonNull ViewGroup viewGroup) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
