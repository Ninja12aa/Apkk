package com.lacomerapp;

import h2.u0;
import h2.y;
import h2.z;
import java.sql.SQLException;
import v6.b0;

/* loaded from: classes3.dex */
public final class sdplantillahomefreskoofflinedatabase_reorg extends y {

    /* renamed from: i, reason: collision with root package name */
    protected short f21628i;

    /* renamed from: j, reason: collision with root package name */
    protected m6.n f21629j;

    public sdplantillahomefreskoofflinedatabase_reorg(int i10) {
        super(i10, new u0(sdplantillahomefreskoofflinedatabase_reorg.class), "");
    }

    private void i() {
    }

    private void l() {
    }

    private void n() {
    }

    private void o() {
        j();
        h();
        k();
    }

    private void p() {
        if (this.f21628i == 0) {
            u();
            if (z.f()) {
                return;
            }
            l();
            q();
        }
    }

    private void q() {
        try {
            o();
            n();
        } catch (SQLException e10) {
            b0.b();
            e10.printStackTrace();
        }
    }

    private void r() {
        s();
        d();
        m6.d.a();
        i();
        if (t()) {
            p();
        }
    }

    private boolean t() {
        return true;
    }

    private void u() {
    }

    public void h() {
        z.b(this.f28600c.getMessages().c("GXM_filecrea", new Object[]{"BACK_TC_PROPIEDAD", ""}));
        z.b(this.f28600c.getMessages().c("GXM_creaindx", new Object[]{"IBACK_TC_PROPIEDAD"}));
        try {
            try {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [BACK_TC_PROPIEDAD] ([ID_PROPIEDAD] TEXT COLLATE RTRIM NOT NULL , [VALOR] TEXT COLLATE RTRIM NOT NULL , PRIMARY KEY([ID_PROPIEDAD]))  ");
            } catch (SQLException unused) {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " DROP TABLE IF EXISTS [BACK_TC_PROPIEDAD] ");
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [BACK_TC_PROPIEDAD] ([ID_PROPIEDAD] TEXT COLLATE RTRIM NOT NULL , [VALOR] TEXT COLLATE RTRIM NOT NULL , PRIMARY KEY([ID_PROPIEDAD]))  ");
            }
        } catch (SQLException unused2) {
            h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [BACK_TC_PROPIEDAD] ([ID_PROPIEDAD] TEXT COLLATE RTRIM NOT NULL , [VALOR] TEXT COLLATE RTRIM NOT NULL , PRIMARY KEY([ID_PROPIEDAD]))  ");
        }
    }

    public void j() {
        z.b(this.f28600c.getMessages().c("GXM_filecrea", new Object[]{"Servicios", ""}));
        z.b(this.f28600c.getMessages().c("GXM_creaindx", new Object[]{"ISERVICIOS"}));
        try {
            try {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", ((" CREATE TABLE [Servicios] ([ServicioId] TEXT COLLATE RTRIM NOT NULL , [ServicioDescripcion] TEXT COLLATE RTRIM , [ServicioHost] TEXT COLLATE RTRIM , [ServicioBaseURL]   TEXT COLLATE RTRIM , [ServicioPort] INTEGER , [ServicioSecure] INTEGER , [ServicioName] TEXT COLLATE RTRIM , [ServicioTimeOut] INTEGER , [ServicioAuthentication] ") + "  INTEGER , [ServicioAuthenticationMetod] INTEGER , [ServicioAuthenticationUser] TEXT COLLATE RTRIM , [ServicioAuthenticationPassword] TEXT COLLATE RTRIM , PRIMARY ") + "  KEY([ServicioId]))  ");
            } catch (SQLException unused) {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " DROP TABLE IF EXISTS [Servicios] ");
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", ((" CREATE TABLE [Servicios] ([ServicioId] TEXT COLLATE RTRIM NOT NULL , [ServicioDescripcion] TEXT COLLATE RTRIM , [ServicioHost] TEXT COLLATE RTRIM , [ServicioBaseURL]   TEXT COLLATE RTRIM , [ServicioPort] INTEGER , [ServicioSecure] INTEGER , [ServicioName] TEXT COLLATE RTRIM , [ServicioTimeOut] INTEGER , [ServicioAuthentication] ") + "  INTEGER , [ServicioAuthenticationMetod] INTEGER , [ServicioAuthenticationUser] TEXT COLLATE RTRIM , [ServicioAuthenticationPassword] TEXT COLLATE RTRIM , PRIMARY ") + "  KEY([ServicioId]))  ");
            }
        } catch (SQLException unused2) {
            h2.n.a(this.f28599b, this.f28598a, "DEFAULT", ((" CREATE TABLE [Servicios] ([ServicioId] TEXT COLLATE RTRIM NOT NULL , [ServicioDescripcion] TEXT COLLATE RTRIM , [ServicioHost] TEXT COLLATE RTRIM , [ServicioBaseURL]   TEXT COLLATE RTRIM , [ServicioPort] INTEGER , [ServicioSecure] INTEGER , [ServicioName] TEXT COLLATE RTRIM , [ServicioTimeOut] INTEGER , [ServicioAuthentication] ") + "  INTEGER , [ServicioAuthenticationMetod] INTEGER , [ServicioAuthenticationUser] TEXT COLLATE RTRIM , [ServicioAuthenticationPassword] TEXT COLLATE RTRIM , PRIMARY ") + "  KEY([ServicioId]))  ");
        }
    }

    public void k() {
        z.b(this.f28600c.getMessages().c("GXM_filecrea", new Object[]{"Store", ""}));
        z.b(this.f28600c.getMessages().c("GXM_creaindx", new Object[]{"ISTORE"}));
        try {
            try {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [Store] ([StoreId] TEXT COLLATE RTRIM NOT NULL , [StoreSucId] INTEGER NOT NULL , [StoreVal] TEXT COLLATE RTRIM , [StoreNow] TEXT , [StoreVN] TEXT COLLATE   RTRIM , PRIMARY KEY([StoreId], [StoreSucId]))  ");
            } catch (SQLException unused) {
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " DROP TABLE IF EXISTS [Store] ");
                h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [Store] ([StoreId] TEXT COLLATE RTRIM NOT NULL , [StoreSucId] INTEGER NOT NULL , [StoreVal] TEXT COLLATE RTRIM , [StoreNow] TEXT , [StoreVN] TEXT COLLATE   RTRIM , PRIMARY KEY([StoreId], [StoreSucId]))  ");
            }
        } catch (SQLException unused2) {
            h2.n.a(this.f28599b, this.f28598a, "DEFAULT", " CREATE TABLE [Store] ([StoreId] TEXT COLLATE RTRIM NOT NULL , [StoreSucId] INTEGER NOT NULL , [StoreVal] TEXT COLLATE RTRIM , [StoreNow] TEXT , [StoreVN] TEXT COLLATE   RTRIM , PRIMARY KEY([StoreId], [StoreSucId]))  ");
        }
    }

    public void m() {
        r();
    }

    public void s() {
        this.f21629j = new m6.f(this.f28599b, this.f28598a, new o(), new Object[0]);
    }
}
