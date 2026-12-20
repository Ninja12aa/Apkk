package o8;

import aa.k;
import android.hardware.Camera;
import java.util.Iterator;
import java.util.List;
import m8.b;
import m8.c;
import m8.d;
import m8.f;
import o9.o;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final List f32160a;

    static {
        List j10;
        j10 = o.j("iso", "iso-speed", "nv-picture-iso");
        f32160a = j10;
    }

    private static final void a(int i10, Camera.Parameters parameters) {
        parameters.setExposureCompensation(i10);
    }

    public static final Camera.Parameters b(n8.a aVar, Camera.Parameters parameters) {
        k.g(aVar, "receiver$0");
        k.g(parameters, "parameters");
        l(aVar, parameters);
        return parameters;
    }

    private static final void c(m8.a aVar, Camera.Parameters parameters) {
        parameters.setAntibanding(p8.a.b(aVar));
    }

    private static final void d(b bVar, Camera.Parameters parameters) {
        parameters.setFlashMode(p8.b.a(bVar));
    }

    private static final void e(c cVar, Camera.Parameters parameters) {
        parameters.setFocusMode(p8.c.a(cVar));
    }

    private static final void f(d dVar, Camera.Parameters parameters) {
        parameters.setPreviewFpsRange(dVar.d(), dVar.c());
    }

    private static final void g(int i10, Camera.Parameters parameters) {
        parameters.setJpegQuality(i10);
    }

    private static final void h(f fVar, Camera.Parameters parameters) {
        parameters.setPictureSize(fVar.f31249a, fVar.f31250b);
    }

    private static final void i(f fVar, Camera.Parameters parameters) {
        parameters.setPreviewSize(fVar.f31249a, fVar.f31250b);
    }

    private static final void j(Integer num, Camera.Parameters parameters) {
        if (num != null) {
            int intValue = num.intValue();
            String k10 = k(parameters);
            if (k10 != null) {
                parameters.set(k10, intValue);
            }
        }
    }

    private static final String k(Camera.Parameters parameters) {
        Object obj;
        Iterator it = f32160a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (parameters.get((String) obj) != null) {
                break;
            }
        }
        return (String) obj;
    }

    private static final void l(n8.a aVar, Camera.Parameters parameters) {
        d(aVar.c(), parameters);
        e(aVar.d(), parameters);
        g(aVar.e(), parameters);
        a(aVar.b(), parameters);
        c(aVar.a(), parameters);
        f(aVar.g(), parameters);
        i(aVar.h(), parameters);
        j(aVar.i(), parameters);
        h(aVar.f(), parameters);
    }
}
