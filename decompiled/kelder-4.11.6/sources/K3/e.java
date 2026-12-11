package K3;

import C0.C0058o;
import F2.C;
import a1.C0614m;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.view.View;
import c0.C0708A;
import g3.C1390o0;
import g3.C1396q0;
import g3.InterfaceC1418y0;
import g3.X;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class e implements InterfaceC1418y0 {

    /* renamed from: S, reason: collision with root package name */
    public Object f2277S;

    public e(int i5) {
        switch (i5) {
            case 5:
                this.f2277S = new ReentrantReadWriteLock();
                break;
            default:
                this.f2277S = new HashMap();
                break;
        }
    }

    public static e s(a1.t tVar, int i5) {
        if (i5 == 0) {
            return new C0614m(tVar, 0);
        }
        if (i5 == 1) {
            return new C0614m(tVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public void A() {
        ((ReentrantReadWriteLock) this.f2277S).writeLock().lock();
    }

    public void B() {
        ((ReentrantReadWriteLock) this.f2277S).writeLock().unlock();
    }

    public void C() {
        C1390o0 c1390o0 = ((C1396q0) this.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
    }

    @Override // g3.InterfaceC1418y0
    public I3.a b() {
        throw null;
    }

    @Override // g3.InterfaceC1418y0
    public X f() {
        throw null;
    }

    @Override // g3.InterfaceC1418y0
    public C1390o0 k() {
        throw null;
    }

    @Override // g3.InterfaceC1418y0
    public Context n() {
        throw null;
    }

    @Override // g3.InterfaceC1418y0
    public L2.b o() {
        throw null;
    }

    public abstract void q(C0058o c0058o);

    public abstract Object r(Object obj);

    public Object t(Object obj) {
        synchronized (((HashMap) this.f2277S)) {
            try {
                if (((HashMap) this.f2277S).containsKey(obj)) {
                    return ((HashMap) this.f2277S).get(obj);
                }
                Object r6 = r(obj);
                ((HashMap) this.f2277S).put(obj, r6);
                return r6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String u();

    public abstract int v(View view);

    public abstract int w(View view);

    public abstract int x();

    public abstract int y();

    public abstract int z();

    public e(C1396q0 c1396q0) {
        C.h(c1396q0);
        this.f2277S = c1396q0;
    }

    public e(MediaCodecInfo mediaCodecInfo, String str) {
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.f2277S = capabilitiesForType;
        } catch (RuntimeException e6) {
            throw new C0708A(AbstractC1781v.d("Unable to get CodecCapabilities for mime: ", str), e6);
        }
    }
}
