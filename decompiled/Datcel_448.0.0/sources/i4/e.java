package i4;

import J2.B;
import O0.I;
import O0.InterfaceC0193d;
import O0.InterfaceC0194e;
import O0.J;
import U.C0294t;
import X4.C0310j;
import Z6.x;
import a3.InterfaceC0361b;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.linn.datcel.R;
import java.io.IOException;
import java.io.Serializable;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executors;
import javax.crypto.KeyAgreement;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import q2.E;
import r2.AbstractC1198l;
import z5.C1563d;

/* loaded from: classes.dex */
public class e implements K1.a, L0.k, L1.c, InterfaceC0193d, O4.j, T0.l, U.r, W0.o, Continuation, InterfaceC0361b {

    /* renamed from: b, reason: collision with root package name */
    public static e f12466b;

    /* renamed from: c, reason: collision with root package name */
    public static e f12467c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12468a;

    public /* synthetic */ e(int i9) {
        this.f12468a = i9;
    }

    public static MediaCodec k(com.google.crypto.tink.internal.r rVar) {
        L0.o oVar = (L0.o) rVar.f10776a;
        StringBuilder sb = new StringBuilder("createCodec:");
        String str = oVar.f4186a;
        sb.append(str);
        Trace.beginSection(sb.toString());
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static void l(E e9, String tag, String string) {
        kotlin.jvm.internal.k.f(tag, "tag");
        kotlin.jvm.internal.k.f(string, "string");
        n(e9, tag, string);
    }

    public static void m(E e9, String tag, String str, Object... objArr) {
        kotlin.jvm.internal.k.f(tag, "tag");
        synchronized (q2.s.f15566b) {
        }
    }

    public static void n(E e9, String tag, String string) {
        kotlin.jvm.internal.k.f(tag, "tag");
        kotlin.jvm.internal.k.f(string, "string");
        synchronized (q2.s.f15566b) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // L0.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public L0.l A(com.google.crypto.tink.internal.r rVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = k(rVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) rVar.f10779d;
            mediaCodec.configure((MediaFormat) rVar.f10777b, surface, (MediaCrypto) rVar.f10780e, (surface == null && ((L0.o) rVar.f10776a).f4193h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new A0.l(mediaCodec, (p2.b) rVar.f10781f);
        } catch (IOException e9) {
            e = e9;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        } catch (RuntimeException e10) {
            e = e10;
            if (mediaCodec != null) {
            }
            throw e;
        }
    }

    @Override // T0.l
    public long c() {
        throw new NoSuchElementException();
    }

    @Override // L1.c
    public void d(int i9, Serializable serializable) {
        String str;
        switch (i9) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            default:
                str = StringUtils.EMPTY;
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i9 == 6 || i9 == 7 || i9 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // O4.j
    public Object e(String str, Provider provider) {
        switch (this.f12468a) {
            case 14:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            case 15:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    @Override // O0.InterfaceC0193d
    public InterfaceC0194e f(int i9) {
        J j9 = new J();
        J j10 = new J();
        try {
            j9.f4816a.z(AbstractC1198l.h(0));
            int f9 = j9.f();
            boolean z8 = f9 % 2 == 0;
            j10.f4816a.z(AbstractC1198l.h(z8 ? f9 + 1 : f9 - 1));
            if (z8) {
                j9.f4817b = j10;
                return j9;
            }
            j10.f4817b = j9;
            return j10;
        } catch (IOException e9) {
            D2.e.g(j9);
            D2.e.g(j10);
            throw e9;
        }
    }

    @Override // O0.InterfaceC0193d
    public InterfaceC0193d g() {
        return new I();
    }

    @Override // w7.a
    public Object get() {
        return new Y2.n(Executors.newSingleThreadExecutor(), 0);
    }

    @Override // T0.l
    public long h() {
        throw new NoSuchElementException();
    }

    @Override // K1.a
    public CharSequence i(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return listPreference.f9166a.getString(R.string.not_set);
        }
        return null;
    }

    @Override // T0.l
    public boolean next() {
        return false;
    }

    public synchronized void o(String accessToken) {
        kotlin.jvm.internal.k.f(accessToken, "accessToken");
        synchronized (q2.s.f15566b) {
        }
        synchronized (this) {
            B.f3473d.put(accessToken, "ACCESS_TOKEN_REMOVED");
        }
    }

    @Override // L1.c
    public void r() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return (!task.isSuccessful() && (task.getException() instanceof C0310j) && ((C0310j) task.getException()).f7558a.equals("ERROR_INTERNAL_SUCCESS_SIGN_OUT")) ? Tasks.forResult(null) : task;
    }

    public /* synthetic */ e(Object obj, int i9) {
        this.f12468a = i9;
    }

    public e(View view) {
        this.f12468a = 22;
        if (Build.VERSION.SDK_INT >= 30) {
            new C0294t(view, 21);
        } else {
            new C1563d(view, 21);
        }
    }

    public e(Q6.b bVar) {
        this.f12468a = 29;
        new Z6.r(bVar, "flutter/deferredcomponent", x.f8223b, null).b(new D0.n(this, 22));
        p2.b.v().getClass();
        new HashMap();
    }

    @Override // W0.o
    public void a() {
    }

    @Override // U.r
    public void b(int i9, int i10, int i11, boolean z8) {
    }

    @Override // U.r
    public void j(int i9, int i10, int i11, int i12) {
    }
}
