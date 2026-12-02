package io.sentry;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class U0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8763a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f8764b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ISerializer f8765c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8767e;

    public /* synthetic */ U0(Attachment attachment, long j, ISerializer iSerializer, ILogger iLogger) {
        this.f8766d = attachment;
        this.f8764b = j;
        this.f8765c = iSerializer;
        this.f8767e = iLogger;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ByteArrayOutputStream byteArrayOutputStream;
        int i6 = this.f8763a;
        Object obj = this.f8767e;
        ISerializer iSerializer = this.f8765c;
        long j = this.f8764b;
        Object obj2 = this.f8766d;
        switch (i6) {
            case 0:
                File file = (File) obj2;
                ProfilingTraceData profilingTraceData = (ProfilingTraceData) obj;
                if (file.exists()) {
                    try {
                        String str = new String(io.sentry.vendor.a.b(io.sentry.util.a.q(file.getPath(), j)), "US-ASCII");
                        if (!str.isEmpty()) {
                            profilingTraceData.f8643u0 = str;
                            try {
                                profilingTraceData.f8629e0 = (List) profilingTraceData.f8619L.call();
                            } catch (Throwable unused) {
                            }
                            try {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    try {
                                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, W0.f8788d), RecognitionOptions.UPC_A);
                                        try {
                                            iSerializer.b(profilingTraceData, bufferedWriter);
                                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                            bufferedWriter.close();
                                            byteArrayOutputStream2.close();
                                            return byteArray;
                                        } finally {
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            byteArrayOutputStream2.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                } catch (IOException e5) {
                                    throw new Exception("Failed to serialize profiling trace data\n" + e5.getMessage());
                                }
                            } finally {
                                file.delete();
                            }
                        }
                        throw new Exception("Profiling trace file is empty");
                    } catch (UnsupportedEncodingException e6) {
                        throw new AssertionError(e6);
                    }
                }
                throw new Exception(AbstractC0025m0.D("Dropping profiling trace data, because the file '", file.getName(), "' doesn't exists"));
            default:
                Attachment attachment = (Attachment) obj2;
                ILogger iLogger = (ILogger) obj;
                byte[] bArr = attachment.f8466a;
                String str2 = attachment.f8469d;
                if (bArr != null) {
                    W0.a(bArr.length, j, str2);
                } else {
                    io.sentry.protocol.y yVar = attachment.f8467b;
                    if (yVar != null) {
                        Charset charset = io.sentry.util.e.f10399a;
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Throwable th3) {
                            iLogger.E(SentryLevel.ERROR, "Could not serialize serializable", th3);
                            bArr = null;
                        }
                        try {
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, io.sentry.util.e.f10399a));
                            try {
                                iSerializer.b(yVar, bufferedWriter2);
                                bArr = byteArrayOutputStream.toByteArray();
                                bufferedWriter2.close();
                                byteArrayOutputStream.close();
                                if (bArr != null) {
                                    W0.a(bArr.length, j, str2);
                                }
                                throw new Exception(AbstractC0025m0.D("Couldn't attach the attachment ", str2, ".\nPlease check that either bytes, serializable, path or provider is set."));
                            } finally {
                            }
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    }
                    Callable callable = attachment.f8468c;
                    if (callable != null && (bArr = (byte[]) callable.call()) != null) {
                        W0.a(bArr.length, j, str2);
                    }
                    throw new Exception(AbstractC0025m0.D("Couldn't attach the attachment ", str2, ".\nPlease check that either bytes, serializable, path or provider is set."));
                }
                return bArr;
        }
    }

    public /* synthetic */ U0(File file, long j, ProfilingTraceData profilingTraceData, ISerializer iSerializer) {
        this.f8766d = file;
        this.f8764b = j;
        this.f8767e = profilingTraceData;
        this.f8765c = iSerializer;
    }
}
