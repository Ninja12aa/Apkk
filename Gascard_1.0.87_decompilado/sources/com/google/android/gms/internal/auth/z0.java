package com.google.android.gms.internal.auth;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z0 extends L {
    private static final z0 zzb;
    private M zzd = C0801i0.f6624Q;

    static {
        z0 z0Var = new z0();
        zzb = z0Var;
        L.e(z0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0044, code lost:
    
        if (r7 != false) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.auth.D, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z0 j(byte[] bArr) {
        z0 z0Var = zzb;
        int length = bArr.length;
        H h6 = H.f6566a;
        L b6 = z0Var.b();
        try {
            C0799h0 c0799h0 = C0799h0.f6619c;
            k0 a6 = c0799h0.a(b6.getClass());
            ?? obj = new Object();
            h6.getClass();
            a6.e(b6, bArr, 0, length, obj);
            a6.d(b6);
            byte byteValue = ((Byte) b6.h(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue != 0) {
                    boolean f2 = c0799h0.a(b6.getClass()).f(b6);
                    b6.h(2);
                }
                throw new IOException(new RuntimeException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).").getMessage());
            }
            return (z0) b6;
        } catch (P e5) {
            throw e5;
        } catch (m0 e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            if (e7.getCause() instanceof P) {
                throw ((P) e7.getCause());
            }
            throw new IOException(e7.getMessage(), e7);
        } catch (IndexOutOfBoundsException unused) {
            throw P.c();
        }
    }

    @Override // com.google.android.gms.internal.auth.L
    public final Object h(int i6) {
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new y0();
                }
                return new z0();
            }
            return new C0803j0(zzb, new Object[]{"zzd"});
        }
        return (byte) 1;
    }

    public final M k() {
        return this.zzd;
    }
}
