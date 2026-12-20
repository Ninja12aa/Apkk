package com.genexus.android.controls.grids.magazineviewer;

import android.content.Context;
import android.view.View;
import android.widget.AbsoluteLayout;
import com.genexus.android.core.controls.w;
import java.util.ArrayList;
import k3.d0;

/* loaded from: classes.dex */
public class h extends AbsoluteLayout {

    /* renamed from: a, reason: collision with root package name */
    private g f6442a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f6443b;

    /* renamed from: c, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.c f6444c;

    /* renamed from: d, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.e f6445d;

    /* renamed from: e, reason: collision with root package name */
    private int f6446e;

    /* renamed from: f, reason: collision with root package name */
    View.OnClickListener f6447f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.f6444c.q(((Integer) view.getTag()).intValue(), true);
            h.this.f6444c.p(((Integer) view.getTag()).intValue());
        }
    }

    public h(Context context, int i10, ArrayList arrayList, g gVar, d0 d0Var, com.genexus.android.core.controls.grids.c cVar, int i11, com.genexus.android.core.controls.grids.e eVar) {
        super(context);
        this.f6447f = new a();
        this.f6442a = gVar;
        this.f6443b = arrayList;
        this.f6444c = cVar;
        this.f6445d = eVar;
        int size = arrayList.size();
        int a10 = d0Var.a();
        int c10 = d0Var.c() / size;
        this.f6446e = i10;
        if (i10 > 0) {
            int i12 = i11;
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = 0;
                for (int i16 = 0; i16 < size && i12 < this.f6442a.size(); i16++) {
                    b(i12, c10, a10 / i10, i15, i13);
                    i15 += c10;
                    i12++;
                }
                i13 += a10 / i10;
            }
            return;
        }
        int i17 = i11;
        int i18 = 0;
        for (int i19 = 0; i19 < size; i19++) {
            int intValue = ((Integer) this.f6443b.get(i19)).intValue();
            int i20 = 0;
            for (int i21 = 0; i21 < intValue && i17 < this.f6442a.size(); i21++) {
                int i22 = a10 / intValue;
                b(i17, c10, i22, i18, i20);
                i20 += i22;
                i17++;
            }
            i18 += c10;
        }
    }

    private void b(int i10, int i11, int i12, int i13, int i14) {
        View a10 = this.f6442a.a(i10, i11, i12);
        w wVar = new w();
        wVar.setColor(0);
        a10.setBackgroundDrawable(wVar);
        a10.setTag(Integer.valueOf(i10));
        a10.setOnClickListener(this.f6447f);
        addView(a10, (this.f6445d.t().j2() && this.f6445d.t().w1()) ? new AbsoluteLayout.LayoutParams(i11, -2, i13, i14) : new AbsoluteLayout.LayoutParams(i11, i12, i13, i14));
    }

    public Iterable<View> getPageItems() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            arrayList.add(getChildAt(i10));
        }
        return arrayList;
    }

    public void setRowsPerColumn(int i10) {
        this.f6446e = i10;
    }
}
