package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.l;
import h1.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f5072e = l.f("ConstraintsCmdHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5073a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5074b;

    /* renamed from: c, reason: collision with root package name */
    private final e f5075c;

    /* renamed from: d, reason: collision with root package name */
    private final d1.d f5076d;

    c(Context context, int i10, e eVar) {
        this.f5073a = context;
        this.f5074b = i10;
        this.f5075c = eVar;
        this.f5076d = new d1.d(context, eVar.f(), null);
    }

    void a() {
        List<p> f10 = this.f5075c.g().q().B().f();
        ConstraintProxy.a(this.f5073a, f10);
        this.f5076d.d(f10);
        ArrayList arrayList = new ArrayList(f10.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (p pVar : f10) {
            String str = pVar.f28359a;
            if (currentTimeMillis >= pVar.a() && (!pVar.b() || this.f5076d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).f28359a;
            Intent b10 = b.b(this.f5073a, str2);
            l.c().a(f5072e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f5075c;
            eVar.k(new e.b(eVar, b10, this.f5074b));
        }
        this.f5076d.e();
    }
}
