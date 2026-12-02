package u2;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1801K extends B0.C implements InterfaceC1810i {

    /* renamed from: Q0, reason: collision with root package name */
    public static final WeakHashMap f13505Q0 = new WeakHashMap();

    /* renamed from: P0, reason: collision with root package name */
    public final M4.j f13506P0 = new M4.j(5, false);

    @Override // B0.C
    public final void B() {
        this.f390x0 = true;
        M4.j jVar = this.f13506P0;
        jVar.f2151a = 5;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
        }
    }

    @Override // B0.C
    public final void G() {
        this.f390x0 = true;
        M4.j jVar = this.f13506P0;
        jVar.f2151a = 3;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).d();
        }
    }

    @Override // B0.C
    public final void H(Bundle bundle) {
        this.f13506P0.k(bundle);
    }

    @Override // B0.C
    public final void I() {
        this.f390x0 = true;
        M4.j jVar = this.f13506P0;
        jVar.f2151a = 2;
        for (r rVar : ((Map) jVar.f2152b).values()) {
            rVar.f13548L = true;
            rVar.d();
        }
    }

    @Override // B0.C
    public final void J() {
        this.f390x0 = true;
        M4.j jVar = this.f13506P0;
        jVar.f2151a = 4;
        Iterator it = ((Map) jVar.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).c();
        }
    }

    @Override // u2.InterfaceC1810i
    public final void d(r rVar) {
        this.f13506P0.g(rVar);
    }

    @Override // u2.InterfaceC1810i
    public final r e() {
        return (r) r.class.cast(((Map) this.f13506P0.f2152b).get("ConnectionlessLifecycleHelper"));
    }

    @Override // B0.C
    public final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.j(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.f13506P0.f2152b).values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
        }
    }

    @Override // B0.C
    public final void x(int i6, int i7, Intent intent) {
        super.x(i6, i7, intent);
        this.f13506P0.j(i6, i7, intent);
    }

    @Override // B0.C
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.f13506P0.h(bundle);
    }
}
