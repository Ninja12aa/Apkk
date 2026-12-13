package X0;

import android.os.SystemClock;
import h.e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f7333a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7334b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f7335c;

    /* renamed from: d, reason: collision with root package name */
    public static long f7336d;

    public static long a() {
        byte b9;
        SocketTimeoutException socketTimeoutException;
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            Object obj = f7334b;
            synchronized (obj) {
            }
            datagramSocket.setSoTimeout(PipesIterator.DEFAULT_QUEUE_SIZE);
            synchronized (obj) {
            }
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b10 = 0;
            SocketTimeoutException socketTimeoutException2 = null;
            int i9 = 0;
            int i10 = 0;
            while (i9 < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i9], 123);
                bArr2[b10] = 27;
                long currentTimeMillis = System.currentTimeMillis();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (currentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b10);
                    b9 = b10;
                    socketTimeoutException = socketTimeoutException2;
                    bArr = bArr2;
                } else {
                    long j9 = currentTimeMillis / 1000;
                    long j10 = currentTimeMillis - (j9 * 1000);
                    b9 = b10;
                    socketTimeoutException = socketTimeoutException2;
                    long j11 = j9 + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j11 >> 24);
                    bArr[41] = (byte) (j11 >> 16);
                    bArr[42] = (byte) (j11 >> 8);
                    bArr[43] = (byte) j11;
                    long j12 = (j10 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j12 >> 24);
                    bArr[45] = (byte) (j12 >> 16);
                    bArr[46] = (byte) (j12 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j13 = (elapsedRealtime2 - elapsedRealtime) + currentTimeMillis;
                    byte b11 = bArr3[b9];
                    int i11 = bArr3[1] & ForkServer.ERROR;
                    long d4 = d(bArr3, 24);
                    long d7 = d(bArr3, 32);
                    long d9 = d(bArr3, 40);
                    b((byte) ((b11 >> 6) & 3), (byte) (b11 & 7), i11, d9);
                    long j14 = (j13 + (((d9 - j13) + (d7 - d4)) / 2)) - elapsedRealtime2;
                    datagramSocket.close();
                    return j14;
                } catch (SocketTimeoutException e9) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException2 = e9;
                    } else {
                        SocketTimeoutException socketTimeoutException3 = socketTimeoutException;
                        socketTimeoutException3.addSuppressed(e9);
                        socketTimeoutException2 = socketTimeoutException3;
                    }
                    int i12 = i10 + 1;
                    if (i10 >= 10) {
                        break;
                    }
                    i9++;
                    i10 = i12;
                    b10 = b9;
                }
            }
            socketTimeoutException2.getClass();
            throw socketTimeoutException2;
        } finally {
        }
    }

    public static void b(byte b9, byte b10, int i9, long j9) {
        if (b9 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b10 != 4 && b10 != 5) {
            throw new IOException(e.i(b10, "SNTP: Untrusted mode: "));
        }
        if (i9 == 0 || i9 > 15) {
            throw new IOException(e.i(i9, "SNTP: Untrusted stratum: "));
        }
        if (j9 == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static long c(byte[] bArr, int i9) {
        int i10 = bArr[i9];
        int i11 = bArr[i9 + 1];
        int i12 = bArr[i9 + 2];
        int i13 = bArr[i9 + 3];
        if ((i10 & 128) == 128) {
            i10 = (i10 & 127) + 128;
        }
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
    }

    public static long d(byte[] bArr, int i9) {
        long c3 = c(bArr, i9);
        long c9 = c(bArr, i9 + 4);
        if (c3 == 0 && c9 == 0) {
            return 0L;
        }
        return ((c9 * 1000) / 4294967296L) + ((c3 - 2208988800L) * 1000);
    }
}
