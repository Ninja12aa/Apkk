package Z6;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f8205a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s3.k f8206b;

    public h(s3.k kVar) {
        this.f8206b = kVar;
    }

    public final void a(String str, String str2, Map map) {
        if (this.f8205a.get()) {
            return;
        }
        s3.k kVar = this.f8206b;
        if (((AtomicReference) kVar.f16022c).get() != this) {
            return;
        }
        j jVar = (j) kVar.f16023d;
        jVar.f8207a.l(jVar.f8208b, jVar.f8209c.c(map, str, str2));
    }

    public final void b(Object obj) {
        if (this.f8205a.get()) {
            return;
        }
        s3.k kVar = this.f8206b;
        if (((AtomicReference) kVar.f16022c).get() != this) {
            return;
        }
        j jVar = (j) kVar.f16023d;
        jVar.f8207a.l(jVar.f8208b, jVar.f8209c.a(obj));
    }
}
