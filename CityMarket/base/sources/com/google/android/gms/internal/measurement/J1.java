package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.J1;
import com.google.android.gms.internal.measurement.O1;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class J1<MessageT extends O1<MessageT, BuilderT>, BuilderT extends J1<MessageT, BuilderT>> extends Y0<MessageT, BuilderT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1 f17494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O1 f17495b;

    public J1(MessageT messaget) {
        this.f17494a = messaget;
        if (messaget.l()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f17495b = messaget.n();
    }

    @Override // com.google.android.gms.internal.measurement.Y0
    public final /* bridge */ /* synthetic */ Y0 k(int i10, byte[] bArr) throws C1603d2 {
        A1 a10 = A1.f17265b;
        int i11 = C1585c1.f17929a;
        r(bArr, i10, A1.f17266c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.Y0
    public final /* bridge */ /* synthetic */ Y0 l(byte[] bArr, int i10, A1 a10) throws C1603d2 {
        r(bArr, i10, a10);
        return this;
    }

    public final void m() {
        if (this.f17495b.l()) {
            return;
        }
        O1 o1N = this.f17494a.n();
        C1975z2.f18520b.b(o1N.getClass()).c(o1N, this.f17495b);
        this.f17495b = o1N;
    }

    @Override // com.google.android.gms.internal.measurement.Y0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final J1 j() {
        J1 j10 = (J1) this.f17494a.x(5);
        j10.f17495b = o();
        return j10;
    }

    public final MessageT o() {
        if (!this.f17495b.l()) {
            return (MessageT) this.f17495b;
        }
        O1 o10 = this.f17495b;
        o10.getClass();
        C1975z2.f18520b.b(o10.getClass()).a(o10);
        o10.m();
        return (MessageT) this.f17495b;
    }

    public final MessageT p() {
        MessageT messaget = (MessageT) o();
        messaget.getClass();
        if (O1.v(messaget, true)) {
            return messaget;
        }
        throw new K2(messaget);
    }

    public final void q(O1 o10) {
        O1 o11 = this.f17494a;
        if (o10 != null && !o11.getClass().isInstance(o10)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (o11.equals(o10)) {
            return;
        }
        m();
        O1 o12 = this.f17495b;
        C1975z2.f18520b.b(o12.getClass()).c(o12, o10);
    }

    public final void r(byte[] bArr, int i10, A1 a10) throws C1603d2 {
        m();
        try {
            C1975z2.f18520b.b(this.f17495b.getClass()).d(this.f17495b, bArr, 0, i10, new C1602d1(a10));
        } catch (C1603d2 e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
