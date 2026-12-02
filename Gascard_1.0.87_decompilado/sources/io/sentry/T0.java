package io.sentry;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class T0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8729a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ISerializer f8730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ProfileChunk f8731c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f8732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8733e;

    public /* synthetic */ T0(ISerializer iSerializer, ProfileChunk profileChunk, AtomicReference atomicReference, File file) {
        this.f8730b = iSerializer;
        this.f8731c = profileChunk;
        this.f8733e = atomicReference;
        this.f8732d = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File file;
        switch (this.f8729a) {
            case 0:
                IProfileConverter iProfileConverter = (IProfileConverter) this.f8733e;
                ISerializer iSerializer = this.f8730b;
                file = this.f8732d;
                ProfileChunk profileChunk = this.f8731c;
                if (file != null) {
                    if (file.exists()) {
                        if (SentryBaseEvent.DEFAULT_PLATFORM.equals(profileChunk.f8609Y)) {
                            if (!C1155g0.f9911a.equals(iProfileConverter)) {
                                try {
                                    file.getAbsolutePath();
                                    profileChunk.f8617g0 = iProfileConverter.a();
                                } catch (Exception e5) {
                                    throw new Exception("Profile conversion failed", e5);
                                }
                            } else {
                                throw new Exception("No ProfileConverter available, dropping chunk.");
                            }
                        } else {
                            try {
                                String str = new String(io.sentry.vendor.a.b(io.sentry.util.a.q(file.getPath(), 52428800L)), "US-ASCII");
                                if (!str.isEmpty()) {
                                    profileChunk.f8616f0 = str;
                                } else {
                                    throw new Exception("Profiling trace file is empty");
                                }
                            } catch (UnsupportedEncodingException e6) {
                                throw new AssertionError(e6);
                            }
                        }
                    } else {
                        throw new Exception(AbstractC0025m0.D("Dropping profile chunk, because the file '", file.getName(), "' doesn't exists"));
                    }
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, W0.f8788d), RecognitionOptions.UPC_A);
                            try {
                                iSerializer.b(profileChunk, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                return byteArray;
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                        if (file != null) {
                        }
                    }
                } catch (IOException e7) {
                    throw new Exception("Failed to serialize profile chunk\n" + e7.getMessage());
                }
            default:
                ISerializer iSerializer2 = this.f8730b;
                ProfileChunk profileChunk2 = this.f8731c;
                AtomicReference atomicReference = (AtomicReference) this.f8733e;
                file = this.f8732d;
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, W0.f8788d));
                        try {
                            iSerializer2.b(profileChunk2, bufferedWriter2);
                            bufferedWriter2.flush();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            atomicReference.set(Integer.valueOf(byteArray2.length));
                            bufferedWriter2.close();
                            byteArrayOutputStream2.close();
                            try {
                                try {
                                    byte[] q6 = io.sentry.util.a.q(file.getPath(), 52428800L);
                                    file.delete();
                                    byte[] bArr = new byte[byteArray2.length + q6.length];
                                    System.arraycopy(byteArray2, 0, bArr, 0, byteArray2.length);
                                    System.arraycopy(q6, 0, bArr, byteArray2.length, q6.length);
                                    return bArr;
                                } catch (IOException e8) {
                                    throw new Exception("Failed to read perfetto trace file\n" + e8.getMessage());
                                }
                            } finally {
                                file.delete();
                            }
                        } finally {
                        }
                    } catch (Throwable th3) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (IOException e9) {
                    throw new Exception(AbstractC0025m0.C("Failed to serialize perfetto profile chunk\n", e9.getMessage()));
                }
        }
    }

    public /* synthetic */ T0(File file, ProfileChunk profileChunk, IProfileConverter iProfileConverter, ISerializer iSerializer) {
        this.f8732d = file;
        this.f8731c = profileChunk;
        this.f8733e = iProfileConverter;
        this.f8730b = iSerializer;
    }
}
