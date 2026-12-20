package com.google.crypto.tink;

import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import java.security.GeneralSecurityException;
import p055d7.J;

/* JADX INFO: compiled from: ProtoParametersSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2416i f21138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b f21140c;

    private d(AbstractC2416i abstractC2416i, String str, c.b bVar) {
        this.f21138a = abstractC2416i;
        this.f21139b = str;
        this.f21140c = bVar;
    }

    public static d a(AbstractC2416i abstractC2416i, String str, c.b bVar) throws GeneralSecurityException {
        int i10 = J.f26515a;
        byte[] bArr = new byte[str.length()];
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i11] = (byte) cCharAt;
        }
        p166k7.a.b(bArr);
        return new d(abstractC2416i, str, bVar);
    }
}
