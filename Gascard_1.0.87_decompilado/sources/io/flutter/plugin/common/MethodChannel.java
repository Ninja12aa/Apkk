package io.flutter.plugin.common;

import F3.f;
import g5.C1025s;
import g5.InterfaceC1012f;
import g5.InterfaceC1019m;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class MethodChannel {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1012f f7812a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7813b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1019m f7814c;

    /* renamed from: d, reason: collision with root package name */
    public final f f7815d;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface Result {
        void a(Object obj);

        void b();

        void c(String str, String str2, Object obj);
    }

    public MethodChannel(InterfaceC1012f interfaceC1012f, String str) {
        this(interfaceC1012f, str, C1025s.f7650a, null);
    }

    public final void a(String str, Object obj, Result result) {
        c cVar;
        ByteBuffer f2 = this.f7814c.f(new MethodCall(str, obj));
        if (result == null) {
            cVar = null;
        } else {
            cVar = new c(this, result);
        }
        this.f7812a.j(this.f7813b, f2, cVar);
    }

    public final void b(d dVar) {
        b bVar = null;
        String str = this.f7813b;
        InterfaceC1012f interfaceC1012f = this.f7812a;
        f fVar = this.f7815d;
        if (fVar != null) {
            if (dVar != null) {
                bVar = new b(this, dVar);
            }
            interfaceC1012f.h(str, bVar, fVar);
        } else {
            if (dVar != null) {
                bVar = new b(this, dVar);
            }
            interfaceC1012f.a(str, bVar);
        }
    }

    public MethodChannel(InterfaceC1012f interfaceC1012f, String str, InterfaceC1019m interfaceC1019m, f fVar) {
        this.f7812a = interfaceC1012f;
        this.f7813b = str;
        this.f7814c = interfaceC1019m;
        this.f7815d = fVar;
    }
}
