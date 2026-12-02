package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: b, reason: collision with root package name */
    private final Calendar f9401b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f9402e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            super.g(view, pVar);
            pVar.d0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(int i6, Rect rect) {
        if (i6 == 33) {
            setSelection(getAdapter().m());
        } else if (i6 == 130) {
            setSelection(getAdapter().b());
        } else {
            super.onFocusChanged(true, i6, rect);
        }
    }

    private View c(int i6) {
        return getChildAt(i6 - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l6, Long l7, Long l8, Long l9) {
        if (l6 == null || l7 == null || l8 == null || l9 == null || l8.longValue() > l7.longValue() || l9.longValue() < l6.longValue()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k getAdapter2() {
        return (k) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int a7;
        int d6;
        int a8;
        int d7;
        int i6;
        int i7;
        int i8;
        int i9;
        int left;
        int left2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        k adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.f9485e;
        b bVar = adapter.f9487g;
        int max = Math.max(adapter.b(), materialCalendarGridView.getFirstVisiblePosition());
        int min = Math.min(adapter.m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        for (androidx.core.util.c cVar : dateSelector.c()) {
            Object obj = cVar.f2892a;
            if (obj != null) {
                if (cVar.f2893b != null) {
                    Long l6 = (Long) obj;
                    long longValue = l6.longValue();
                    Long l7 = (Long) cVar.f2893b;
                    long longValue2 = l7.longValue();
                    if (!e(item, item2, l6, l7)) {
                        boolean h6 = ViewUtils.h(materialCalendarGridView);
                        if (longValue < item.longValue()) {
                            if (adapter.h(max)) {
                                left2 = 0;
                            } else if (!h6) {
                                left2 = materialCalendarGridView.c(max - 1).getRight();
                            } else {
                                left2 = materialCalendarGridView.c(max - 1).getLeft();
                            }
                            d6 = left2;
                            a7 = max;
                        } else {
                            materialCalendarGridView.f9401b.setTimeInMillis(longValue);
                            a7 = adapter.a(materialCalendarGridView.f9401b.get(5));
                            d6 = d(materialCalendarGridView.c(a7));
                        }
                        if (longValue2 > item2.longValue()) {
                            if (adapter.i(min)) {
                                left = materialCalendarGridView.getWidth();
                            } else if (!h6) {
                                left = materialCalendarGridView.c(min).getRight();
                            } else {
                                left = materialCalendarGridView.c(min).getLeft();
                            }
                            d7 = left;
                            a8 = min;
                        } else {
                            materialCalendarGridView.f9401b.setTimeInMillis(longValue2);
                            a8 = adapter.a(materialCalendarGridView.f9401b.get(5));
                            d7 = d(materialCalendarGridView.c(a8));
                        }
                        int itemId = (int) adapter.getItemId(a7);
                        int i10 = max;
                        int i11 = min;
                        int itemId2 = (int) adapter.getItemId(a8);
                        while (itemId <= itemId2) {
                            int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                            int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                            View c7 = materialCalendarGridView.c(numColumns);
                            int top = c7.getTop() + bVar.f9455a.c();
                            k kVar = adapter;
                            int bottom = c7.getBottom() - bVar.f9455a.b();
                            if (!h6) {
                                if (numColumns > a7) {
                                    i9 = 0;
                                } else {
                                    i9 = d6;
                                }
                                if (a8 > numColumns2) {
                                    i8 = getWidth();
                                } else {
                                    i8 = d7;
                                }
                            } else {
                                if (a8 > numColumns2) {
                                    i6 = 0;
                                } else {
                                    i6 = d7;
                                }
                                if (numColumns > a7) {
                                    i7 = getWidth();
                                } else {
                                    i7 = d6;
                                }
                                int i12 = i6;
                                i8 = i7;
                                i9 = i12;
                            }
                            canvas.drawRect(i9, top, i8, bottom, bVar.f9462h);
                            itemId++;
                            materialCalendarGridView = this;
                            adapter = kVar;
                        }
                        materialCalendarGridView = this;
                        max = i10;
                        min = i11;
                    }
                }
            } else {
                materialCalendarGridView = this;
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z6, int i6, Rect rect) {
        if (z6) {
            a(i6, rect);
        } else {
            super.onFocusChanged(false, i6, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!super.onKeyDown(i6, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().b()) {
            return true;
        }
        if (19 != i6) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i6, int i7) {
        if (this.f9402e) {
            super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i6) {
        if (i6 < getAdapter().b()) {
            super.setSelection(getAdapter().b());
        } else {
            super.setSelection(i6);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f9401b = q.q();
        if (MaterialDatePicker.U(getContext())) {
            setNextFocusLeftId(t2.f.f14781a);
            setNextFocusRightId(t2.f.f14784d);
        }
        this.f9402e = MaterialDatePicker.W(getContext());
        ViewCompat.p0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof k) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), k.class.getCanonicalName()));
    }
}
