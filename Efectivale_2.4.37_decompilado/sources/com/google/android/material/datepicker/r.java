package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class r extends RecyclerView.g {

    /* renamed from: a, reason: collision with root package name */
    private final MaterialCalendar f9505a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9506b;

        a(int i6) {
            this.f9506b = i6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.this.f9505a.G(r.this.f9505a.x().h(Month.d(this.f9506b, r.this.f9505a.z().f9421e)));
            r.this.f9505a.H(MaterialCalendar.l.DAY);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends RecyclerView.u {

        /* renamed from: a, reason: collision with root package name */
        final TextView f9508a;

        b(TextView textView) {
            super(textView);
            this.f9508a = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(MaterialCalendar materialCalendar) {
        this.f9505a = materialCalendar;
    }

    private View.OnClickListener b(int i6) {
        return new a(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i6) {
        return i6 - this.f9505a.x().o().f9422f;
    }

    int d(int i6) {
        return this.f9505a.x().o().f9422f + i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i6) {
        com.google.android.material.datepicker.a aVar;
        int d6 = d(i6);
        bVar.f9508a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(d6)));
        TextView textView = bVar.f9508a;
        textView.setContentDescription(h.k(textView.getContext(), d6));
        com.google.android.material.datepicker.b y6 = this.f9505a.y();
        Calendar o6 = q.o();
        if (o6.get(1) == d6) {
            aVar = y6.f9460f;
        } else {
            aVar = y6.f9458d;
        }
        Iterator it = this.f9505a.A().b0().iterator();
        while (it.hasNext()) {
            o6.setTimeInMillis(((Long) it.next()).longValue());
            if (o6.get(1) == d6) {
                aVar = y6.f9459e;
            }
        }
        aVar.d(bVar.f9508a);
        bVar.f9508a.setOnClickListener(b(d6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i6) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(t2.h.f14830u, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f9505a.x().p();
    }
}
