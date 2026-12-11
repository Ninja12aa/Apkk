package x1;

import X2.AbstractC0328t4;
import android.app.Activity;
import android.util.Log;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class D implements EventChannel.StreamHandler, PluginRegistry.RequestPermissionsResultListener {

    /* renamed from: V, reason: collision with root package name */
    public static final List f12406V = G4.l.f("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");

    /* renamed from: S, reason: collision with root package name */
    public boolean f12407S;

    /* renamed from: T, reason: collision with root package name */
    public EventChannel.EventSink f12408T;

    /* renamed from: U, reason: collision with root package name */
    public ArrayList f12409U;

    public static boolean a(Activity activity, List list) {
        kotlin.jvm.internal.l.f(activity, "activity");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC0328t4.a(activity, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(android.app.Activity r5, java.util.List r6, int r7, R4.l r8, K4.c r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof x1.B
            if (r0 == 0) goto L13
            r0 = r9
            x1.B r0 = (x1.B) r0
            int r1 = r0.f12404V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12404V = r1
            goto L18
        L13:
            x1.B r0 = new x1.B
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f12402T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f12404V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            R4.l r8 = r0.f12401S
            X2.AbstractC0323t.b(r9)
            goto L70
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            X2.AbstractC0323t.b(r9)
            r0.f12401S = r8
            r0.f12404V = r3
            I4.m r9 = new I4.m
            I4.f r0 = X2.B2.b(r0)
            r9.<init>(r0)
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r6.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            X2.AbstractC0328t4.d(r5, r0, r7)
            java.util.ArrayList r5 = r4.f12409U
            x1.S r7 = new x1.S
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.e(r0, r2)
            x1.C r2 = new x1.C
            r2.<init>(r9)
            r7.<init>(r0, r6, r2)
            r5.add(r7)
            java.lang.Object r9 = r9.a()
            if (r9 != r1) goto L70
            return r1
        L70:
            java.util.List r9 = (java.util.List) r9
            r8.invoke(r9)
            F4.p r5 = F4.p.f1660a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.D.b(android.app.Activity, java.util.List, int, R4.l, K4.c):java.lang.Object");
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        EventChannel.EventSink eventSink = this.f12408T;
        if (eventSink != null) {
            kotlin.jvm.internal.l.c(eventSink);
            eventSink.endOfStream();
            this.f12408T = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f12408T = eventSink;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i5, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.l.f(permissions, "permissions");
        kotlin.jvm.internal.l.f(grantResults, "grantResults");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f12407S = true;
        int length = permissions.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (grantResults[i6] == 0) {
                arrayList.add(permissions[i6]);
            } else {
                this.f12407S = false;
                arrayList2.add(permissions[i6]);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.f12409U;
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            S s6 = (S) it.next();
            if (s6.f12472b.containsAll(G4.j.k(permissions)) && G4.j.k(permissions).containsAll(s6.f12472b)) {
                s6.f12473c.invoke(arrayList, arrayList2);
                arrayList3.add(s6);
            }
        }
        arrayList4.removeAll(arrayList3);
        if (this.f12408T != null) {
            StringBuilder sb = new StringBuilder("_onRequestPermissionsResult: granted ");
            CharSequence[] charSequenceArr = (CharSequence[]) Arrays.copyOf(permissions, permissions.length);
            StringBuilder sb2 = new StringBuilder();
            if (charSequenceArr.length > 0) {
                sb2.append(charSequenceArr[0]);
                for (int i7 = 1; i7 < charSequenceArr.length; i7++) {
                    sb2.append((CharSequence) ", ");
                    sb2.append(charSequenceArr[i7]);
                }
            }
            sb.append(sb2.toString());
            Log.d("x1.D", sb.toString());
            EventChannel.EventSink eventSink = this.f12408T;
            kotlin.jvm.internal.l.c(eventSink);
            eventSink.success(Boolean.valueOf(this.f12407S));
        } else {
            Log.d("x1.D", "_onRequestPermissionsResult: received permissions but the EventSink is closed");
        }
        return this.f12407S;
    }
}
