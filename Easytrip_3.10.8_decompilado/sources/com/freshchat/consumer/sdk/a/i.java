package com.freshchat.consumer.sdk.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.beans.CalendarDay;
import java.util.List;

/* loaded from: classes3.dex */
public class i extends BaseAdapter {
    private final List<CalendarDay.TimeSlot> ow;
    private final a ox;

    /* loaded from: classes3.dex */
    public interface a {
        void a(CalendarDay.TimeSlot timeSlot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class b {
        private final TextView oy;

        private b(View view) {
            this.oy = (TextView) view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.freshchat.consumer.sdk.k.q qVar) {
            this.oy.setText(qVar.im());
            this.oy.setOnClickListener(new k(this, qVar));
        }
    }

    public i(List<CalendarDay.TimeSlot> list, a aVar) {
        this.ow = list;
        this.ox = aVar;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CalendarDay.TimeSlot getItem(int i) {
        if (com.freshchat.consumer.sdk.j.k.isEmpty(this.ow)) {
            return null;
        }
        return this.ow.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.freshchat.consumer.sdk.j.k.b(this.ow);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.freshchat_calendar_timeslot_view, viewGroup, false);
            bVar = new b(view);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        CalendarDay.TimeSlot item = getItem(i);
        if (bVar != null && item != null) {
            com.freshchat.consumer.sdk.k.q qVar = new com.freshchat.consumer.sdk.k.q(viewGroup.getContext());
            qVar.c(item);
            bVar.a(qVar);
        }
        return view;
    }
}
