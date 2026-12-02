package io.sentry;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.protocol.SentryTransaction;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f8788d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final X0 f8789a;

    /* renamed from: b, reason: collision with root package name */
    public final Callable f8790b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8791c;

    public W0(X0 x02, byte[] bArr) {
        this.f8789a = x02;
        this.f8791c = bArr;
        this.f8790b = null;
    }

    public static void a(long j, long j6, String str) {
        if (j <= j6) {
        } else {
            throw new Exception(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j), Long.valueOf(j6)));
        }
    }

    public static W0 b(ISerializer iSerializer, io.sentry.clientreport.b bVar) {
        io.sentry.util.a.s("ISerializer is required.", iSerializer);
        V0.a aVar = new V0.a(25, new M1.G(iSerializer, 7, bVar));
        return new W0(new X0(e1.resolve(bVar), new S0(aVar, 18), "application/json", null, null), new S0(aVar, 19));
    }

    public static W0 c(ProfileChunk profileChunk, ISerializer iSerializer) {
        String str;
        File file = profileChunk.f8615e0;
        if (file != null && file.exists()) {
            AtomicReference atomicReference = new AtomicReference(null);
            V0.a aVar = new V0.a(25, new T0(iSerializer, profileChunk, atomicReference, file));
            return new W0(new X0(e1.ProfileChunk, -1, new S0(aVar, 4), profileChunk.f8614d0, file.getName(), null, profileChunk.f8609Y, null, new B(1, atomicReference)), new S0(aVar, 5));
        }
        if (file != null) {
            str = file.getName();
        } else {
            str = "null";
        }
        throw new Exception(AbstractC0025m0.D("Dropping perfetto profile chunk, because the trace file '", str, "' doesn't exist"));
    }

    public static W0 d(ProfileChunk profileChunk, ISerializer iSerializer, IProfileConverter iProfileConverter) {
        String str;
        File file = profileChunk.f8615e0;
        V0.a aVar = new V0.a(25, new T0(file, profileChunk, iProfileConverter, iSerializer));
        e1 e1Var = e1.ProfileChunk;
        S0 s02 = new S0(aVar, 2);
        if (file != null) {
            str = file.getName();
        } else {
            str = null;
        }
        return new W0(new X0(e1Var, s02, "application-json", str, null, profileChunk.f8609Y, null), new S0(aVar, 3));
    }

    public static W0 e(ISerializer iSerializer, Session session) {
        io.sentry.util.a.s("ISerializer is required.", iSerializer);
        io.sentry.util.a.s("Session is required.", session);
        V0.a aVar = new V0.a(25, new M1.G(iSerializer, 2, session));
        return new W0(new X0(e1.Session, new S0(aVar, 6), "application/json", null, null), new S0(aVar, 14));
    }

    public static byte[] i(LinkedHashMap linkedHashMap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (linkedHashMap.size() | RecognitionOptions.ITF));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(f8788d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final io.sentry.clientreport.b f(ISerializer iSerializer) {
        X0 x02 = this.f8789a;
        if (x02 != null && x02.f8796X == e1.ClientReport) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), f8788d));
            try {
                io.sentry.clientreport.b bVar = (io.sentry.clientreport.b) iSerializer.a(bufferedReader, io.sentry.clientreport.b.class);
                bufferedReader.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return null;
    }

    public final byte[] g() {
        Callable callable;
        if (this.f8791c == null && (callable = this.f8790b) != null) {
            this.f8791c = (byte[]) callable.call();
        }
        return this.f8791c;
    }

    public final SentryTransaction h(ISerializer iSerializer) {
        X0 x02 = this.f8789a;
        if (x02 != null && x02.f8796X == e1.Transaction) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), f8788d));
            try {
                SentryTransaction sentryTransaction = (SentryTransaction) iSerializer.a(bufferedReader, SentryTransaction.class);
                bufferedReader.close();
                return sentryTransaction;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return null;
    }

    public W0(X0 x02, Callable callable) {
        this.f8789a = x02;
        this.f8790b = callable;
        this.f8791c = null;
    }
}
