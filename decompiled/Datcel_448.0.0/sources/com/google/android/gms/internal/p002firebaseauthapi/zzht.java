package com.google.android.gms.internal.p002firebaseauthapi;

import h.e;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* loaded from: classes.dex */
abstract class zzht {
    int[] zza;
    private final int zzb;

    public zzht(byte[] bArr, int i9) {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = zzhs.zza(bArr);
        this.zzb = i9;
    }

    public abstract int zza();

    public final ByteBuffer zza(byte[] bArr, int i9) {
        int[] zza = zza(zzhs.zza(bArr), i9);
        int[] iArr = (int[]) zza.clone();
        zzhs.zza(iArr);
        for (int i10 = 0; i10 < zza.length; i10++) {
            zza[i10] = zza[i10] + iArr[i10];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(zza, 0, 16);
        return order;
    }

    public abstract int[] zza(int[] iArr, int i9);

    public void zza(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() >= bArr2.length) {
            zza(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
            return;
        }
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    private final void zza(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length == zza()) {
            int remaining = byteBuffer2.remaining();
            int i9 = remaining / 64;
            int i10 = i9 + 1;
            for (int i11 = 0; i11 < i10; i11++) {
                ByteBuffer zza = zza(bArr, this.zzb + i11);
                if (i11 == i9) {
                    zzyt.zza(byteBuffer, byteBuffer2, zza, remaining % 64);
                } else {
                    zzyt.zza(byteBuffer, byteBuffer2, zza, 64);
                }
            }
            return;
        }
        throw new GeneralSecurityException(e.i(zza(), "The nonce length (in bytes) must be "));
    }

    public byte[] zza(byte[] bArr, ByteBuffer byteBuffer) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
        zza(bArr, allocate, byteBuffer);
        return allocate.array();
    }
}
