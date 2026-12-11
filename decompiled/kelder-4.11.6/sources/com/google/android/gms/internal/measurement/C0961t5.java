package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0961t5 implements m3.j {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7570S;

    /* renamed from: T, reason: collision with root package name */
    public final Context f7571T;

    public /* synthetic */ C0961t5(Context context, int i5) {
        this.f7570S = i5;
        this.f7571T = context;
    }

    @Override // m3.j
    public Object get() {
        int i5 = 0;
        Context context = this.f7571T;
        int i6 = 1;
        switch (this.f7570S) {
            case 0:
                Object obj = C0952s5.j;
                u.o0 o0Var = new u.o0();
                o0Var.f12061a = context;
                context.getClass();
                if (((m3.j) o0Var.f12062b) == null) {
                    o0Var.f12062b = C0952s5.f7549m;
                }
                if (((m3.j) o0Var.f12063c) == null) {
                    o0Var.f12063c = X2.G4.a(new C0961t5((Context) o0Var.f12061a, i6));
                }
                if (((C0943r5) o0Var.f12064d) == null) {
                    o0Var.f12064d = new C0943r5(o0Var, i6);
                }
                if (((m3.j) o0Var.f12065e) == null) {
                    Context context2 = (Context) o0Var.f12061a;
                    ArrayList arrayList = new ArrayList();
                    C0780a7 c0780a7 = new C0780a7(new C0961t5(context2));
                    new ConcurrentHashMap();
                    Collections.addAll(arrayList, c0780a7, new C0810d7());
                    o0Var.f12065e = X2.G4.a(new P2(11, arrayList));
                }
                if (((C0943r5) o0Var.f12066f) == null) {
                    o0Var.f12066f = new C0943r5(o0Var, i5);
                }
                return new C0952s5((Context) o0Var.f12061a, (m3.j) o0Var.f12062b, (m3.j) o0Var.f12063c, (C0943r5) o0Var.f12064d, (m3.j) o0Var.f12065e, (C0943r5) o0Var.f12066f);
            case 1:
                Object obj2 = C0952s5.j;
                return new I5(new C0818e5(this.f7571T, null, AbstractC0823f0.f7315S, D2.b.f1195a, D2.f.f1197c));
            default:
                Object obj3 = AbstractC0979v5.f7609a;
                return AbstractC0926p5.d(context);
        }
    }

    public C0961t5(Context context) {
        this.f7570S = 3;
        new ConcurrentHashMap();
        AbstractC0842h.e(context != null, "Context cannot be null", new Object[0]);
        this.f7571T = context.getApplicationContext();
    }
}
