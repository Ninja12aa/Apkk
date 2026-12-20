package androidx.camera.core;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class J implements InterfaceC1414b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1414b0 f13485b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13484a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f13486c = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void a(J j10);
    }

    public J(InterfaceC1414b0 interfaceC1414b0) {
        this.f13485b = interfaceC1414b0;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final Image K0() {
        return this.f13485b.K0();
    }

    public final void a(a aVar) {
        synchronized (this.f13484a) {
            this.f13486c.add(aVar);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.f13485b.close();
        synchronized (this.f13484a) {
            hashSet = new HashSet(this.f13486c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(this);
        }
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getFormat() {
        return this.f13485b.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public int getHeight() {
        return this.f13485b.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public int getWidth() {
        return this.f13485b.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public W p0() {
        return this.f13485b.p0();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public InterfaceC1414b0.a[] t() {
        return this.f13485b.t();
    }
}
