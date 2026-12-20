package p139ic;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.crypto.SecretKey;
import p107gc.C2753i4;
import p107gc.C2757j2;
import p107gc.C2841x3;
import p107gc.H2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<C2757j2> f28876e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecretKey f28877d;

    static {
        Set<C2841x3> set = H2.f27732a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2757j2.f28284i);
        f28876e = Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(SecretKey secretKey) throws C2753i4 {
        byte[] encoded = secretKey.getEncoded();
        Set<C2841x3> set = H2.f27733b.get(Integer.valueOf(encoded == null ? 0 : encoded.length * 8));
        if (set == null) {
            throw new C2753i4("The Content Encryption Key length must be 128 bits (16 bytes), 192 bits (24 bytes), 256 bits (32 bytes), 384 bits (48 bytes) or 512 bites (64 bytes)");
        }
        super(f28876e, set);
        this.f28877d = secretKey;
    }
}
