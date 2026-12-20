package com.artech.base.synchronization.dbcreate;

import h2.n;
import h2.u0;
import h2.y;
import h2.z;
import java.sql.SQLException;
import m6.d;
import v6.b0;

/* loaded from: classes.dex */
public final class reorg extends y {

    /* renamed from: i, reason: collision with root package name */
    protected short f6289i;

    public reorg(int i10) {
        super(i10, new u0(reorg.class), "");
    }

    private void h() {
    }

    private void j() {
    }

    private void l() {
    }

    private void m() {
        i();
    }

    private void n() {
        if (this.f6289i == 0) {
            s();
            if (z.f()) {
                return;
            }
            j();
            o();
        }
    }

    private void o() {
        try {
            m();
            l();
        } catch (SQLException e10) {
            b0.b();
            e10.printStackTrace();
        }
    }

    private void p() {
        q();
        d();
        d.a();
        h();
        if (r()) {
            n();
        }
    }

    private boolean r() {
        return true;
    }

    private void s() {
    }

    public void i() {
        z.b(this.f28600c.getMessages().c("GXM_filecrea", new Object[]{"GxPendingEvent", ""}));
        z.b(this.f28600c.getMessages().c("GXM_creaindx", new Object[]{"IPENDINGEVENT"}));
        try {
            n.a(this.f28599b, this.f28598a, "DEFAULT", ((((" CREATE TABLE [GxPendingEvent] ([PendingEventId] CHAR(36) NOT NULL , [PendingEventTimestamp]   TEXT NOT NULL , [PendingEventBC] TEXT COLLATE RTRIM NOT NULL , [PendingEventAction] ") + "  INTEGER NOT NULL , [PendingEventData] TEXT COLLATE RTRIM NOT NULL , [PendingEventStatus] ") + "  INTEGER NOT NULL , [PendingEventErrors] TEXT COLLATE RTRIM NOT NULL , [PendingEventExtras] ") + "  TEXT COLLATE RTRIM NOT NULL , [PendingEventFiles] TEXT COLLATE RTRIM NOT NULL , ") + "  PRIMARY KEY([PendingEventId]))  ");
        } catch (SQLException unused) {
            n.a(this.f28599b, this.f28598a, "DEFAULT", " DROP TABLE [GxPendingEvent] ");
            n.a(this.f28599b, this.f28598a, "DEFAULT", ((((" CREATE TABLE [GxPendingEvent] ([PendingEventId] CHAR(36) NOT NULL , [PendingEventTimestamp]   TEXT NOT NULL , [PendingEventBC] TEXT COLLATE RTRIM NOT NULL , [PendingEventAction] ") + "  INTEGER NOT NULL , [PendingEventData] TEXT COLLATE RTRIM NOT NULL , [PendingEventStatus] ") + "  INTEGER NOT NULL , [PendingEventErrors] TEXT COLLATE RTRIM NOT NULL , [PendingEventExtras] ") + "  TEXT COLLATE RTRIM NOT NULL , [PendingEventFiles] TEXT COLLATE RTRIM NOT NULL , ") + "  PRIMARY KEY([PendingEventId]))  ");
        }
    }

    public void k() {
        p();
    }

    public void q() {
    }
}
