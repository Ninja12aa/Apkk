package com.genexus.android.websockets;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.device.ClientInformation;
import com.medallia.digital.mobilesdk.o2;
import e3.h0;
import e3.z;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import s4.j;
import u3.g0;
import x2.n0;
import x3.v;

/* loaded from: classes.dex */
abstract class c {
    public static void a(String str, String str2, Object... objArr) {
        List asList = Arrays.asList(objArr);
        e(str, str2, asList);
        g(str, str2, asList);
    }

    public static String b(z zVar) {
        String d10 = zVar.d();
        if (!v.d(d10)) {
            throw new IllegalArgumentException("Application base URI cannot be empty for WS client");
        }
        if (!d10.endsWith(o2.f23978c)) {
            d10 = d10 + o2.f23978c;
        }
        return String.format(Locale.US, "%sgxwebsocket?%s", d10, ClientInformation.id());
    }

    public static boolean c(h0 h0Var) {
        return (h0Var == null || (h0Var.f("GeneXus.Client.Socket.Connected") == null && h0Var.f("GeneXus.Client.Socket.ConnectionFailed") == null && h0Var.f("GeneXus.Client.Socket.MessageReceived") == null)) ? false : true;
    }

    public static boolean d(com.genexus.android.core.activities.z zVar) {
        h0 m10 = g0.f34456a.get().m();
        Iterator it = zVar.F().iterator();
        while (it.hasNext()) {
            if (((j) it.next()).getDefinition() == m10) {
                return true;
            }
        }
        return false;
    }

    private static void e(String str, String str2, List list) {
        Intent intent = new Intent("GxEvents");
        intent.putExtra("__GxAction", str + "." + str2);
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            intent.putExtra(String.valueOf(i10), String.valueOf(it.next()));
            i10++;
        }
        g0.f34465j.b("pre sendBroadcast: " + str2 + intent.getExtras().toString());
        if (!str2.equalsIgnoreCase(WebSocketClient.EVENT_MESSAGE_RECEIVED)) {
            g0.f34465j.b("start normal sendBroadcast " + str2);
            k0.a.b(g0.f34456a.i()).d(intent);
            return;
        }
        b d10 = b.d(str + "." + str2);
        g0.f34465j.b("event enqueue " + str2);
        d10.c(intent);
        g0.f34465j.b("start messages TaskRunner.execute");
        d10.g();
    }

    private static void f(String str, String str2, List list) {
        new n0(str, str2).c(list);
    }

    private static void g(String str, String str2, List list) {
        ComponentCallbacks2 j10 = ActivityHelper.j();
        if (!(j10 instanceof com.genexus.android.core.activities.z) || d((com.genexus.android.core.activities.z) j10)) {
            return;
        }
        f(str, str2, list);
    }
}
