package com.genexus.android.location.geolocation.geofence;

import aa.g;
import aa.k;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.h;
import com.genexus.android.core.activities.d0;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import i4.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import u3.p;
import u3.u;

/* loaded from: classes.dex */
public final class GeofenceTransitionsJobIntentService extends h {

    /* renamed from: j, reason: collision with root package name */
    public static final a f7752j = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Context context, Intent intent) {
            k.f(context, "context");
            k.f(intent, "intent");
            h.d(context, GeofenceTransitionsJobIntentService.class, 573, intent);
        }
    }

    private final String j(int i10, List list) {
        String l10 = l(i10);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Geofence geofence = (Geofence) it.next();
            g0.f34465j.b("Geofence Id: " + geofence.getRequestId());
            arrayList.add(geofence.getRequestId());
        }
        return l10 + ": " + TextUtils.join(", ", arrayList);
    }

    private final c0 k(List list) {
        t5.a aVar = new t5.a(g0.f34456a.i());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String requestId = ((Geofence) it.next()).getRequestId();
            k.e(requestId, "geofence.requestId");
            int parseInt = Integer.parseInt(requestId);
            g0.f34465j.b("Geofence Id: " + parseInt);
            c0 d10 = aVar.d(parseInt);
            if (d10 != null) {
                return d10;
            }
        }
        return null;
    }

    private final String l(int i10) {
        return i10 != 1 ? i10 != 2 ? "unknown_geofence_transition" : "geofence_transition_exited" : "geofence_transition_entered";
    }

    private final void m(c0 c0Var) {
        g0.f34465j.b("proximityAlert " + c0Var.i() + " , " + c0Var.e() + " , " + c0Var.d());
        if (!g0.f34473r.i(c0Var.d())) {
            g0.f34469n.f(-1, c0Var.i(), c0Var.e(), d0.b(this, "", "", "", false));
            return;
        }
        u uVar = g0.f34469n;
        Context baseContext = getBaseContext();
        if (baseContext == null) {
            baseContext = getApplicationContext();
        }
        uVar.g(baseContext, c0Var.d(), "", "");
    }

    @Override // androidx.core.app.h
    protected void g(Intent intent) {
        k.f(intent, "intent");
        GeofencingEvent fromIntent = GeofencingEvent.fromIntent(intent);
        if (fromIntent.hasError()) {
            g0.f34465j.i("GeofenceTransitionsJIS", "Geofence ErrorMessages code: " + fromIntent.getErrorCode());
            return;
        }
        int geofenceTransition = fromIntent.getGeofenceTransition();
        if (geofenceTransition != 1 && geofenceTransition != 2) {
            g0.f34465j.i("GeofenceTransitionsJIS", "geofence_transition_invalid_type " + geofenceTransition);
            return;
        }
        List<Geofence> triggeringGeofences = fromIntent.getTriggeringGeofences();
        g0.f34465j.b("geofence onHandleIntent ");
        k.e(triggeringGeofences, "triggeringGeofences");
        String j10 = j(geofenceTransition, triggeringGeofences);
        c0 k10 = k(triggeringGeofences);
        g0.f34465j.b(j10);
        if (k10 == null) {
            g0.f34465j.c("Proximity alert not found");
            return;
        }
        p pVar = g0.f34464i;
        Integer g10 = k10.g();
        k.e(g10, "proximityAlert.id");
        pVar.t(g10.intValue());
        m(k10);
    }
}
