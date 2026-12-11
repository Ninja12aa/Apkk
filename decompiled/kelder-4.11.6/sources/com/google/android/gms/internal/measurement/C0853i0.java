package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C0630m;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.gms.internal.measurement.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0853i0 implements I0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0863j0 f7366a;

    static {
        C0783b0 c0783b0 = C0783b0.f7248a;
        int i5 = O.f7054a;
    }

    public C0853i0(AbstractC0863j0 abstractC0863j0) {
        this.f7366a = abstractC0863j0;
    }

    public final AbstractC0863j0 a(InputStream inputStream, C0783b0 c0783b0) {
        X i5 = X.i(inputStream, 4096);
        int i6 = AbstractC0863j0.zzd;
        AbstractC0863j0 i7 = this.f7366a.i();
        try {
            N0 a3 = K0.f7001c.a(i7.getClass());
            C0630m c0630m = (C0630m) i5.f7182U;
            if (c0630m == null) {
                c0630m = new C0630m(i5);
            }
            a3.e(i7, c0630m, c0783b0);
            a3.g(i7);
            i5.n(0);
            if (AbstractC0863j0.q(i7, true)) {
                return i7;
            }
            throw new R0().a();
        } catch (R0 e6) {
            throw e6.a();
        } catch (C0974v0 e7) {
            if (e7.f7604S) {
                throw new C0974v0(e7.getMessage(), e7);
            }
            throw e7;
        } catch (IOException e8) {
            if (e8.getCause() instanceof C0974v0) {
                throw ((C0974v0) e8.getCause());
            }
            throw new C0974v0(e8.getMessage(), e8);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof C0974v0) {
                throw ((C0974v0) e9.getCause());
            }
            throw e9;
        }
    }
}
