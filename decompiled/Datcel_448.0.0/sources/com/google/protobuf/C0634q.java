package com.google.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* renamed from: com.google.protobuf.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634q {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f11386c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final g0 f11387a = new g0(16);

    /* renamed from: b, reason: collision with root package name */
    public boolean f11388b;

    static {
        new C0634q(0);
    }

    public C0634q() {
    }

    public static void b(C0627j c0627j, z0 z0Var, int i9, Object obj) {
        if (z0Var == D0.f11277d) {
            c0627j.L(i9, 3);
            ((AbstractC0613a) obj).c(c0627j);
            c0627j.L(i9, 4);
        }
        c0627j.L(i9, z0Var.f11280b);
        switch (z0Var.ordinal()) {
            case 0:
                c0627j.I(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0627j.G(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0627j.O(((Long) obj).longValue());
                break;
            case 3:
                c0627j.O(((Long) obj).longValue());
                break;
            case 4:
                c0627j.J(((Integer) obj).intValue());
                break;
            case 5:
                c0627j.I(((Long) obj).longValue());
                break;
            case 6:
                c0627j.G(((Integer) obj).intValue());
                break;
            case 7:
                c0627j.C(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC0626i)) {
                    c0627j.K((String) obj);
                    break;
                } else {
                    c0627j.E((AbstractC0626i) obj);
                    break;
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                ((AbstractC0613a) obj).c(c0627j);
                break;
            case 10:
                AbstractC0613a abstractC0613a = (AbstractC0613a) obj;
                c0627j.M(((AbstractC0639w) abstractC0613a).a(null));
                abstractC0613a.c(c0627j);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (!(obj instanceof AbstractC0626i)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0627j.M(length);
                    c0627j.D(bArr, 0, length);
                    break;
                } else {
                    c0627j.E((AbstractC0626i) obj);
                    break;
                }
            case 12:
                c0627j.M(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC0641y)) {
                    c0627j.J(((Integer) obj).intValue());
                    break;
                } else {
                    c0627j.J(((InterfaceC0641y) obj).a());
                    break;
                }
            case 14:
                c0627j.G(((Integer) obj).intValue());
                break;
            case 15:
                c0627j.I(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c0627j.M((intValue >> 31) ^ (intValue << 1));
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                long longValue = ((Long) obj).longValue();
                c0627j.O((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a() {
        g0 g0Var;
        if (this.f11388b) {
            return;
        }
        int i9 = 0;
        while (true) {
            g0Var = this.f11387a;
            if (i9 >= g0Var.f11353b.size()) {
                break;
            }
            Map.Entry c3 = g0Var.c(i9);
            if (c3.getValue() instanceof AbstractC0639w) {
                AbstractC0639w abstractC0639w = (AbstractC0639w) c3.getValue();
                abstractC0639w.getClass();
                C0618c0 c0618c0 = C0618c0.f11338c;
                c0618c0.getClass();
                c0618c0.a(abstractC0639w.getClass()).b(abstractC0639w);
                abstractC0639w.i();
            }
            i9++;
        }
        if (!g0Var.f11355d) {
            if (g0Var.f11353b.size() > 0) {
                g0Var.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = g0Var.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!g0Var.f11355d) {
            g0Var.f11354c = g0Var.f11354c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(g0Var.f11354c);
            g0Var.f11357f = g0Var.f11357f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(g0Var.f11357f);
            g0Var.f11355d = true;
        }
        this.f11388b = true;
    }

    public final Object clone() {
        C0634q c0634q = new C0634q();
        g0 g0Var = this.f11387a;
        if (g0Var.f11353b.size() > 0) {
            Map.Entry c3 = g0Var.c(0);
            if (c3.getKey() != null) {
                throw new ClassCastException();
            }
            c3.getValue();
            throw null;
        }
        Iterator it = g0Var.d().iterator();
        if (!it.hasNext()) {
            return c0634q;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0634q) {
            return this.f11387a.equals(((C0634q) obj).f11387a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11387a.hashCode();
    }

    public C0634q(int i9) {
        a();
        a();
    }
}
