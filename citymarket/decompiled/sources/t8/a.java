package t8;

import aa.k;
import java.io.IOException;
import k8.d;
import m8.f;
import z9.l;

/* loaded from: classes3.dex */
public abstract class a {
    public static final void a(i8.c cVar, d dVar, l lVar) {
        k.g(cVar, "receiver$0");
        k.g(dVar, "orientationSensor");
        k.g(lVar, "mainThreadErrorCallback");
        if (cVar.l()) {
            throw new IllegalStateException("Camera has already started!");
        }
        try {
            b(cVar, dVar);
            u8.a.a(cVar, dVar);
        } catch (h8.a e10) {
            lVar.j(e10);
        }
    }

    public static final void b(i8.c cVar, d dVar) {
        k.g(cVar, "receiver$0");
        k.g(dVar, "orientationSensor");
        cVar.m();
        i8.a k10 = cVar.k();
        k10.g();
        c.a(cVar, k10);
        k10.h(dVar.c());
        f f10 = k10.f();
        x8.a d10 = cVar.d();
        d10.setScaleType(cVar.i());
        d10.setPreviewResolution(f10);
        cVar.f();
        try {
            k10.i(cVar.d().getPreview());
            k10.k();
        } catch (IOException e10) {
            cVar.h().h("Can't start preview because of the exception: " + e10);
        }
    }
}
