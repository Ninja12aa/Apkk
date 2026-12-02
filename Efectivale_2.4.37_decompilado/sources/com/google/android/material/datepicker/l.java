package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class l extends RecyclerView.g {

    /* renamed from: a, reason: collision with root package name */
    private final CalendarConstraints f9490a;

    /* renamed from: b, reason: collision with root package name */
    private final DateSelector f9491b;

    /* renamed from: c, reason: collision with root package name */
    private final DayViewDecorator f9492c;

    /* renamed from: d, reason: collision with root package name */
    private final MaterialCalendar.OnDayClickListener f9493d;

    /* renamed from: e, reason: collision with root package name */
    private final int f9494e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f9495b;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f9495b = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
            if (this.f9495b.getAdapter().r(i6)) {
                l.this.f9493d.a(this.f9495b.getAdapter().getItem(i6).longValue());
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends RecyclerView.u {

        /* renamed from: a, reason: collision with root package name */
        final TextView f9497a;

        /* renamed from: b, reason: collision with root package name */
        final MaterialCalendarGridView f9498b;

        b(LinearLayout linearLayout, boolean z6) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(t2.f.f14802v);
            this.f9497a = textView;
            ViewCompat.q0(textView, true);
            this.f9498b = (MaterialCalendarGridView) linearLayout.findViewById(t2.f.f14798r);
            if (!z6) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.OnDayClickListener onDayClickListener) {
        int i6;
        Month o6 = calendarConstraints.o();
        Month j6 = calendarConstraints.j();
        Month n6 = calendarConstraints.n();
        if (o6.compareTo(n6) <= 0) {
            if (n6.compareTo(j6) <= 0) {
                int B = k.f9482j * MaterialCalendar.B(context);
                if (MaterialDatePicker.U(context)) {
                    i6 = MaterialCalendar.B(context);
                } else {
                    i6 = 0;
                }
                this.f9494e = B + i6;
                this.f9490a = calendarConstraints;
                this.f9491b = dateSelector;
                this.f9492c = dayViewDecorator;
                this.f9493d = onDayClickListener;
                setHasStableIds(true);
                return;
            }
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month b(int i6) {
        return this.f9490a.o().l(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence c(int i6) {
        return b(i6).j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d(Month month) {
        return this.f9490a.o().n(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i6) {
        Month l6 = this.f9490a.o().l(i6);
        bVar.f9497a.setText(l6.j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f9498b.findViewById(t2.f.f14798r);
        if (materialCalendarGridView.getAdapter() != null && l6.equals(materialCalendarGridView.getAdapter().f9484b)) {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        } else {
            k kVar = new k(l6, this.f9491b, this.f9490a, this.f9492c);
            materialCalendarGridView.setNumColumns(l6.f9423g);
            materialCalendarGridView.setAdapter((ListAdapter) kVar);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i6) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(t2.h.f14828s, viewGroup, false);
        if (MaterialDatePicker.U(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.l(-1, this.f9494e));
            return new b(linearLayout, true);
        }
        return new b(linearLayout, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f9490a.l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long getItemId(int i6) {
        return this.f9490a.o().l(i6).k();
    }
}
