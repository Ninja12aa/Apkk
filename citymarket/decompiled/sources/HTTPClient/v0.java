package HTTPClient;

import com.google.android.gms.location.places.Place;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;

/* loaded from: classes.dex */
class v0 {

    /* renamed from: a, reason: collision with root package name */
    private String f280a;

    /* renamed from: b, reason: collision with root package name */
    private int f281b;

    /* renamed from: c, reason: collision with root package name */
    private int f282c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f283d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f284e;

    v0(String str, int i10) {
        this.f283d = false;
        this.f284e = null;
        this.f280a = str;
        this.f281b = i10;
        this.f282c = -1;
    }

    private static final Socket a(String str, int i10, InetAddress inetAddress, int i11) {
        InetAddress[] allByName = InetAddress.getAllByName(str);
        for (int i12 = 0; i12 < allByName.length; i12++) {
            try {
                return inetAddress == null ? new Socket(allByName[i12], i10) : new Socket(allByName[i12], i10, inetAddress, i11);
            } catch (SocketException e10) {
                if (i12 >= allByName.length - 1) {
                    throw e10;
                }
            }
        }
        return null;
    }

    private void d(InputStream inputStream, OutputStream outputStream) {
        throw new w0("GSSAPI authentication protocol not implemented");
    }

    private void e(InputStream inputStream, OutputStream outputStream) {
        c cVar;
        b0.c(64, "Socks: Entering authorization subnegotiation; method: Username/Password");
        try {
            cVar = c.o(this.f280a, this.f281b, "SOCKS5", "USER/PASS", null, null, true, false);
        } catch (a unused) {
            cVar = null;
        }
        if (cVar == null) {
            throw new w0("No Authorization info for SOCKS found (server requested username/password).");
        }
        h0[] t10 = cVar.t();
        if (t10 == null || t10.length == 0) {
            throw new w0("No Username/Password found in authorization info for SOCKS.");
        }
        String a10 = t10[0].a();
        String b10 = t10[0].b();
        b0.c(64, "Socks: Sending authorization request for user " + a10);
        byte[] bytes = a10.getBytes();
        byte[] bytes2 = b10.getBytes();
        byte[] bArr = new byte[bytes.length + 3 + bytes2.length];
        bArr[0] = 1;
        bArr[1] = (byte) bytes.length;
        System.arraycopy(bytes, 0, bArr, 2, bytes.length);
        bArr[bArr[1] + 2] = (byte) bytes2.length;
        System.arraycopy(bytes2, 0, bArr, bArr[1] + 3, bytes2.length);
        outputStream.write(bArr);
        int read = inputStream.read();
        if (read != 1) {
            throw new w0("Wrong version received in username/password subnegotiation response: " + read + "; expected: 1");
        }
        int read2 = inputStream.read();
        if (read2 != 0) {
            throw new w0("Username/Password authentication failed; status: " + read2);
        }
        b0.c(64, "Socks: Received response; version: " + read + "; status: " + read2);
    }

    private void f(InputStream inputStream, OutputStream outputStream, String str, int i10) {
        String str2 = "";
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(100);
        b0.c(64, "Socks: Beginning V4 Protocol Exchange for host " + str + ":" + i10);
        byte[] bArr = {0, 0, 0, 42};
        if (!this.f283d) {
            try {
                bArr = InetAddress.getByName(str).getAddress();
            } catch (SecurityException | UnknownHostException unused) {
                this.f283d = true;
            }
            if (this.f283d) {
                b0.c(64, "Socks: Switching to version 4A");
            }
        }
        if (this.f284e == null) {
            try {
                str2 = System.getProperty("user.name", "");
            } catch (SecurityException unused2) {
            }
            byte[] bytes = str2.getBytes();
            byte[] bArr2 = new byte[bytes.length + 1];
            this.f284e = bArr2;
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            this.f284e[str2.length()] = 0;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Socks: Sending connect request for user ");
        byte[] bArr3 = this.f284e;
        sb2.append(new String(bArr3, 0, bArr3.length - 1));
        b0.c(64, sb2.toString());
        byteArrayOutputStream.reset();
        byteArrayOutputStream.write(4);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write((i10 >> 8) & j3.f23711c);
        byteArrayOutputStream.write(i10 & j3.f23711c);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(this.f284e);
        if (this.f283d) {
            byteArrayOutputStream.write(str.getBytes("8859_1"));
            byteArrayOutputStream.write(0);
        }
        byteArrayOutputStream.writeTo(outputStream);
        int read = inputStream.read();
        if (read == -1) {
            throw new w0("Connection refused by server");
        }
        if (read == 4) {
            b0.c(64, "Socks: Warning: received version 4 instead of 0");
        } else if (read != 0) {
            throw new w0("Received invalid version: " + read + "; expected: 0");
        }
        int read2 = inputStream.read();
        b0.c(64, "Socks: Received response; version: " + read + "; status: " + read2);
        switch (read2) {
            case Place.TYPE_SYNAGOGUE /* 90 */:
                byte[] bArr4 = new byte[6];
                int i11 = 0;
                while (i11 < 6) {
                    int read3 = inputStream.read(bArr4, 0, 6 - i11);
                    if (read3 == -1) {
                        return;
                    } else {
                        i11 += read3;
                    }
                }
                return;
            case Place.TYPE_TAXI_STAND /* 91 */:
                throw new w0("Connection request rejected");
            case Place.TYPE_TRAIN_STATION /* 92 */:
                throw new w0("Connection request rejected: can't connect to identd");
            case Place.TYPE_TRAVEL_AGENCY /* 93 */:
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Connection request rejected: identd reports different user-id from ");
                byte[] bArr5 = this.f284e;
                sb3.append(new String(bArr5, 0, bArr5.length - 1));
                throw new w0(sb3.toString());
            default:
                throw new w0("Connection request rejected: unknown error " + read2);
        }
    }

    private void g(InputStream inputStream, OutputStream outputStream, String str, int i10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(100);
        b0.c(64, "Socks: Beginning V5 Protocol Exchange for host " + str + ":" + i10);
        b0.c(64, "Socks: Sending authentication request; methods No-Authentication, Username/Password");
        byteArrayOutputStream.reset();
        byteArrayOutputStream.write(5);
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.writeTo(outputStream);
        int read = inputStream.read();
        if (read == -1) {
            throw new w0("Connection refused by server");
        }
        if (read != 5) {
            throw new w0("Received invalid version: " + read + "; expected: 5");
        }
        int read2 = inputStream.read();
        b0.c(64, "Socks: Received response; version: " + read + "; method: " + read2);
        if (read2 == -1) {
            throw new w0("Server unwilling to accept any standard authentication methods");
        }
        if (read2 != 0) {
            if (read2 == 1) {
                d(inputStream, outputStream);
            } else {
                if (read2 != 2) {
                    throw new w0("Cannot handle authentication method " + read2);
                }
                e(inputStream, outputStream);
            }
        }
        b0.c(64, "Socks: Sending connect request");
        byteArrayOutputStream.reset();
        byteArrayOutputStream.write(5);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(str.length() & j3.f23711c);
        byteArrayOutputStream.write(str.getBytes("8859_1"));
        byteArrayOutputStream.write((i10 >> 8) & j3.f23711c);
        byteArrayOutputStream.write(i10 & j3.f23711c);
        byteArrayOutputStream.writeTo(outputStream);
        int read3 = inputStream.read();
        if (read3 != 5) {
            throw new w0("Received invalid version: " + read3 + "; expected: 5");
        }
        int read4 = inputStream.read();
        b0.c(64, "Socks: Received response; version: " + read3 + "; status: " + read4);
        switch (read4) {
            case 0:
                inputStream.read();
                int read5 = inputStream.read();
                int i11 = 4;
                if (read5 != 1) {
                    if (read5 == 3) {
                        i11 = inputStream.read();
                    } else {
                        if (read5 != 4) {
                            throw new w0("Invalid address type received from server: " + read5);
                        }
                        i11 = 16;
                    }
                }
                int i12 = i11 + 2;
                byte[] bArr = new byte[i12];
                int i13 = 0;
                while (i13 < i12) {
                    int read6 = inputStream.read(bArr, 0, i12 - i13);
                    if (read6 == -1) {
                        return;
                    } else {
                        i13 += read6;
                    }
                }
                return;
            case 1:
                throw new w0("General SOCKS server failure");
            case 2:
                throw new w0("Connection not allowed");
            case 3:
                throw new w0("Network unreachable");
            case 4:
                throw new w0("Host unreachable");
            case 5:
                throw new w0("Connection refused");
            case 6:
                throw new w0("TTL expired");
            case 7:
                throw new w0("Command not supported");
            case 8:
                throw new w0("Address type not supported");
            default:
                throw new w0("Unknown reply received from server: " + read4);
        }
    }

    Socket b(String str, int i10) {
        return c(str, i10, null, -1);
    }

    Socket c(String str, int i10, InetAddress inetAddress, int i11) {
        Socket socket = null;
        try {
            b0.c(64, "Socks: contacting server on " + this.f280a + ":" + this.f281b);
            socket = a(this.f280a, this.f281b, inetAddress, i11);
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            int i12 = this.f282c;
            if (i12 == -1) {
                try {
                    f(inputStream, outputStream, str, i10);
                    this.f282c = 4;
                } catch (w0 e10) {
                    b0.c(64, "Socks: V4 request failed: " + e10.getMessage());
                    socket.close();
                    socket = a(this.f280a, this.f281b, inetAddress, i11);
                    g(socket.getInputStream(), socket.getOutputStream(), str, i10);
                    this.f282c = 5;
                }
            } else if (i12 == 4) {
                f(inputStream, outputStream, str, i10);
            } else {
                if (i12 != 5) {
                    throw new Error("SocksClient internal error: unknown version " + this.f282c);
                }
                g(inputStream, outputStream, str, i10);
            }
            b0.c(64, "Socks: connection established.");
            return socket;
        } catch (IOException e11) {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            throw e11;
        }
    }

    public String toString() {
        return getClass().getName() + "[" + this.f280a + ":" + this.f281b + "]";
    }

    v0(String str, int i10, int i11) {
        this.f283d = false;
        this.f284e = null;
        this.f280a = str;
        this.f281b = i10;
        if (i11 == 4 || i11 == 5) {
            this.f282c = i11;
            return;
        }
        throw new w0("SOCKS Version not supported: " + i11);
    }
}
