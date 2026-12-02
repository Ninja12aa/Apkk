package t3;

import android.content.Context;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.d;
import com.google.firebase.crashlytics.internal.common.o;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    private static final CrashlyticsReportJsonTransform f15068c = new CrashlyticsReportJsonTransform();

    /* renamed from: d, reason: collision with root package name */
    private static final String f15069d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: e, reason: collision with root package name */
    private static final String f15070e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: f, reason: collision with root package name */
    private static final Transformer f15071f = new Transformer() { // from class: t3.a
        @Override // com.google.android.datatransport.Transformer
        public final Object apply(Object obj) {
            byte[] bytes;
            bytes = c.f15068c.E((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
            return bytes;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Transport f15072a;

    /* renamed from: b, reason: collision with root package name */
    private final Transformer f15073b;

    c(Transport transport, Transformer transformer) {
        this.f15072a = transport;
        this.f15073b = transformer;
    }

    public static /* synthetic */ void a(d dVar, o oVar, Exception exc) {
        if (exc != null) {
            dVar.d(exc);
        } else {
            dVar.e(oVar);
        }
    }

    public static c c(Context context) {
        com.google.android.datatransport.runtime.o.f(context);
        TransportFactory g6 = com.google.android.datatransport.runtime.o.c().g(new com.google.android.datatransport.cct.a(f15069d, f15070e));
        c1.b b7 = c1.b.b("json");
        Transformer transformer = f15071f;
        return new c(g6.a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, b7, transformer), transformer);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && length <= 1) {
            StringBuilder sb = new StringBuilder(str.length() + str2.length());
            for (int i6 = 0; i6 < str.length(); i6++) {
                sb.append(str.charAt(i6));
                if (str2.length() > i6) {
                    sb.append(str2.charAt(i6));
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Invalid input received");
    }

    public com.google.android.gms.tasks.c e(final o oVar) {
        CrashlyticsReport b7 = oVar.b();
        final d dVar = new d();
        this.f15072a.b(c1.c.e(b7), new TransportScheduleCallback() { // from class: t3.b
            @Override // com.google.android.datatransport.TransportScheduleCallback
            public final void a(Exception exc) {
                c.a(d.this, oVar, exc);
            }
        });
        return dVar.a();
    }
}
