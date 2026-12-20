package com.google.android.material.datepicker;

import E0.C0580a;
import E0.L;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f19893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19894b;

    public class a extends C0580a {
        public a(MaterialCalendarGridView materialCalendarGridView) {
        }

        @Override // E0.C0580a
        public final void d(View view, @NonNull F0.h hVar) {
            this.f1524a.onInitializeAccessibilityNodeInfo(view, hVar.f1943a);
            hVar.k(null);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f19893a = C.e(null);
        if (p.j(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.citymarket.nuevaapp.R.id.cancel_button);
            setNextFocusRightId(com.citymarket.nuevaapp.R.id.confirm_button);
        }
        this.f19894b = p.j(getContext(), com.citymarket.nuevaapp.R.attr.nestedScrollable);
        L.n(this, new a(this));
    }

    @NonNull
    public final u a() {
        return (u) super.getAdapter();
    }

    public final View b(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public final Adapter getAdapter() {
        return (u) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public final ListAdapter getAdapter() {
        return (u) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((u) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int iA;
        int width;
        int iA2;
        int width2;
        int i10;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        u uVar = (u) super.getAdapter();
        InterfaceC2362d<?> interfaceC2362d = uVar.f19991b;
        C2361c c2361c = uVar.f19993d;
        int iMax = Math.max(uVar.a(), getFirstVisiblePosition());
        int iMin = Math.min(uVar.d(), getLastVisiblePosition());
        Long item = uVar.getItem(iMax);
        Long item2 = uVar.getItem(iMin);
        Iterator<D0.c<Long, Long>> it = interfaceC2362d.E().iterator();
        while (it.hasNext()) {
            D0.c<Long, Long> next = it.next();
            Long l9 = next.f1127a;
            if (l9 != null) {
                if (next.f1128b != null) {
                    Long l10 = l9;
                    long jLongValue = l10.longValue();
                    Long l11 = next.f1128b;
                    long jLongValue2 = l11.longValue();
                    if (item == null || item2 == null || l10.longValue() > item2.longValue() || l11.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        iMax = iMax;
                        uVar = uVar;
                        it = it;
                    } else {
                        boolean zC = p308t6.v.c(this);
                        long jLongValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.f19893a;
                        t tVar = uVar.f19990a;
                        if (jLongValue < jLongValue3) {
                            if (iMax % tVar.f19984d == 0) {
                                right = 0;
                            } else {
                                right = !zC ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                            }
                            width = right;
                            iA = iMax;
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iA = uVar.a() + (calendar.get(5) - 1);
                            View viewB = materialCalendarGridView.b(iA);
                            width = (viewB.getWidth() / 2) + viewB.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            if ((iMin + 1) % tVar.f19984d == 0) {
                                width2 = getWidth();
                            } else {
                                width2 = !zC ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                            }
                            iA2 = iMin;
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iA2 = uVar.a() + (calendar.get(5) - 1);
                            View viewB2 = materialCalendarGridView.b(iA2);
                            width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                        }
                        int itemId = (int) uVar.getItemId(iA);
                        int itemId2 = (int) uVar.getItemId(iA2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            u uVar2 = uVar;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View viewB3 = materialCalendarGridView.b(numColumns);
                            int top = viewB3.getTop() + c2361c.f19915a.f19909a.top;
                            Iterator<D0.c<Long, Long>> it2 = it;
                            int bottom = viewB3.getBottom() - c2361c.f19915a.f19909a.bottom;
                            if (zC) {
                                int i11 = iA2 > numColumns2 ? 0 : width2;
                                int width4 = numColumns > iA ? getWidth() : width;
                                i10 = i11;
                                width3 = width4;
                            } else {
                                i10 = numColumns > iA ? 0 : width;
                                width3 = iA2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i10, top, width3, bottom, c2361c.f19922h);
                            itemId++;
                            materialCalendarGridView = this;
                            iMax = iMax;
                            uVar = uVar2;
                            it = it2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (!z10) {
            super.onFocusChanged(false, i10, rect);
            return;
        }
        if (i10 == 33) {
            setSelection(((u) super.getAdapter()).d());
        } else if (i10 == 130) {
            setSelection(((u) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((u) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(((u) super.getAdapter()).a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f19894b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof u)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), u.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i10) {
        if (i10 < ((u) super.getAdapter()).a()) {
            super.setSelection(((u) super.getAdapter()).a());
        } else {
            super.setSelection(i10);
        }
    }
}
