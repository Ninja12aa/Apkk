package io.sentry.util;

import O2.AbstractC0384x0;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.crypto.tink.shaded.protobuf.D;
import d2.InterfaceC0907b;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.LinkedHashSet;
import java.util.concurrent.Executors;
import t1.InterfaceC1698d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class g implements E4.c, I0.a, U3.p, InterfaceC0907b, w3.c, m.m, D, r3.k, InterfaceC1698d {

    /* renamed from: H, reason: collision with root package name */
    public static g f10400H;

    /* renamed from: L, reason: collision with root package name */
    public static g f10401L;

    public static boolean i(String str, ILogger iLogger) {
        if (o(iLogger, str, false) == null) {
            return false;
        }
        return true;
    }

    public static boolean k(String str, SentryOptions sentryOptions) {
        ILogger iLogger;
        if (sentryOptions != null) {
            iLogger = sentryOptions.getLogger();
        } else {
            iLogger = null;
        }
        return i(str, iLogger);
    }

    public static Class o(ILogger iLogger, String str, boolean z3) {
        try {
            return Class.forName(str, z3, g.class.getClassLoader());
        } catch (ClassNotFoundException unused) {
            if (iLogger != null) {
                iLogger.r(SentryLevel.INFO, "Class not available: ".concat(str), new Object[0]);
                return null;
            }
            return null;
        } catch (UnsatisfiedLinkError e5) {
            if (iLogger != null) {
                iLogger.E(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) ".concat(str), e5);
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (iLogger != null) {
                iLogger.E(SentryLevel.ERROR, "Failed to initialize ".concat(str), th);
                return null;
            }
            return null;
        }
    }

    public static void p(E4.d dVar, StringBuilder sb) {
        int charAt = (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + sb.charAt(2) + 1;
        dVar.f909c.append(new String(new char[]{(char) (charAt / RecognitionOptions.QR_CODE), (char) (charAt % RecognitionOptions.QR_CODE)}));
        sb.delete(0, 3);
    }

    @Override // t1.InterfaceC1698d
    public String a() {
        return "refresh_access_token";
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return KeyPairGenerator.getInstance(str);
        }
        return KeyPairGenerator.getInstance(str, provider);
    }

    public int d(char c6, StringBuilder sb) {
        if (c6 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c6 >= '0' && c6 <= '9') {
            sb.append((char) (c6 - ','));
            return 1;
        }
        if (c6 >= 'A' && c6 <= 'Z') {
            sb.append((char) (c6 - '3'));
            return 1;
        }
        if (c6 < ' ') {
            sb.append((char) 0);
            sb.append(c6);
            return 2;
        }
        if (c6 >= '!' && c6 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c6 - '!'));
            return 2;
        }
        if (c6 >= ':' && c6 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c6 - '+'));
            return 2;
        }
        if (c6 >= '[' && c6 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c6 - 'E'));
            return 2;
        }
        if (c6 >= '`' && c6 <= 127) {
            sb.append((char) 2);
            sb.append((char) (c6 - '`'));
            return 2;
        }
        sb.append("\u0001\u001e");
        return d((char) (c6 - 128), sb) + 2;
    }

    public int e() {
        return 1;
    }

    public Signature[] f(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // t1.InterfaceC1698d
    public String g() {
        return "ig_refresh_token";
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new J.f(Executors.newSingleThreadExecutor());
    }

    public void h(E4.d dVar, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int length3 = dVar.f909c.length() + length;
        dVar.c(length3);
        int i6 = dVar.f912f.f920b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                p(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
        } else if (i6 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                p(dVar, sb);
            }
            if (dVar.b()) {
                dVar.d((char) 254);
            }
            dVar.f910d--;
        } else if (length2 == 0) {
            while (sb.length() >= 3) {
                p(dVar, sb);
            }
            if (i6 > 0 || dVar.b()) {
                dVar.d((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        dVar.f911e = 0;
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        return new o4.g();
    }

    @Override // E4.c
    public void l(E4.d dVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!dVar.b()) {
                break;
            }
            char a6 = dVar.a();
            dVar.f910d++;
            int d6 = d(a6, sb);
            int length = dVar.f909c.length() + ((sb.length() / 3) << 1);
            dVar.c(length);
            int i6 = dVar.f912f.f920b - length;
            if (!dVar.b()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (i6 < 2 || i6 > 2)) {
                    int length2 = sb.length();
                    sb.delete(length2 - d6, length2);
                    dVar.f910d--;
                    d6 = d(dVar.a(), sb2);
                    dVar.f912f = null;
                }
                while (sb.length() % 3 == 1 && ((d6 <= 3 && i6 != 1) || d6 > 3)) {
                    int length3 = sb.length();
                    sb.delete(length3 - d6, length3);
                    dVar.f910d--;
                    d6 = d(dVar.a(), sb2);
                    dVar.f912f = null;
                }
            } else if (sb.length() % 3 == 0 && AbstractC0384x0.f(dVar.f907a, dVar.f910d, e()) != e()) {
                dVar.f911e = 0;
                break;
            }
        }
        h(dVar, sb);
    }

    @Override // I0.a
    public CharSequence m(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return editTextPreference.f6078H.getString(R.string.not_set);
    }

    @Override // U3.p
    public Object n() {
        return new LinkedHashSet();
    }

    @Override // m.m
    public boolean y(m.h hVar) {
        return false;
    }

    @Override // m.m
    public void b(m.h hVar, boolean z3) {
    }
}
