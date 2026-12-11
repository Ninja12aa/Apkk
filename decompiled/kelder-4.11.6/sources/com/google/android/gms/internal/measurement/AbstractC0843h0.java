package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0843h0 implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public final AbstractC0863j0 f7347S;

    /* renamed from: T, reason: collision with root package name */
    public AbstractC0863j0 f7348T;

    public AbstractC0843h0(AbstractC0863j0 abstractC0863j0) {
        this.f7347S = abstractC0863j0;
        if (abstractC0863j0.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f7348T = abstractC0863j0.i();
    }

    public static void b(List list, int i5) {
        int size = list.size() - i5;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String sb2 = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i5) {
                throw new NullPointerException(sb2);
            }
            list.remove(size2);
        }
    }

    public final void e() {
        if (this.f7348T.g()) {
            return;
        }
        AbstractC0863j0 i5 = this.f7347S.i();
        K0.f7001c.a(i5.getClass()).b(i5, this.f7348T);
        this.f7348T = i5;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final AbstractC0843h0 clone() {
        AbstractC0843h0 abstractC0843h0 = (AbstractC0843h0) this.f7347S.s(5);
        abstractC0843h0.f7348T = g();
        return abstractC0843h0;
    }

    public final AbstractC0863j0 g() {
        if (!this.f7348T.g()) {
            return this.f7348T;
        }
        AbstractC0863j0 abstractC0863j0 = this.f7348T;
        abstractC0863j0.getClass();
        K0.f7001c.a(abstractC0863j0.getClass()).g(abstractC0863j0);
        abstractC0863j0.h();
        return this.f7348T;
    }

    public final AbstractC0863j0 h() {
        AbstractC0863j0 g2 = g();
        g2.getClass();
        if (AbstractC0863j0.q(g2, true)) {
            return g2;
        }
        throw new R0();
    }

    public final void i(AbstractC0863j0 abstractC0863j0) {
        AbstractC0863j0 abstractC0863j02 = this.f7347S;
        if (abstractC0863j02.equals(abstractC0863j0)) {
            return;
        }
        if (!this.f7348T.g()) {
            AbstractC0863j0 i5 = abstractC0863j02.i();
            K0.f7001c.a(i5.getClass()).b(i5, this.f7348T);
            this.f7348T = i5;
        }
        AbstractC0863j0 abstractC0863j03 = this.f7348T;
        K0.f7001c.a(abstractC0863j03.getClass()).b(abstractC0863j03, abstractC0863j0);
    }

    public final void j(byte[] bArr, int i5, C0783b0 c0783b0) {
        if (!this.f7348T.g()) {
            AbstractC0863j0 i6 = this.f7347S.i();
            K0.f7001c.a(i6.getClass()).b(i6, this.f7348T);
            this.f7348T = i6;
        }
        try {
            K0.f7001c.a(this.f7348T.getClass()).a(this.f7348T, bArr, 0, i5, new P(c0783b0));
        } catch (C0974v0 e6) {
            throw e6;
        } catch (IOException e7) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e7);
        } catch (IndexOutOfBoundsException unused) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
