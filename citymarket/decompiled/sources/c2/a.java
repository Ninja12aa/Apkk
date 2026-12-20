package c2;

import b2.f;
import com.artech.base.synchronization.bc.SdtGxPendingEvent;
import com.genexus.GxSilentTrnSdt;
import h2.o0;
import java.util.Date;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f5702a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f5703b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f5704c = "";

    /* renamed from: d, reason: collision with root package name */
    private String f5705d = "";

    /* renamed from: e, reason: collision with root package name */
    private m9.c f5706e = new m9.c();

    /* renamed from: f, reason: collision with root package name */
    private TreeMap f5707f = new TreeMap();

    public void a(GxSilentTrnSdt gxSilentTrnSdt, o0 o0Var) {
        if (gxSilentTrnSdt.p()) {
            this.f5704c = gxSilentTrnSdt.toJSonString(false);
            this.f5705d = gxSilentTrnSdt.toJSonString(true);
            if (!this.f5703b.equalsIgnoreCase("dlt")) {
                this.f5704c = b2.a.f5233a.i().l(this.f5702a, this.f5703b, this.f5704c, this.f5705d, this.f5707f, this.f5706e);
            }
            c(this.f5702a, this.f5703b, this.f5704c, this.f5706e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(GxSilentTrnSdt gxSilentTrnSdt, o0 o0Var) {
        this.f5702a = gxSilentTrnSdt instanceof f ? ((f) gxSilentTrnSdt).e() : gxSilentTrnSdt.getClass().getName();
        this.f5703b = o0Var.e();
        this.f5704c = gxSilentTrnSdt.toJSonString(false);
        this.f5705d = gxSilentTrnSdt.toJSonString(true);
        if (this.f5703b.equalsIgnoreCase("dlt")) {
            return;
        }
        b2.a.f5233a.i().j(this.f5702a, this.f5704c, this.f5705d, this.f5707f);
    }

    public void c(String str, String str2, String str3, m9.c cVar) {
        if (b2.a.f5233a.u()) {
            SdtGxPendingEvent sdtGxPendingEvent = new SdtGxPendingEvent(b2.a.f5233a.w());
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventid(UUID.randomUUID());
            Date date = new Date();
            date.setTime(date.getTime() - TimeZone.getDefault().getOffset(date.getTime()));
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventtimestamp(date);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventbc(str);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventaction(str2.equalsIgnoreCase("upd") ? (short) 2 : str2.equalsIgnoreCase("dlt") ? (short) 3 : (short) 1);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventdata(str3);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventstatus((short) 1);
            sdtGxPendingEvent.setgxTv_SdtGxPendingEvent_Pendingeventfiles(cVar.toString());
            if (sdtGxPendingEvent.q() != null) {
                try {
                    sdtGxPendingEvent.q().g();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }
}
