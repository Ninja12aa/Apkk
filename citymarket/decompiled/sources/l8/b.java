package l8;

import aa.k;
import ha.r;
import java.util.List;
import o9.w;

/* loaded from: classes3.dex */
public interface b {

    public static final class a {
        public static void a(b bVar) {
            List p02;
            Object I;
            StackTraceElement stackTraceElement = new Exception().getStackTrace()[2];
            StringBuilder sb2 = new StringBuilder();
            k.b(stackTraceElement, "lastStacktrace");
            String className = stackTraceElement.getClassName();
            k.b(className, "lastStacktrace.className");
            p02 = r.p0(className, new char[]{'.'}, false, 0, 6, null);
            I = w.I(p02);
            sb2.append((String) I);
            sb2.append(": ");
            sb2.append(stackTraceElement.getMethodName());
            bVar.h(sb2.toString());
        }
    }

    void a();

    void h(String str);
}
