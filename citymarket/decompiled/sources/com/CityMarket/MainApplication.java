package com.CityMarket;

import a3.n;
import android.content.Context;
import b2.g;
import com.alphasoluciones.appsflyereo.AppsflyerModule;
import com.alphasoluciones.mastercardGatewayAPI.MastercardGatewayAPIModule;
import com.alphasoluciones.medallia.MedalliaModule;
import com.alphasoluciones.openpay.OpenpayAPIModule;
import com.genexus.android.core.externalobjects.v;
import e3.z;
import e6.b;
import f6.m;
import h2.e;
import l0.a;
import q2.l;
import q5.b0;
import t2.f;
import x4.d;

/* loaded from: classes.dex */
public class MainApplication extends n {
    @Override // u3.g
    public d a() {
        return new AppEntityDataProvider();
    }

    @Override // a3.n, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        a.l(this);
    }

    @Override // u3.g
    public Class b() {
        return AppEntityService.class;
    }

    @Override // a3.n, android.app.Application
    public final void onCreate() {
        z zVar = new z();
        zVar.setName("lacomerapp_perfhorario");
        zVar.j0("https://www.lacomer.com.mx/App_LaComer_WLS14_V143/");
        zVar.k0("SDPlantillaHomeCity");
        zVar.u0(15);
        zVar.v0(43);
        zVar.D0(false);
        zVar.q0(false);
        zVar.n0("");
        zVar.r0("");
        zVar.w0("");
        zVar.m0("");
        zVar.h0(true);
        zVar.i0(true);
        zVar.F0(true);
        zVar.I0(false);
        zVar.o0("LaComerApp_PerfHorario");
        zVar.p0("");
        zVar.K0(true);
        zVar.y0("616165459745");
        zVar.x0("NotificationsRegistrationHandlerCity");
        d(zVar);
        c(new y1.a());
        c(new AppsflyerModule());
        c(new MastercardGatewayAPIModule());
        c(new MedalliaModule());
        c(new OpenpayAPIModule());
        c(new j6.a());
        c(new v());
        c(new j5.a());
        c(new com.genexus.android.authentication.n());
        c(new l2.a());
        c(new f());
        c(new b0());
        c(new b());
        c(new m());
        c(new l());
        c(new p2.a());
        c(new com.genexus.android.websockets.d());
        super.onCreate();
        zVar.z0(true);
        zVar.J0(true);
        zVar.C0("25f1cba288a798868e080e2050d1014d");
        h2.b.z(g.class);
        zVar.A0(h2.b.w(e.c()));
    }
}
