package com.genexus.android.core.controls;

import android.content.ClipData;
import android.content.ClipDescription;
import android.view.DragEvent;
import android.view.View;
import d5.f;

/* loaded from: classes.dex */
public class p implements View.OnDragListener {

    /* renamed from: a, reason: collision with root package name */
    private d5.c f6913a;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.a f6914a;

        a(f.a aVar) {
            this.f6914a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6914a.f26174a.setVisibility(0);
            p.this.f6913a.y(this.f6914a.f26174a, "DragCanceled");
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.a f6916a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.f6913a.y(b.this.f6916a.f26174a, "DropAccepted");
            }
        }

        b(f.a aVar) {
            this.f6916a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            u3.g0.f34458c.h(new a());
        }
    }

    public p(d5.c cVar) {
        this.f6913a = cVar;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        e3.b bVar;
        boolean z10;
        ClipData.Item itemAt;
        g1 g1Var = (g1) n5.d.a(g1.class, view);
        p3.j themeClass = g1Var != null ? g1Var.getThemeClass() : null;
        f.a aVar = (f.a) dragEvent.getLocalState();
        g1 g1Var2 = (g1) n5.d.a(g1.class, aVar.f26174a);
        e3.a B = this.f6913a.B(view, "Drop");
        ClipDescription clipDescription = dragEvent.getClipDescription();
        if (B == null) {
            bVar = null;
            z10 = false;
        } else if (B.R0().size() <= 0 || clipDescription == null) {
            z10 = clipDescription == null && B.R0().size() == 0;
            bVar = null;
        } else {
            bVar = (e3.b) B.R0().get(0);
            z10 = d5.f.a(B).equalsIgnoreCase(clipDescription.getLabel().toString());
        }
        int action = dragEvent.getAction();
        if (action == 1) {
            if (themeClass != null) {
                r4 = z10 ? themeClass.P0() : themeClass.F1();
            }
            if (!aVar.f26175b) {
                aVar.f26174a.setVisibility(4);
                aVar.f26175b = true;
            }
        } else if (action != 3) {
            if (action == 4) {
                r4 = themeClass != null ? themeClass : null;
                if (!aVar.f26176c) {
                    g1Var2.setThemeClass(g1Var2.getThemeClass());
                    if (!dragEvent.getResult()) {
                        aVar.f26174a.post(new a(aVar));
                        aVar.f26176c = true;
                    }
                }
            } else if (action != 5) {
                if (action == 6 && themeClass != null && z10) {
                    r4 = themeClass.P0();
                }
            } else if (themeClass != null && z10) {
                r4 = themeClass.g1();
            }
        } else if (z10) {
            if (clipDescription != null && bVar != null && (itemAt = dragEvent.getClipData().getItemAt(0)) != null) {
                this.f6913a.z(bVar.c(), itemAt.getText().toString());
            }
            this.f6913a.s(view, "Drop", null, new b(aVar));
            r4 = themeClass;
        }
        if (r4 != null && g1Var != null) {
            g1Var.A(r4);
            m2.b.a(view, r4);
        }
        return true;
    }
}
