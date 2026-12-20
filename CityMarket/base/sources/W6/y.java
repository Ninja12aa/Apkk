package W6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: KmsEnvelopeAead.java */
/* JADX INFO: loaded from: classes.dex */
public final class y implements V6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f9147d = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<String> f9148e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V6.m f9150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V6.a f9151c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f9148e = Collections.unmodifiableSet(hashSet);
    }

    @Deprecated
    public y(p134i7.x xVar, V6.a aVar) {
        if (!f9148e.contains(xVar.N())) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.k("Unsupported DEK key type: ", xVar.N(), ". Only Tink AEAD key types are supported."));
        }
        this.f9149a = xVar.N();
        i7.x.b bVarR = p134i7.x.R(xVar);
        OutputPrefixType outputPrefixType = OutputPrefixType.RAW;
        bVarR.r();
        p134i7.x.H((p134i7.x) bVarR.f21196b, outputPrefixType);
        this.f9150b = com.google.crypto.tink.e.a(bVarR.b().n());
        this.f9151c = aVar;
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        V6.e eVarB = p055d7.p.f26543b.b(this.f9150b, null);
        byte[] bArrA = this.f9151c.a(p055d7.u.f26554b.g(eVarB, V6.p.f8546a).f21119b.p(), f9147d);
        if (bArrA.length > 4096) {
            throw new GeneralSecurityException("length of encrypted DEK too large");
        }
        byte[] bArrA2 = ((V6.a) p055d7.t.f26552b.a(eVarB, V6.a.class)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > 4096 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrB = this.f9151c.b(bArr3, f9147d);
            String str = this.f9149a;
            AbstractC2416i.h hVar = AbstractC2416i.f21305b;
            return ((V6.a) p055d7.t.f26552b.a(p055d7.u.f26554b.a(com.google.crypto.tink.c.a(str, AbstractC2416i.d(0, bArrB.length, bArrB), com.google.crypto.tink.c.a.f21124c, com.google.crypto.tink.c.b.f21132e, null), V6.p.f8546a), V6.a.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
