package HTTPClient;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class y0 implements w {

    /* renamed from: a, reason: collision with root package name */
    private static SSLSocketFactory f306a = (SSLSocketFactory) SSLSocketFactory.getDefault();

    @Override // HTTPClient.w
    public Socket a(Socket socket, String str, int i10) {
        ((SSLSocket) socket).startHandshake();
        return socket;
    }

    @Override // HTTPClient.w
    public Socket b(InetAddress inetAddress, int i10) {
        return (SSLSocket) f306a.createSocket(inetAddress, i10);
    }

    @Override // HTTPClient.w
    public Socket c(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
        return (SSLSocket) f306a.createSocket(inetAddress, i10, inetAddress2, i11);
    }

    @Override // HTTPClient.w
    public Object clone() {
        return this;
    }
}
