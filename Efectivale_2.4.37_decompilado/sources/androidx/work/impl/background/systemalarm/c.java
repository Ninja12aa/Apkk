package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.i;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.model.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: e, reason: collision with root package name */
    private static final String f5038e = i.f("ConstraintsCmdHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5039a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5040b;

    /* renamed from: c, reason: collision with root package name */
    private final SystemAlarmDispatcher f5041c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.constraints.b f5042d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, int i6, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.f5039a = context;
        this.f5040b = i6;
        this.f5041c = systemAlarmDispatcher;
        this.f5042d = new androidx.work.impl.constraints.b(context, systemAlarmDispatcher.f(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        List<k> h6 = this.f5041c.g().q().B().h();
        ConstraintProxy.a(this.f5039a, h6);
        this.f5042d.d(h6);
        ArrayList arrayList = new ArrayList(h6.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (k kVar : h6) {
            String str = kVar.f5170a;
            if (currentTimeMillis >= kVar.a() && (!kVar.b() || this.f5042d.c(str))) {
                arrayList.add(kVar);
            }
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            String str2 = ((k) obj).f5170a;
            Intent b7 = b.b(this.f5039a, str2);
            i.c().a(f5038e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            SystemAlarmDispatcher systemAlarmDispatcher = this.f5041c;
            systemAlarmDispatcher.k(new SystemAlarmDispatcher.b(systemAlarmDispatcher, b7, this.f5040b));
        }
        this.f5042d.e();
    }
}
