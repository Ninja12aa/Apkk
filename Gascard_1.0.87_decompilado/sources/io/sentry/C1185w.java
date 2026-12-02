package io.sentry;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1185w implements IEnvelopeReader {

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f10452b = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final ISerializer f10453a;

    public C1185w(ISerializer iSerializer) {
        this.f10453a = iSerializer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        r13 = new io.sentry.SentryEnvelope(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00af, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b2, code lost:
    
        return r13;
     */
    @Override // io.sentry.IEnvelopeReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryEnvelope a(InputStream inputStream) {
        ISerializer iSerializer = this.f10453a;
        Charset charset = f10452b;
        byte[] bArr = new byte[RecognitionOptions.UPC_E];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i6 = 0;
        int i7 = -1;
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                int i8 = 0;
                while (true) {
                    if (i7 == -1 && i8 < read) {
                        if (bArr[i8] == 10) {
                            i7 = i6 + i8;
                            break;
                        }
                        i8++;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, read);
                i6 += read;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length != 0) {
            if (i7 != -1) {
                StringReader stringReader = new StringReader(new String(byteArray, 0, i7, charset));
                try {
                    R0 r02 = (R0) iSerializer.a(stringReader, R0.class);
                    stringReader.close();
                    if (r02 != null) {
                        int i9 = i7 + 1;
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            int i10 = i9;
                            while (true) {
                                if (i10 < byteArray.length) {
                                    if (byteArray[i10] == 10) {
                                        break;
                                    }
                                    i10++;
                                } else {
                                    i10 = -1;
                                    break;
                                }
                            }
                            if (i10 != -1) {
                                stringReader = new StringReader(new String(byteArray, i9, i10 - i9, charset));
                                try {
                                    X0 x02 = (X0) iSerializer.a(stringReader, X0.class);
                                    stringReader.close();
                                    if (x02 == null || x02.a() <= 0) {
                                        break;
                                    }
                                    int a6 = x02.a() + i10;
                                    int i11 = a6 + 1;
                                    if (i11 <= byteArray.length) {
                                        arrayList.add(new W0(x02, Arrays.copyOfRange(byteArray, i10 + 1, i11)));
                                        if (i11 == byteArray.length) {
                                            break;
                                        }
                                        i9 = a6 + 2;
                                        if (i9 == byteArray.length) {
                                            if (byteArray[i11] != 10) {
                                                throw new IllegalArgumentException("Envelope has invalid data following an item.");
                                            }
                                        }
                                    } else {
                                        throw new IllegalArgumentException("Invalid length for item at index '" + arrayList.size() + "'. Item is '" + i11 + "' bytes. There are '" + byteArray.length + "' in the buffer.");
                                    }
                                } finally {
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid envelope. Item at index '" + arrayList.size() + "'. has no header delimiter.");
                            }
                        }
                        throw new IllegalArgumentException("Item header at index '" + arrayList.size() + "' is null or empty.");
                    }
                    throw new IllegalArgumentException("Envelope header is null.");
                } finally {
                }
            }
            throw new IllegalArgumentException("Envelope contains no header.");
        }
        throw new IllegalArgumentException("Empty stream.");
    }
}
