package ab;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import va.l;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private int f552a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f553b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f554c;

    /* renamed from: d, reason: collision with root package name */
    private final List f555d;

    public b(List list) {
        aa.k.f(list, "connectionSpecs");
        this.f555d = list;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f555d.size();
        for (int i10 = this.f552a; i10 < size; i10++) {
            if (((l) this.f555d.get(i10)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final l a(SSLSocket sSLSocket) {
        l lVar;
        aa.k.f(sSLSocket, "sslSocket");
        int i10 = this.f552a;
        int size = this.f555d.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = (l) this.f555d.get(i10);
            i10++;
            if (lVar.e(sSLSocket)) {
                this.f552a = i10;
                break;
            }
        }
        if (lVar != null) {
            this.f553b = c(sSLSocket);
            lVar.c(sSLSocket, this.f554c);
            return lVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f554c);
        sb2.append(',');
        sb2.append(" modes=");
        sb2.append(this.f555d);
        sb2.append(',');
        sb2.append(" supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        aa.k.c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        aa.k.e(arrays, "java.util.Arrays.toString(this)");
        sb2.append(arrays);
        throw new UnknownServiceException(sb2.toString());
    }

    public final boolean b(IOException iOException) {
        aa.k.f(iOException, "e");
        this.f554c = true;
        return (!this.f553b || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException) || ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }
}
