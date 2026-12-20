package u6;

import h2.w0;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import javax.net.ssl.SSLSocket;
import l6.v;

/* loaded from: classes.dex */
public class k implements l6.j {
    @Override // l6.j
    public s6.j a() {
        s6.d dVar = new s6.d();
        v.f30557e.b(dVar);
        return dVar;
    }

    @Override // l6.j
    public void b(Object obj) {
        s6.a aVar = (s6.a) obj;
        try {
            String str = (String) HTTPClient.r.class.getMethod("E", new Class[0]).invoke(null, new Object[0]);
            if (str != null) {
                aVar.h(str);
            }
            int intValue = ((Number) HTTPClient.r.class.getMethod("F", new Class[0]).invoke(null, new Object[0])).intValue();
            if (intValue != 0) {
                aVar.j(intValue);
            }
        } catch (Throwable unused) {
            aVar.J = true;
            if (s6.a.L) {
                return;
            }
            PrintStream printStream = System.err;
            printStream.println();
            printStream.println("***************************************************************************");
            printStream.println("** Warning: Not using HttpClient library inside GeneXus standard classes **");
            printStream.println("***************************************************************************");
            printStream.println();
            s6.a.L = true;
        }
    }

    @Override // l6.j
    public void c(SSLSocket sSLSocket) {
        String[] supportedProtocols = sSLSocket.getSupportedProtocols();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, supportedProtocols);
        arrayList.remove("SSLv3");
        if (!arrayList.contains("TLSv1.1")) {
            arrayList.add("TLSv1.1");
        }
        if (!arrayList.contains("TLSv1.2")) {
            arrayList.add("TLSv1.2");
        }
        sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // l6.j
    public String d(String str, String str2) {
        return h2.g.y1(str, "UTF-8");
    }

    @Override // l6.j
    public void e(String str, String str2, Hashtable hashtable) {
        w0.u().a("USER_LOG_NAMESPACE", "GeneXusUserLog");
    }
}
