package V6;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.nio.charset.Charset;
import p134i7.z;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8547a = 0;

    static {
        Charset.forName("UTF-8");
    }

    private q() {
    }

    public static z a(com.google.crypto.tink.proto.a aVar) {
        z.b bVarK = z.K();
        int iN = aVar.N();
        bVarK.r();
        z.I((z) bVarK.f21196b, iN);
        for (com.google.crypto.tink.proto.a.c cVar : aVar.M()) {
            z.c.a aVarM = z.c.M();
            String strN = cVar.M().N();
            aVarM.r();
            z.c.K((z.c) aVarM.f21196b, strN);
            KeyStatusType keyStatusTypeP = cVar.P();
            aVarM.r();
            z.c.J((z.c) aVarM.f21196b, keyStatusTypeP);
            OutputPrefixType outputPrefixTypeO = cVar.O();
            aVarM.r();
            z.c.I((z.c) aVarM.f21196b, outputPrefixTypeO);
            int iN2 = cVar.N();
            aVarM.r();
            z.c.H((z.c) aVarM.f21196b, iN2);
            z.c cVarB = aVarM.b();
            bVarK.r();
            z.H((z) bVarK.f21196b, cVarB);
        }
        return bVarK.b();
    }
}
