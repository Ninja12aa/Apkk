package N5;

import P5.r;
import android.content.Context;
import io.sentry.Integration;
import io.sentry.flutter.SentryFlutterPlugin;
import java.io.File;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import s0.W;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f2269H;

    public /* synthetic */ h(int i6) {
        this.f2269H = i6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z3;
        String valueOf;
        switch (this.f2269H) {
            case 0:
                G5.i.f("it", obj);
                return Integer.valueOf(J5.e.f1593L.c(2147418112) + 65536);
            case 1:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 2:
                v5.h hVar = (v5.h) obj;
                if (hVar instanceof r) {
                    return (r) hVar;
                }
                return null;
            case 3:
                return V.f.f4553b;
            case 4:
                return Boolean.valueOf(SentryFlutterPlugin.Companion.e((Integration) obj));
            case 5:
                File file = (File) obj;
                G5.i.f("it", file);
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                G5.i.e("getAbsolutePath(...)", absolutePath);
                return new W(absolutePath);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                G5.i.f("it", (Context) obj);
                return p.f13078H;
            default:
                Map.Entry entry = (Map.Entry) obj;
                G5.i.f("entry", entry);
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i6 = 0;
                    for (byte b6 : (byte[]) value) {
                        i6++;
                        if (i6 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b6));
                    }
                    sb.append((CharSequence) "]");
                    valueOf = sb.toString();
                } else {
                    valueOf = String.valueOf(entry.getValue());
                }
                return "  " + ((v0.c) entry.getKey()).f13689a + " = " + valueOf;
        }
    }
}
