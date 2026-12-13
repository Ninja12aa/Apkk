package D0;

import D4.q;
import D4.t;
import D4.v;
import J2.InterfaceC0089p;
import J5.B;
import N4.C0172h;
import N4.C0187x;
import N4.J;
import N4.r0;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.crypto.tink.internal.r;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.D;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC1514i, InterfaceC0089p, com.google.crypto.tink.internal.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1251a;

    public /* synthetic */ c(int i9) {
        this.f1251a = i9;
    }

    @Override // com.google.crypto.tink.internal.d
    public C4.b a(r rVar) {
        D4.j jVar;
        switch (this.f1251a) {
            case 25:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    C0172h D8 = C0172h.D((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (D8.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C4.k kVar = new C4.k();
                    kVar.f1096a = null;
                    kVar.f1097b = null;
                    kVar.f1098c = null;
                    kVar.f1099d = null;
                    D4.j jVar2 = D4.j.f1457j;
                    kVar.f1100e = jVar2;
                    int size = D8.z().A().size();
                    if (size != 16 && size != 24 && size != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                    }
                    kVar.f1096a = Integer.valueOf(size);
                    int size2 = D8.A().A().size();
                    if (size2 < 16) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(size2)));
                    }
                    kVar.f1097b = Integer.valueOf(size2);
                    int A8 = D8.A().B().A();
                    if (A8 < 10) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(A8)));
                    }
                    kVar.f1098c = Integer.valueOf(A8);
                    kVar.f1099d = D4.l.a(D8.A().B().z());
                    r0 r0Var = (r0) rVar.f10780e;
                    int ordinal = r0Var.ordinal();
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
                                }
                            }
                        }
                        jVar2 = D4.j.f1456i;
                    } else {
                        jVar2 = D4.j.f1455h;
                    }
                    kVar.f1100e = jVar2;
                    D4.k f9 = kVar.f();
                    B b9 = new B(3, false);
                    b9.f3831c = null;
                    b9.f3832d = null;
                    b9.f3833e = null;
                    b9.f3830b = f9;
                    b9.f3831c = new n(P4.a.a(D8.z().A().y()), 13);
                    b9.f3832d = new n(P4.a.a(D8.A().A().y()), 13);
                    b9.f3833e = (Integer) rVar.f10781f;
                    return b9.f();
                } catch (D unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 26:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
                }
                try {
                    N4.r D9 = N4.r.D((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (D9.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    D4.j jVar3 = D4.j.m;
                    int size3 = D9.z().size();
                    if (size3 != 16 && size3 != 24 && size3 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size3)));
                    }
                    int y8 = D9.A().y();
                    if (y8 != 12 && y8 != 16) {
                        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(y8)));
                    }
                    r0 r0Var2 = (r0) rVar.f10780e;
                    int ordinal2 = r0Var2.ordinal();
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                if (ordinal2 != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var2.b());
                                }
                            }
                        }
                        jVar3 = D4.j.l;
                    } else {
                        jVar3 = D4.j.f1458k;
                    }
                    D4.n nVar = new D4.n(size3, y8, 16, jVar3);
                    s3.k kVar2 = new s3.k(3);
                    kVar2.f16022c = null;
                    kVar2.f16023d = null;
                    kVar2.f16021b = nVar;
                    kVar2.f16022c = new n(P4.a.a(D9.z().y()), 13);
                    kVar2.f16023d = (Integer) rVar.f10781f;
                    return kVar2.n();
                } catch (D unused2) {
                    throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                }
            case 27:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
                }
                try {
                    C0187x B8 = C0187x.B((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (B8.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    D4.j jVar4 = D4.j.f1461p;
                    int size4 = B8.y().size();
                    if (size4 != 16 && size4 != 24 && size4 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size4)));
                    }
                    r0 r0Var3 = (r0) rVar.f10780e;
                    int ordinal3 = r0Var3.ordinal();
                    if (ordinal3 != 1) {
                        if (ordinal3 != 2) {
                            if (ordinal3 != 3) {
                                if (ordinal3 != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var3.b());
                                }
                            }
                        }
                        jVar4 = D4.j.f1460o;
                    } else {
                        jVar4 = D4.j.f1459n;
                    }
                    q qVar = new q(size4, 12, 16, jVar4);
                    p2.b bVar = new p2.b(4, false);
                    bVar.f14913c = null;
                    bVar.f14914d = null;
                    bVar.f14912b = qVar;
                    bVar.f14913c = new n(P4.a.a(B8.y().y()), 13);
                    bVar.f14914d = (Integer) rVar.f10781f;
                    return bVar.f();
                } catch (D unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 28:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
                }
                try {
                    N4.B B9 = N4.B.B((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (B9.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    D4.j jVar5 = D4.j.f1464s;
                    int size5 = B9.y().size();
                    if (size5 != 16 && size5 != 32) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(size5)));
                    }
                    r0 r0Var4 = (r0) rVar.f10780e;
                    int ordinal4 = r0Var4.ordinal();
                    if (ordinal4 != 1) {
                        if (ordinal4 != 2) {
                            if (ordinal4 != 3) {
                                if (ordinal4 != 4) {
                                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var4.b());
                                }
                            }
                        }
                        jVar5 = D4.j.f1463r;
                    } else {
                        jVar5 = D4.j.f1462q;
                    }
                    t tVar = new t(size5, jVar5);
                    s3.k kVar3 = new s3.k(4);
                    kVar3.f16022c = null;
                    kVar3.f16023d = null;
                    kVar3.f16021b = tVar;
                    kVar3.f16022c = new n(P4.a.a(B9.y().y()), 13);
                    kVar3.f16023d = (Integer) rVar.f10781f;
                    return kVar3.o();
                } catch (D unused4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            default:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    J B10 = J.B((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (B10.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    r0 r0Var5 = (r0) rVar.f10780e;
                    int ordinal5 = r0Var5.ordinal();
                    if (ordinal5 != 1) {
                        if (ordinal5 != 2) {
                            if (ordinal5 == 3) {
                                jVar = D4.j.f1467v;
                            } else if (ordinal5 != 4) {
                                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var5.b());
                            }
                        }
                        jVar = D4.j.f1466u;
                    } else {
                        jVar = D4.j.f1465t;
                    }
                    return v.b(jVar, new n(P4.a.a(B10.y().y()), 13), (Integer) rVar.f10781f);
                } catch (D unused5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
        }
    }

    @Override // J2.InterfaceC0089p
    public void c(boolean z8) {
        if (z8) {
            u2.d dVar = u2.d.f16494a;
            if (O2.a.b(u2.d.class)) {
                return;
            }
            try {
                u2.d.f16499f.set(true);
                return;
            } catch (Throwable th) {
                O2.a.a(th, u2.d.class);
                return;
            }
        }
        u2.d dVar2 = u2.d.f16494a;
        if (O2.a.b(u2.d.class)) {
            return;
        }
        try {
            u2.d.f16499f.set(false);
        } catch (Throwable th2) {
            O2.a.a(th2, u2.d.class);
        }
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        l lVar = (l) obj;
        switch (this.f1251a) {
            case 0:
                lVar.getClass();
                break;
            case 1:
                lVar.getClass();
                break;
            case 2:
                lVar.getClass();
                break;
            case 3:
                lVar.getClass();
                break;
            case 4:
                lVar.getClass();
                break;
            case 5:
                lVar.getClass();
                break;
            case 6:
                lVar.getClass();
                break;
            case 7:
                lVar.getClass();
                break;
            case 8:
                lVar.getClass();
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                lVar.getClass();
                break;
            case 10:
                lVar.getClass();
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                lVar.getClass();
                break;
            case 12:
                lVar.getClass();
                break;
            case 13:
                lVar.getClass();
                break;
            case 14:
                lVar.getClass();
                break;
            case 15:
                lVar.getClass();
                break;
            case 16:
                lVar.getClass();
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                lVar.getClass();
                break;
            case 18:
                lVar.getClass();
                break;
            case 19:
                lVar.getClass();
                break;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                lVar.getClass();
                break;
            case 21:
                lVar.getClass();
                break;
            case 22:
                lVar.getClass();
                break;
            default:
                lVar.getClass();
                break;
        }
    }

    public /* synthetic */ c(a aVar, V0.j jVar) {
        this.f1251a = 11;
    }
}
