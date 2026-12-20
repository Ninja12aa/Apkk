package HTTPClient;

import java.net.InetAddress;
import java.net.Socket;

/* loaded from: classes.dex */
public interface w {
    Socket a(Socket socket, String str, int i10);

    Socket b(InetAddress inetAddress, int i10);

    Socket c(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11);

    Object clone();
}
