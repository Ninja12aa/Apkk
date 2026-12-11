package B;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class I implements InterfaceC0021i0 {

    /* renamed from: T, reason: collision with root package name */
    public final InterfaceC0021i0 f115T;

    /* renamed from: S, reason: collision with root package name */
    public final Object f114S = new Object();

    /* renamed from: U, reason: collision with root package name */
    public final HashSet f116U = new HashSet();

    public I(InterfaceC0021i0 interfaceC0021i0) {
        this.f115T = interfaceC0021i0;
    }

    public final void a(H h6) {
        synchronized (this.f114S) {
            this.f116U.add(h6);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.f115T.close();
        synchronized (this.f114S) {
            hashSet = new HashSet(this.f116U);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((H) it.next()).a(this);
        }
    }

    @Override // B.InterfaceC0021i0
    public final J3.c[] e() {
        return this.f115T.e();
    }

    @Override // B.InterfaceC0021i0
    public InterfaceC0017g0 g() {
        return this.f115T.g();
    }

    @Override // B.InterfaceC0021i0
    public int getHeight() {
        return this.f115T.getHeight();
    }

    @Override // B.InterfaceC0021i0
    public int getWidth() {
        return this.f115T.getWidth();
    }

    @Override // B.InterfaceC0021i0
    public final Image l() {
        return this.f115T.l();
    }

    @Override // B.InterfaceC0021i0
    public final int v() {
        return this.f115T.v();
    }
}
