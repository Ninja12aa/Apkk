package r2;

import B2.v;
import J2.N;
import J5.B;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.webkit.ClientCertRequest;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import h0.C0778b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p7.C1075M;
import q7.C1174b;
import r2.AbstractC1192f;
import r2.AbstractC1198l;
import t3.C1269b;
import u7.C1319i;
import v3.InterfaceC1391b;
import x.C1427e;

/* renamed from: r2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1192f {
    public static void a(int i9, int i10, int i11) {
        if (i9 < 0 || i10 > i11) {
            StringBuilder o8 = v.o("fromIndex: ", i9, ", toIndex: ", i10, ", size: ");
            o8.append(i11);
            throw new IndexOutOfBoundsException(o8.toString());
        }
        if (i9 > i10) {
            throw new IllegalArgumentException(U4.e.f("fromIndex: ", i9, i10, " > toIndex: "));
        }
    }

    public static InterfaceC1391b c(byte[] bArr, Parcelable.Creator creator) {
        D.g(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        InterfaceC1391b interfaceC1391b = (InterfaceC1391b) creator.createFromParcel(obtain);
        obtain.recycle();
        return interfaceC1391b;
    }

    public static final String e(String codeVerifier) {
        kotlin.jvm.internal.k.f(codeVerifier, "codeVerifier");
        h.e.m(1, "codeChallengeMethod");
        if (!k(codeVerifier)) {
            throw new q2.m("Invalid Code Verifier.");
        }
        try {
            byte[] bytes = codeVerifier.getBytes(P7.a.f5349b);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            kotlin.jvm.internal.k.e(encodeToString, "{\n      // try to genera… or Base64.NO_WRAP)\n    }");
            return encodeToString;
        } catch (Exception e9) {
            throw new q2.m(e9);
        }
    }

    public static int f(int i9, int i10, Context context) {
        Integer num;
        TypedValue x8 = D2.e.x(context, i9);
        if (x8 != null) {
            int i11 = x8.resourceId;
            num = Integer.valueOf(i11 != 0 ? context.getColor(i11) : x8.data);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i10;
    }

    public static int g(View view, int i9) {
        Context context = view.getContext();
        TypedValue A8 = D2.e.A(i9, view.getContext(), view.getClass().getCanonicalName());
        int i10 = A8.resourceId;
        return i10 != 0 ? context.getColor(i10) : A8.data;
    }

    public static SharedPreferences h(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final int i(int i9, int i10, int i11) {
        if (i11 > 0) {
            if (i9 < i10) {
                int i12 = i10 % i11;
                if (i12 < 0) {
                    i12 += i11;
                }
                int i13 = i9 % i11;
                if (i13 < 0) {
                    i13 += i11;
                }
                int i14 = (i12 - i13) % i11;
                if (i14 < 0) {
                    i14 += i11;
                }
                return i10 - i14;
            }
        } else {
            if (i11 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i9 > i10) {
                int i15 = -i11;
                int i16 = i9 % i15;
                if (i16 < 0) {
                    i16 += i15;
                }
                int i17 = i10 % i15;
                if (i17 < 0) {
                    i17 += i15;
                }
                int i18 = (i16 - i17) % i15;
                if (i18 < 0) {
                    i18 += i15;
                }
                return i18 + i10;
            }
        }
        return i10;
    }

    public static boolean j(int i9) {
        if (i9 == 0) {
            return false;
        }
        ThreadLocal threadLocal = L.a.f4118a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i9);
        int green = Color.green(i9);
        int blue = Color.blue(i9);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d4 = red / 255.0d;
        double pow = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        double d7 = green / 255.0d;
        double pow2 = d7 < 0.04045d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
        double d9 = blue / 255.0d;
        double pow3 = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d10 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d10;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d10 / 100.0d > 0.5d;
    }

    public static final boolean k(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        Pattern compile = Pattern.compile("^[-._~A-Za-z0-9]+$");
        kotlin.jvm.internal.k.e(compile, "compile(...)");
        return compile.matcher(str).matches();
    }

    public static int l(float f9, int i9, int i10) {
        return L.a.b(L.a.d(i10, Math.round(Color.alpha(i10) * f9)), i9);
    }

    public static j7.f m(Exception exc) {
        String str;
        String str2 = "An unknown error occurred";
        String str3 = "UNKNOWN";
        if (exc == null) {
            return new j7.f("UNKNOWN", "An unknown error occurred");
        }
        String str4 = "An unknown error occurred:" + exc.getMessage();
        if (exc instanceof com.google.firebase.storage.j) {
            int i9 = ((com.google.firebase.storage.j) exc).f11030a;
            if (i9 == -13040) {
                str = "canceled";
            } else if (i9 == -13031) {
                str = "invalid-checksum";
            } else if (i9 == -13030) {
                str = "retry-limit-exceeded";
            } else if (i9 == -13021) {
                str = "unauthorized";
            } else if (i9 != -13020) {
                switch (i9) {
                    case -13013:
                        str = "quota-exceeded";
                        break;
                    case -13012:
                        str = "project-not-found";
                        break;
                    case -13011:
                        str = "bucket-not-found";
                        break;
                    case -13010:
                        str = "object-not-found";
                        break;
                    default:
                        str = "unknown";
                        break;
                }
            } else {
                str = "unauthenticated";
            }
            if (i9 == -13040) {
                str2 = "User cancelled the operation.";
            } else if (i9 == -13031) {
                str2 = "File on the client does not match the checksum of the file received by the server.";
            } else if (i9 == -13030) {
                str2 = "The maximum time limit on an operation (upload, download, delete, etc.) has been exceeded.";
            } else if (i9 == -13021) {
                str2 = "User is not authorized to perform the desired action.";
            } else if (i9 != -13020) {
                switch (i9) {
                    case -13013:
                        str2 = "Quota on your Firebase Storage bucket has been exceeded.";
                        break;
                    case -13012:
                        str2 = "No project is configured for Firebase Storage.";
                        break;
                    case -13011:
                        str2 = "No bucket is configured for Firebase Storage.";
                        break;
                    case -13010:
                        str2 = "No object exists at the desired reference.";
                        break;
                }
            } else {
                str2 = "User is unauthenticated. Authenticate and try again.";
            }
            str4 = str2;
            str3 = str;
        }
        return new j7.f(str3, str4);
    }

    public static C0778b n(MappedByteBuffer mappedByteBuffer) {
        long j9;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i9 = duplicate.getShort() & 65535;
        if (i9 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i10 = 0;
        while (true) {
            if (i10 >= i9) {
                j9 = -1;
                break;
            }
            int i11 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j9 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (j9 != -1) {
            duplicate.position(duplicate.position() + ((int) (j9 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j10 = duplicate.getInt() & 4294967295L;
            for (int i12 = 0; i12 < j10; i12++) {
                int i13 = duplicate.getInt();
                long j11 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i13 || 1701669481 == i13) {
                    duplicate.position((int) (j11 + j9));
                    C0778b c0778b = new C0778b();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    c0778b.f6616d = duplicate;
                    c0778b.f6613a = position;
                    int i14 = position - duplicate.getInt(position);
                    c0778b.f6614b = i14;
                    c0778b.f6615c = ((ByteBuffer) c0778b.f6616d).getShort(i14);
                    return c0778b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009a A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:10:0x0029, B:12:0x002c, B:16:0x009a, B:23:0x003a, B:43:0x006f, B:45:0x0072, B:46:0x0084, B:49:0x007d, B:35:0x0059, B:37:0x005c, B:32:0x006b, B:26:0x0085, B:28:0x0088), top: B:3:0x0003, inners: #2, #5 }] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Exception, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized C1203q o() {
        C1203q c1203q;
        C1075M c1075m;
        Throwable th;
        C1075M c1075m2;
        String str;
        String str2;
        C1075M c1075m3;
        Context context;
        synchronized (AbstractC1192f.class) {
            Context a2 = q2.s.a();
            c1203q = null;
            try {
                try {
                    FileInputStream openFileInput = a2.openFileInput("AppEventsLogger.persistedevents");
                    kotlin.jvm.internal.k.e(openFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                    c1075m2 = new C1075M(new BufferedInputStream(openFileInput), 1);
                    try {
                        Object readObject = c1075m2.readObject();
                        kotlin.jvm.internal.k.d(readObject, "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                        C1203q c1203q2 = (C1203q) readObject;
                        N.d(c1075m2);
                        try {
                            File fileStreamPath = a2.getFileStreamPath("AppEventsLogger.persistedevents");
                            fileStreamPath.delete();
                            context = fileStreamPath;
                            c1075m3 = c1075m2;
                        } catch (Exception e9) {
                            Log.w("r2.f", "Got unexpected exception when removing events file: ", e9);
                            context = e9;
                            c1075m3 = "Got unexpected exception when removing events file: ";
                        }
                        c1203q = c1203q2;
                        a2 = context;
                        c1075m = c1075m3;
                    } catch (FileNotFoundException unused) {
                        N.d(c1075m2);
                        try {
                            a2.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                        } catch (Exception e10) {
                            e = e10;
                            str = "r2.f";
                            str2 = "Got unexpected exception when removing events file: ";
                            Log.w(str, str2, e);
                            if (c1203q == null) {
                            }
                            return c1203q;
                        }
                        if (c1203q == null) {
                        }
                        return c1203q;
                    } catch (Exception e11) {
                        e = e11;
                        Log.w("r2.f", "Got unexpected exception while reading events: ", e);
                        N.d(c1075m2);
                        try {
                            File fileStreamPath2 = a2.getFileStreamPath("AppEventsLogger.persistedevents");
                            fileStreamPath2.delete();
                            a2 = fileStreamPath2;
                            c1075m = c1075m2;
                        } catch (Exception e12) {
                            e = e12;
                            str = "r2.f";
                            str2 = "Got unexpected exception when removing events file: ";
                            Log.w(str, str2, e);
                            if (c1203q == null) {
                            }
                            return c1203q;
                        }
                        if (c1203q == null) {
                        }
                        return c1203q;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    N.d(c1075m);
                    try {
                        a2.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e13) {
                        Log.w("r2.f", "Got unexpected exception when removing events file: ", e13);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
                c1075m2 = null;
            } catch (Exception e14) {
                e = e14;
                c1075m2 = null;
            } catch (Throwable th3) {
                c1075m = null;
                th = th3;
                N.d(c1075m);
                a2.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                throw th;
            }
            if (c1203q == null) {
                c1203q = new C1203q();
            }
        }
        return c1203q;
    }

    public static final void p(C1203q c1203q) {
        ObjectOutputStream objectOutputStream;
        Context a2 = q2.s.a();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(a2.openFileOutput("AppEventsLogger.persistedevents", 0)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            objectOutputStream.writeObject(c1203q);
            N.d(objectOutputStream);
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            try {
                Log.w("r2.f", "Got unexpected exception while persisting events: ", th);
                try {
                    a2.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused) {
                }
            } finally {
                N.d(objectOutputStream2);
            }
        }
    }

    public static void q(final Context context, com.google.crypto.tink.internal.r rVar, final boolean z8) {
        Task forException;
        int i9;
        if (Build.VERSION.SDK_INT >= 29) {
            SharedPreferences h9 = h(context);
            if (h9.contains("proxy_retention") && h9.getBoolean("proxy_retention", false) == z8) {
                return;
            }
            C1269b c1269b = (C1269b) rVar.f10778c;
            if (c1269b.f16261c.i() >= 241100000) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_retention", z8);
                t3.o e9 = t3.o.e(c1269b.f16260b);
                synchronized (e9) {
                    i9 = e9.f16298b;
                    e9.f16298b = i9 + 1;
                }
                forException = e9.f(new t3.n(i9, 4, bundle, 0));
            } else {
                forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
            }
            forException.addOnSuccessListener(new L1.b(0), new OnSuccessListener() { // from class: J5.y
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    SharedPreferences.Editor edit = AbstractC1192f.h(context).edit();
                    edit.putBoolean("proxy_retention", z8);
                    edit.apply();
                }
            });
        }
    }

    public static void r(Z6.f binaryMessenger, final C1319i c1319i) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        Z6.n fVar = (c1319i == null || (kVar = c1319i.f16671a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.w
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i9) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                c1319i2.getClass();
                                clientCertRequest.cancel();
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                c1319i3.getClass();
                                clientCertRequest2.ignore();
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                c1319i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore", (Object) fVar, obj, 16);
        if (c1319i != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: u7.w
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i10) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                c1319i2.getClass();
                                clientCertRequest.cancel();
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                c1319i3.getClass();
                                clientCertRequest2.ignore();
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                c1319i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed", (Object) fVar, obj, 16);
        if (c1319i == null) {
            b11.F(null);
        } else {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: u7.w
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    switch (i11) {
                        case 0:
                            C1319i c1319i2 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                c1319i2.getClass();
                                clientCertRequest.cancel();
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1319i c1319i3 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                c1319i3.getClass();
                                clientCertRequest2.ignore();
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        default:
                            C1319i c1319i4 = c1319i;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                c1319i4.getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                    }
                }
            });
        }
    }

    public static ArrayList s(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            Object obj = jSONArray.get(i9);
            if (obj instanceof JSONArray) {
                obj = s((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = t((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static C1427e t(JSONObject jSONObject) {
        C1427e c1427e = new C1427e(0);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                obj = s((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = t((JSONObject) obj);
            } else if (obj.equals(JSONObject.NULL)) {
                obj = null;
            }
            c1427e.put(next, obj);
        }
        return c1427e;
    }

    public static M7.f u(int i9, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new M7.f(i9, i10 - 1, 1);
        }
        M7.f fVar = M7.f.f4418d;
        return M7.f.f4418d;
    }

    public static ArrayList w(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static ArrayList x(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C1174b) {
            C1174b c1174b = (C1174b) th;
            arrayList.add(c1174b.f15635a);
            arrayList.add(c1174b.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public abstract String b(byte[] bArr, int i9, int i10);

    public abstract int d(String str, byte[] bArr, int i9, int i10);

    public abstract void v(Object obj, Object obj2);
}
