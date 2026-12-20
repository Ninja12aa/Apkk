package com.genexus.android.controls.grids.magazineviewer;

import android.content.Context;
import com.genexus.android.controls.grids.magazineviewer.c;
import g3.q;
import java.util.ArrayList;
import k3.m;
import k3.n;
import p3.j;
import u3.g0;

/* loaded from: classes.dex */
public class d extends e {

    /* renamed from: v, reason: collision with root package name */
    private static int f6415v;

    /* renamed from: w, reason: collision with root package name */
    private static int f6416w;

    /* renamed from: x, reason: collision with root package name */
    private static int f6417x;

    /* renamed from: y, reason: collision with root package name */
    private static int f6418y;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6419s;

    /* renamed from: t, reason: collision with root package name */
    private j f6420t;

    /* renamed from: u, reason: collision with root package name */
    private f3.h f6421u;

    public d(Context context, d5.c cVar, n nVar) {
        super(context, cVar, nVar);
    }

    private void c0(boolean z10) {
        int i10;
        int i11;
        this.f6425d = new c();
        f3.h e10 = g0.f34458c.e();
        this.f6421u = e10;
        if (e10 == f3.h.PORTRAIT) {
            i10 = f6417x;
            i11 = f6415v;
        } else {
            i10 = f6418y;
            i11 = f6416w;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(i10));
        }
        this.f6425d.s(i10);
        this.f6425d.q(arrayList);
        this.f6425d.p(i11 * i10);
        this.f6425d.t(this.f6419s);
        this.f6425d.r(c.a.Specific);
        j jVar = this.f6420t;
        if (jVar != null) {
            this.f6425d.m(jVar);
        }
        if (z10) {
            V(false);
        }
    }

    private int getColumnsPerPageLandscape() {
        return f6416w;
    }

    private int getColumnsPerPagePortrait() {
        return f6415v;
    }

    private int getRowsPerPageLandscape() {
        return f6418y;
    }

    private int getRowsPerPagePortrait() {
        return f6417x;
    }

    private void setColumnsPerPageLandscape(int i10) {
        if (i10 <= 0 || i10 == f6416w) {
            return;
        }
        f6416w = i10;
        c0(true);
    }

    private void setColumnsPerPagePortrait(int i10) {
        if (i10 <= 0 || i10 == f6415v) {
            return;
        }
        f6415v = i10;
        c0(true);
    }

    private void setRowsPerPageLandscape(int i10) {
        if (i10 <= 0 || i10 == f6418y) {
            return;
        }
        f6418y = i10;
        c0(true);
    }

    private void setRowsPerPagePortrait(int i10) {
        if (i10 <= 0 || i10 == f6417x) {
            return;
        }
        f6417x = i10;
        c0(true);
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.e, d3.d
    public void B(String str, q.b bVar) {
        str.hashCode();
        switch (str) {
            case "RowsPerPageLandscape":
                setRowsPerPageLandscape(bVar.h());
                break;
            case "RowsPerPagePortrait":
                setRowsPerPagePortrait(bVar.h());
                break;
            case "ColumnsPerPageLandscape":
                setColumnsPerPageLandscape(bVar.h());
                break;
            case "ColumnsPerPagePortrait":
                setColumnsPerPagePortrait(bVar.h());
                break;
            default:
                super.B(str, bVar);
                break;
        }
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.e, d3.d
    public q.b r(String str) {
        int rowsPerPageLandscape;
        str.hashCode();
        switch (str) {
            case "RowsPerPageLandscape":
                rowsPerPageLandscape = getRowsPerPageLandscape();
                break;
            case "RowsPerPagePortrait":
                rowsPerPageLandscape = getRowsPerPagePortrait();
                break;
            case "ColumnsPerPageLandscape":
                rowsPerPageLandscape = getColumnsPerPageLandscape();
                break;
            case "ColumnsPerPagePortrait":
                rowsPerPageLandscape = getColumnsPerPagePortrait();
                break;
            default:
                return super.r(str);
        }
        return q.b.E(rowsPerPageLandscape);
    }

    @Override // com.genexus.android.controls.grids.magazineviewer.e
    protected void setControlInfo(m mVar) {
        f6415v = mVar.y("@SDHorizontalGridColumnsPerPagePortrait");
        f6417x = mVar.y("@SDHorizontalGridRowsPerPagePortrait");
        f6416w = mVar.y("@SDHorizontalGridColumnsPerPageLandscape");
        f6418y = mVar.y("@SDHorizontalGridRowsPerPageLandscape");
        this.f6419s = mVar.R("@SDHorizontalGridShowPageController");
        this.f6420t = g0.f34475t.i(mVar.k("@SDHorizontalGridPageControllerClass"));
        c0(false);
    }
}
