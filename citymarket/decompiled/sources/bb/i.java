package bb;

import com.google.android.gms.common.internal.ImagesContract;
import java.net.Proxy;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import va.b0;
import va.v;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f5293a = new i();

    private i() {
    }

    private final boolean b(b0 b0Var, Proxy.Type type) {
        return !b0Var.g() && type == Proxy.Type.HTTP;
    }

    public final String a(b0 b0Var, Proxy.Type type) {
        aa.k.f(b0Var, "request");
        aa.k.f(type, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b0Var.h());
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        i iVar = f5293a;
        boolean b10 = iVar.b(b0Var, type);
        v j10 = b0Var.j();
        if (b10) {
            sb2.append(j10);
        } else {
            sb2.append(iVar.c(j10));
        }
        sb2.append(" HTTP/1.1");
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public final String c(v vVar) {
        aa.k.f(vVar, ImagesContract.URL);
        String d10 = vVar.d();
        String f10 = vVar.f();
        if (f10 == null) {
            return d10;
        }
        return d10 + '?' + f10;
    }
}
