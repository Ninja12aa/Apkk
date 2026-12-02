package g3;

import O2.H6;
import androidx.datastore.preferences.protobuf.AbstractC0687j;
import i3.EnumC1053c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1053c f7610d = EnumC1053c.ALGORITHM_NOT_FIPS;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0687j f7611a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0687j f7612b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7613c;

    public d(byte[] bArr, int i6) {
        this.f7613c = i6;
        if (f7610d.a()) {
            this.f7611a = d(bArr, 1);
            this.f7612b = d(bArr, 0);
            return;
        }
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static byte[] c(byte[] bArr, ByteBuffer byteBuffer) {
        int length;
        int i6;
        if (bArr.length % 16 == 0) {
            length = bArr.length;
        } else {
            length = (bArr.length + 16) - (bArr.length % 16);
        }
        int remaining = byteBuffer.remaining();
        int i7 = remaining % 16;
        if (i7 == 0) {
            i6 = remaining;
        } else {
            i6 = (remaining + 16) - i7;
        }
        int i8 = i6 + length;
        ByteBuffer order = ByteBuffer.allocate(i8 + 16).order(ByteOrder.LITTLE_ENDIAN);
        order.put(bArr);
        order.position(length);
        order.put(byteBuffer);
        order.position(i8);
        order.putLong(bArr.length);
        order.putLong(remaining);
        return order.array();
    }

    public final byte[] a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() >= 16) {
            int position = byteBuffer.position();
            byte[] bArr3 = new byte[16];
            byteBuffer.position(byteBuffer.limit() - 16);
            byteBuffer.get(bArr3);
            byteBuffer.position(position);
            byteBuffer.limit(byteBuffer.limit() - 16);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            try {
                byte[] bArr4 = new byte[32];
                this.f7612b.a(bArr, 0).get(bArr4);
                if (MessageDigest.isEqual(H6.a(bArr4, c(bArr2, byteBuffer)), bArr3)) {
                    byteBuffer.position(position);
                    AbstractC0687j abstractC0687j = this.f7611a;
                    abstractC0687j.getClass();
                    ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
                    abstractC0687j.k(bArr, allocate, byteBuffer);
                    return allocate.array();
                }
                throw new GeneralSecurityException("invalid MAC");
            } catch (GeneralSecurityException e5) {
                throw new AEADBadTagException(e5.toString());
            }
        }
        throw new GeneralSecurityException("ciphertext too short");
    }

    public final void b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (byteBuffer.remaining() >= bArr2.length + 16) {
            int position = byteBuffer.position();
            AbstractC0687j abstractC0687j = this.f7611a;
            abstractC0687j.getClass();
            if (byteBuffer.remaining() >= bArr2.length) {
                abstractC0687j.k(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
                byteBuffer.position(position);
                byteBuffer.limit(byteBuffer.limit() - 16);
                if (bArr3 == null) {
                    bArr3 = new byte[0];
                }
                byte[] bArr4 = new byte[32];
                this.f7612b.a(bArr, 0).get(bArr4);
                byte[] a6 = H6.a(bArr4, c(bArr3, byteBuffer));
                byteBuffer.limit(byteBuffer.limit() + 16);
                byteBuffer.put(a6);
                return;
            }
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    public final AbstractC0687j d(byte[] bArr, int i6) {
        switch (this.f7613c) {
            case 0:
                return new c(bArr, i6, 0);
            default:
                return new c(bArr, i6, 1);
        }
    }
}
