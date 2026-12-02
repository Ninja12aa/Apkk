package B;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class I implements InterfaceC0019j0 {

    /* renamed from: L, reason: collision with root package name */
    public final InterfaceC0019j0 f139L;

    /* renamed from: H, reason: collision with root package name */
    public final Object f138H = new Object();

    /* renamed from: M, reason: collision with root package name */
    public final HashSet f140M = new HashSet();

    public I(InterfaceC0019j0 interfaceC0019j0) {
        this.f139L = interfaceC0019j0;
    }

    public final void a(H h6) {
        synchronized (this.f138H) {
            this.f140M.add(h6);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.f139L.close();
        synchronized (this.f138H) {
            hashSet = new HashSet(this.f140M);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((H) it.next()).a(this);
        }
    }

    @Override // B.InterfaceC0019j0
    public InterfaceC0017i0[] g() {
        return this.f139L.g();
    }

    @Override // B.InterfaceC0019j0
    public final int getFormat() {
        return this.f139L.getFormat();
    }

    @Override // B.InterfaceC0019j0
    public int getHeight() {
        return this.f139L.getHeight();
    }

    @Override // B.InterfaceC0019j0
    public int getWidth() {
        return this.f139L.getWidth();
    }

    @Override // B.InterfaceC0019j0
    public InterfaceC0007d0 k() {
        return this.f139L.k();
    }

    @Override // B.InterfaceC0019j0
    public final Image w() {
        return this.f139L.w();
    }
}
