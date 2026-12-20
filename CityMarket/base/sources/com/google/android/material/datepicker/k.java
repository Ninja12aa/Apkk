package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends RecyclerView.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f19931a = C.e(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f19932b = C.e(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f19933c;

    public k(MaterialCalendar materialCalendar) {
        this.f19933c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void c(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        if ((recyclerView.getAdapter() instanceof E) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            E e10 = (E) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.f19933c;
            for (D0.c<Long, Long> cVar : materialCalendar.f19878c.E()) {
                Long l9 = cVar.f1127a;
                if (l9 != null && cVar.f1128b != null) {
                    long jLongValue = l9.longValue();
                    Calendar calendar = this.f19931a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = cVar.f1128b.longValue();
                    Calendar calendar2 = this.f19932b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i10 = calendar.get(1) - e10.f19875d.f19879d.f19895a.f19983c;
                    int i11 = calendar2.get(1) - e10.f19875d.f19879d.f19895a.f19983c;
                    View viewQ = gridLayoutManager.q(i10);
                    View viewQ2 = gridLayoutManager.q(i11);
                    int i12 = gridLayoutManager.f15459F;
                    int i13 = i10 / i12;
                    int i14 = i11 / i12;
                    for (int i15 = i13; i15 <= i14; i15++) {
                        View viewQ3 = gridLayoutManager.q(gridLayoutManager.f15459F * i15);
                        if (viewQ3 != null) {
                            int top = viewQ3.getTop() + materialCalendar.f19883h.f19918d.f19909a.top;
                            int bottom = viewQ3.getBottom() - materialCalendar.f19883h.f19918d.f19909a.bottom;
                            canvas.drawRect((i15 != i13 || viewQ == null) ? 0 : (viewQ.getWidth() / 2) + viewQ.getLeft(), top, (i15 != i14 || viewQ2 == null) ? recyclerView.getWidth() : (viewQ2.getWidth() / 2) + viewQ2.getLeft(), bottom, materialCalendar.f19883h.f19922h);
                        }
                    }
                }
            }
        }
    }
}
