package M1;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.CheckIn;
import io.sentry.ILogger;
import io.sentry.ISerializer;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.Session;
import io.sentry.UserFeedback;
import io.sentry.W0;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.h1;
import io.sentry.m1;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class G implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1996a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1997b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1998c;

    public /* synthetic */ G(Object obj, int i6, Object obj2) {
        this.f1996a = i6;
        this.f1997b = obj;
        this.f1998c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        int i6;
        ComponentName startService;
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedWriter bufferedWriter;
        switch (this.f1996a) {
            case 0:
                io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f1997b;
                io.sentry.A a6 = (io.sentry.A) this.f1998c;
                CountDownLatch countDownLatch = (CountDownLatch) bVar.f9934M;
                try {
                    bVar.f9933L = a6.call();
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 1:
                Context context = (Context) this.f1997b;
                Intent intent = (Intent) this.f1998c;
                O3.y v6 = O3.y.v();
                v6.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) v6.f3287Q).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (v6) {
                    try {
                        str = (String) v6.f3284H;
                        if (str == null) {
                            ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                                if (context.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                    if (str2.startsWith(".")) {
                                        v6.f3284H = context.getPackageName() + serviceInfo.name;
                                    } else {
                                        v6.f3284H = serviceInfo.name;
                                    }
                                    str = (String) v6.f3284H;
                                }
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                                str = null;
                            }
                            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            str = null;
                        }
                    } finally {
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (v6.y(context)) {
                        startService = O3.J.c(context, intent2);
                    } else {
                        startService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (startService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i6 = 404;
                    } else {
                        i6 = -1;
                    }
                } catch (IllegalStateException e5) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e5);
                    i6 = 402;
                } catch (SecurityException e6) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e6);
                    i6 = 401;
                }
                return Integer.valueOf(i6);
            case 2:
                ISerializer iSerializer = (ISerializer) this.f1997b;
                Session session = (Session) this.f1998c;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer.b(session, bufferedWriter2);
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        bufferedWriter2.close();
                        byteArrayOutputStream2.close();
                        return byteArray;
                    } finally {
                        try {
                            bufferedWriter2.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            case 3:
                ISerializer iSerializer2 = (ISerializer) this.f1997b;
                SentryBaseEvent sentryBaseEvent = (SentryBaseEvent) this.f1998c;
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter3 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream3, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer2.b(sentryBaseEvent, bufferedWriter3);
                        byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                        bufferedWriter3.close();
                        byteArrayOutputStream3.close();
                        return byteArray2;
                    } finally {
                        try {
                            bufferedWriter3.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        byteArrayOutputStream3.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            case 4:
                ISerializer iSerializer3 = (ISerializer) this.f1997b;
                UserFeedback userFeedback = (UserFeedback) this.f1998c;
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter4 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream4, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer3.b(userFeedback, bufferedWriter4);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        bufferedWriter4.close();
                        byteArrayOutputStream4.close();
                        return byteArray3;
                    } finally {
                        try {
                            bufferedWriter4.close();
                        } catch (Throwable th7) {
                            th.addSuppressed(th7);
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream4.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            case 5:
                ISerializer iSerializer4 = (ISerializer) this.f1997b;
                CheckIn checkIn = (CheckIn) this.f1998c;
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter5 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream5, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer4.b(checkIn, bufferedWriter5);
                        byte[] byteArray4 = byteArrayOutputStream5.toByteArray();
                        bufferedWriter5.close();
                        byteArrayOutputStream5.close();
                        return byteArray4;
                    } finally {
                        try {
                            bufferedWriter5.close();
                        } catch (Throwable th10) {
                            th.addSuppressed(th10);
                        }
                    }
                } catch (Throwable th11) {
                    try {
                        byteArrayOutputStream5.close();
                    } catch (Throwable th12) {
                        th11.addSuppressed(th12);
                    }
                    throw th11;
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ISerializer iSerializer5 = (ISerializer) this.f1997b;
                h1 h1Var = (h1) this.f1998c;
                ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter6 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream6, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer5.b(h1Var, bufferedWriter6);
                        byte[] byteArray5 = byteArrayOutputStream6.toByteArray();
                        bufferedWriter6.close();
                        byteArrayOutputStream6.close();
                        return byteArray5;
                    } finally {
                        try {
                            bufferedWriter6.close();
                        } catch (Throwable th13) {
                            th.addSuppressed(th13);
                        }
                    }
                } catch (Throwable th14) {
                    try {
                        byteArrayOutputStream6.close();
                    } catch (Throwable th15) {
                        th14.addSuppressed(th15);
                    }
                    throw th14;
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ISerializer iSerializer6 = (ISerializer) this.f1997b;
                io.sentry.clientreport.b bVar2 = (io.sentry.clientreport.b) this.f1998c;
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer6.b(bVar2, bufferedWriter);
                        byte[] byteArray6 = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray6;
                    } finally {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th16) {
                            th.addSuppressed(th16);
                        }
                    }
                } finally {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th17) {
                        th.addSuppressed(th17);
                    }
                }
            case 8:
                ISerializer iSerializer7 = (ISerializer) this.f1997b;
                m1 m1Var = (m1) this.f1998c;
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, W0.f8788d), RecognitionOptions.UPC_A);
                    try {
                        iSerializer7.b(m1Var, bufferedWriter);
                        byte[] byteArray7 = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray7;
                    } finally {
                    }
                } catch (Throwable th18) {
                    throw th18;
                }
            case 9:
                return io.sentry.android.core.V.c(((io.sentry.android.core.T) this.f1997b).f9000H, (SentryAndroidOptions) this.f1998c);
            case 10:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) this.f1997b;
                Bitmap bitmap = (Bitmap) this.f1998c;
                ILogger logger = screenshotEventProcessor.f8968H.getLogger();
                byte[] bArr = null;
                if (!bitmap.isRecycled()) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream7);
                            bitmap.recycle();
                            if (byteArrayOutputStream7.size() <= 0) {
                                logger.r(SentryLevel.DEBUG, "Screenshot is 0 bytes, not attaching the image.", new Object[0]);
                                byteArrayOutputStream7.close();
                            } else {
                                byte[] byteArray8 = byteArrayOutputStream7.toByteArray();
                                byteArrayOutputStream7.close();
                                bArr = byteArray8;
                            }
                        } catch (Throwable th19) {
                            try {
                                byteArrayOutputStream7.close();
                            } catch (Throwable th20) {
                                th19.addSuppressed(th20);
                            }
                            throw th19;
                        }
                    } catch (Throwable th21) {
                        logger.E(SentryLevel.ERROR, "Compressing bitmap failed.", th21);
                    }
                }
                return bArr;
            default:
                ContentResolver contentResolver = (ContentResolver) this.f1997b;
                Uri uri = (Uri) this.f1998c;
                long maxAttachmentSize = Sentry.getCurrentScopes().getOptions().getMaxAttachmentSize();
                InputStream openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream != null) {
                    return io.sentry.util.a.l(openInputStream, maxAttachmentSize);
                }
                throw new IOException("Unable to open image attachment: " + uri);
        }
    }
}
