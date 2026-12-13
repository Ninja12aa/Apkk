package P7;

import D4.B;
import J2.N;
import J5.A;
import J5.z;
import U.L;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.c0;
import com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.linn.datcel.R;
import i7.C0823f;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.net.URL;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.r;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import p7.C1073K;
import q2.C1161f;
import q2.C1164i;
import q2.s;
import s0.C1227b;
import v0.AbstractC1341D;
import x.C1425c;
import x.C1427e;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class i {
    public static void a(SpannableStringBuilder spannableStringBuilder, Object obj, int i9, int i10) {
        for (Object obj2 : spannableStringBuilder.getSpans(i9, i10, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i9 && spannableStringBuilder.getSpanEnd(obj2) == i10 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i9, i10, 33);
    }

    public static void b(StringBuilder sb, Object obj, I7.l lVar) {
        if (lVar != null) {
            sb.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static byte d(long j9) {
        u2.i.i((j9 >> 8) == 0, "out of range: %s", j9);
        return (byte) j9;
    }

    public static ImageView.ScaleType e(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 5 ? i9 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static Z4.a f(String str, String str2) {
        L5.a aVar = new L5.a(str, str2);
        D6.i b9 = Z4.a.b(L5.a.class);
        b9.f1554b = 1;
        b9.f1556d = new D0.d(aVar);
        return b9.e();
    }

    public static String g(AbstractC0593i abstractC0593i) {
        StringBuilder sb = new StringBuilder(abstractC0593i.size());
        for (int i9 = 0; i9 < abstractC0593i.size(); i9++) {
            byte i10 = abstractC0593i.i(i9);
            if (i10 == 34) {
                sb.append("\\\"");
            } else if (i10 == 39) {
                sb.append("\\'");
            } else if (i10 != 92) {
                switch (i10) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (i10 < 32 || i10 > 126) {
                            sb.append('\\');
                            sb.append((char) (((i10 >>> 6) & 3) + 48));
                            sb.append((char) (((i10 >>> 3) & 7) + 48));
                            sb.append((char) ((i10 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) i10);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static Z4.a h(String str, B b9) {
        D6.i b10 = Z4.a.b(L5.a.class);
        b10.f1554b = 1;
        b10.d(Z4.h.b(Context.class));
        b10.f1556d = new D0.b(4, str, b9);
        return b10.e();
    }

    public static String i(Context context, int i9) {
        if (context == null) {
            return StringUtils.EMPTY;
        }
        if (i9 == 1) {
            return context.getString(R.string.fingerprint_error_hw_not_available);
        }
        if (i9 != 7) {
            switch (i9) {
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    break;
                case 10:
                    return context.getString(R.string.fingerprint_error_user_canceled);
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    return context.getString(R.string.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(R.string.fingerprint_error_hw_not_present);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i9);
                    return context.getString(R.string.default_error_msg);
            }
        }
        return context.getString(R.string.fingerprint_error_lockout);
    }

    public static final PublicKey j(String str) {
        byte[] decode = Base64.decode(p.C(p.C(p.C(str, "\n", StringUtils.EMPTY), "-----BEGIN PUBLIC KEY-----", StringUtils.EMPTY), "-----END PUBLIC KEY-----", StringUtils.EMPTY), 0);
        kotlin.jvm.internal.k.e(decode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode));
        kotlin.jvm.internal.k.e(generatePublic, "kf.generatePublic(x509publicKey)");
        return generatePublic;
    }

    public static final String k(String kid) {
        kotlin.jvm.internal.k.f(kid, "kid");
        URL url = new URL("https", "www." + s.f15579q, "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        r rVar = new r();
        s.c().execute(new Q2.a(url, rVar, kid, reentrantLock, newCondition, 0));
        reentrantLock.lock();
        try {
            newCondition.await(5000L, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            return (String) rVar.f13730a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static A l(Map map) {
        Object obj = map.get("message");
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get("to");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        Bundle bundle = new Bundle();
        C1427e c1427e = new C1427e(0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Invalid to: ".concat(str));
        }
        bundle.putString("google.to", str);
        String str2 = (String) map2.get("collapseKey");
        String str3 = (String) map2.get("messageId");
        String str4 = (String) map2.get("messageType");
        Integer num = (Integer) map2.get("ttl");
        Map map3 = (Map) map2.get("data");
        if (str2 != null) {
            bundle.putString("collapse_key", str2);
        }
        if (str4 != null) {
            bundle.putString("message_type", str4);
        }
        if (str3 != null) {
            bundle.putString("google.message_id", str3);
        }
        if (num != null) {
            bundle.putString("google.ttl", String.valueOf(num.intValue()));
        }
        if (map3 != null) {
            c1427e.clear();
            c1427e.putAll(map3);
        }
        Bundle bundle2 = new Bundle();
        Iterator it = ((c0) c1427e.entrySet()).iterator();
        while (true) {
            C1425c c1425c = (C1425c) it;
            if (!c1425c.hasNext()) {
                bundle2.putAll(bundle);
                bundle.remove("from");
                return new A(bundle2);
            }
            c1425c.next();
            C1425c c1425c2 = c1425c;
            bundle2.putString((String) c1425c2.getKey(), (String) c1425c2.getValue());
        }
    }

    public static int m(int i9) {
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 4) {
            return 2;
        }
        if (i9 == 8) {
            return 3;
        }
        if (i9 == 16) {
            return 4;
        }
        if (i9 == 32) {
            return 5;
        }
        if (i9 == 64) {
            return 6;
        }
        if (i9 == 128) {
            return 7;
        }
        if (i9 == 256) {
            return 8;
        }
        if (i9 == 512) {
            return 9;
        }
        throw new IllegalArgumentException(h.e.i(i9, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static int n(String str) {
        int i9;
        char c3;
        if (str == null) {
            return -1;
        }
        String n2 = AbstractC1341D.n(str);
        n2.getClass();
        switch (n2.hashCode()) {
            case -2123537834:
                i9 = 20;
                if (n2.equals("audio/eac3-joc")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case -1662384011:
                i9 = 20;
                if (n2.equals("video/mp2p")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -1662384007:
                i9 = 20;
                if (n2.equals("video/mp2t")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -1662095187:
                i9 = 20;
                if (n2.equals("video/webm")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case -1606874997:
                i9 = 20;
                if (n2.equals("audio/amr-wb")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case -1487656890:
                i9 = 20;
                if (n2.equals("image/avif")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case -1487464693:
                i9 = 20;
                if (n2.equals("image/heic")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case -1487464690:
                i9 = 20;
                if (n2.equals("image/heif")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case -1487394660:
                i9 = 20;
                if (n2.equals("image/jpeg")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case -1487018032:
                i9 = 20;
                if (n2.equals("image/webp")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case -1248337486:
                i9 = 20;
                if (n2.equals("application/mp4")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case -1079884372:
                i9 = 20;
                if (n2.equals("video/x-msvideo")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case -1004728940:
                i9 = 20;
                if (n2.equals("text/vtt")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case -879272239:
                i9 = 20;
                if (n2.equals("image/bmp")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            case -879258763:
                i9 = 20;
                if (n2.equals("image/png")) {
                    c3 = 14;
                    break;
                }
                c3 = 65535;
                break;
            case -387023398:
                i9 = 20;
                if (n2.equals("audio/x-matroska")) {
                    c3 = 15;
                    break;
                }
                c3 = 65535;
                break;
            case -43467528:
                i9 = 20;
                if (n2.equals("application/webm")) {
                    c3 = 16;
                    break;
                }
                c3 = 65535;
                break;
            case 13915911:
                i9 = 20;
                if (n2.equals("video/x-flv")) {
                    c3 = 17;
                    break;
                }
                c3 = 65535;
                break;
            case 187078296:
                i9 = 20;
                if (n2.equals("audio/ac3")) {
                    c3 = 18;
                    break;
                }
                c3 = 65535;
                break;
            case 187078297:
                i9 = 20;
                if (n2.equals("audio/ac4")) {
                    c3 = 19;
                    break;
                }
                c3 = 65535;
                break;
            case 187078669:
                i9 = 20;
                if (n2.equals("audio/amr")) {
                    c3 = 20;
                    break;
                }
                c3 = 65535;
                break;
            case 187090232:
                i9 = 20;
                if (n2.equals("audio/mp4")) {
                    c3 = 21;
                    break;
                }
                c3 = 65535;
                break;
            case 187091926:
                i9 = 20;
                if (n2.equals("audio/ogg")) {
                    c3 = 22;
                    break;
                }
                c3 = 65535;
                break;
            case 187099443:
                i9 = 20;
                if (n2.equals("audio/wav")) {
                    c3 = 23;
                    break;
                }
                c3 = 65535;
                break;
            case 1331848029:
                i9 = 20;
                if (n2.equals("video/mp4")) {
                    c3 = 24;
                    break;
                }
                c3 = 65535;
                break;
            case 1503095341:
                i9 = 20;
                if (n2.equals("audio/3gpp")) {
                    c3 = 25;
                    break;
                }
                c3 = 65535;
                break;
            case 1504578661:
                i9 = 20;
                if (n2.equals("audio/eac3")) {
                    c3 = 26;
                    break;
                }
                c3 = 65535;
                break;
            case 1504619009:
                i9 = 20;
                if (n2.equals("audio/flac")) {
                    c3 = 27;
                    break;
                }
                c3 = 65535;
                break;
            case 1504824762:
                i9 = 20;
                if (n2.equals("audio/midi")) {
                    c3 = 28;
                    break;
                }
                c3 = 65535;
                break;
            case 1504831518:
                i9 = 20;
                if (n2.equals("audio/mpeg")) {
                    c3 = 29;
                    break;
                }
                c3 = 65535;
                break;
            case 1505118770:
                i9 = 20;
                if (n2.equals("audio/webm")) {
                    c3 = 30;
                    break;
                }
                c3 = 65535;
                break;
            case 2039520277:
                i9 = 20;
                if (n2.equals("video/x-matroska")) {
                    c3 = 31;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                i9 = 20;
                break;
        }
        switch (c3) {
        }
        return -1;
    }

    public static int o(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static boolean p(Camera camera) {
        List<String> supportedFlashModes;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getFlashMode() != null && (supportedFlashModes = parameters.getSupportedFlashModes()) != null && !supportedFlashModes.isEmpty() && (supportedFlashModes.size() != 1 || !supportedFlashModes.get(0).equals("off"))) {
                return true;
            }
        }
        return false;
    }

    public static Typeface q(Configuration configuration, Typeface typeface) {
        int i9;
        int i10;
        int weight;
        int i11;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i9 = configuration.fontWeightAdjustment;
        if (i9 == Integer.MAX_VALUE) {
            return null;
        }
        i10 = configuration.fontWeightAdjustment;
        if (i10 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i11 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, D3.c.m(i11 + weight, 1, PipesIterator.DEFAULT_QUEUE_SIZE), typeface.isItalic());
        return create;
    }

    public static void r(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        mutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    public static void s(P6.b bVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", P6.b.class).invoke(null, bVar);
        } catch (Exception e9) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + bVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e9);
        }
    }

    public static HashMap t(A a2) {
        int parseInt;
        long parseLong;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (a2.f3825a.getString("collapse_key") != null) {
            hashMap.put("collapseKey", a2.f3825a.getString("collapse_key"));
        }
        if (a2.f3825a.getString("from") != null) {
            hashMap.put("from", a2.f3825a.getString("from"));
        }
        if (a2.f3825a.getString("google.to") != null) {
            hashMap.put("to", a2.f3825a.getString("google.to"));
        }
        if (a2.i() != null) {
            hashMap.put("messageId", a2.i());
        }
        if (a2.f3825a.getString("message_type") != null) {
            hashMap.put("messageType", a2.f3825a.getString("message_type"));
        }
        if (!((C1432j) a2.h()).isEmpty()) {
            for (Map.Entry entry : ((C1427e) a2.h()).entrySet()) {
                hashMap2.put((String) entry.getKey(), entry.getValue());
            }
        }
        hashMap.put("data", hashMap2);
        Bundle bundle = a2.f3825a;
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            parseInt = ((Integer) obj).intValue();
        } else {
            if (obj instanceof String) {
                try {
                    parseInt = Integer.parseInt((String) obj);
                } catch (NumberFormatException unused) {
                    Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                }
            }
            parseInt = 0;
        }
        hashMap.put("ttl", Integer.valueOf(parseInt));
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            parseLong = ((Long) obj2).longValue();
        } else {
            if (obj2 instanceof String) {
                try {
                    parseLong = Long.parseLong((String) obj2);
                } catch (NumberFormatException unused2) {
                    Log.w("FirebaseMessaging", "Invalid sent time: " + obj2);
                }
            }
            parseLong = 0;
        }
        hashMap.put("sentTime", Long.valueOf(parseLong));
        if (a2.j() != null) {
            z j9 = a2.j();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            String str = j9.f3965a;
            if (str != null) {
                hashMap3.put("title", str);
            }
            String str2 = j9.f3966b;
            if (str2 != null) {
                hashMap3.put("titleLocKey", str2);
            }
            String[] strArr = j9.f3967c;
            if (strArr != null) {
                hashMap3.put("titleLocArgs", Arrays.asList(strArr));
            }
            String str3 = j9.f3968d;
            if (str3 != null) {
                hashMap3.put("body", str3);
            }
            String str4 = j9.f3969e;
            if (str4 != null) {
                hashMap3.put("bodyLocKey", str4);
            }
            String[] strArr2 = j9.f3970f;
            if (strArr2 != null) {
                hashMap3.put("bodyLocArgs", Arrays.asList(strArr2));
            }
            String str5 = j9.m;
            if (str5 != null) {
                hashMap4.put("channelId", str5);
            }
            String str6 = j9.l;
            if (str6 != null) {
                hashMap4.put("clickAction", str6);
            }
            String str7 = j9.f3975k;
            if (str7 != null) {
                hashMap4.put("color", str7);
            }
            String str8 = j9.f3971g;
            if (str8 != null) {
                hashMap4.put("smallIcon", str8);
            }
            String str9 = j9.f3972h;
            if ((str9 != null ? Uri.parse(str9) : null) != null) {
                hashMap4.put("imageUrl", (str9 != null ? Uri.parse(str9) : null).toString());
            }
            Uri uri = j9.f3976n;
            if (uri != null) {
                hashMap4.put("link", uri.toString());
            }
            Integer num = j9.f3980r;
            if (num != null) {
                hashMap4.put("count", num);
            }
            Integer num2 = j9.f3978p;
            if (num2 != null) {
                hashMap4.put(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, num2);
            }
            String str10 = j9.f3973i;
            if (str10 != null) {
                hashMap4.put("sound", str10);
            }
            String str11 = j9.f3977o;
            if (str11 != null) {
                hashMap4.put("ticker", str11);
            }
            Integer num3 = j9.f3979q;
            if (num3 != null) {
                hashMap4.put("visibility", num3);
            }
            String str12 = j9.f3974j;
            if (str12 != null) {
                hashMap4.put("tag", str12);
            }
            hashMap3.put("android", hashMap4);
            hashMap.put("notification", hashMap3);
        }
        return hashMap;
    }

    public static void u(C1161f c1161f) {
        C1073K c1073k = C1164i.f15542d;
        C1164i c1164i = C1164i.f15543e;
        if (c1164i == null) {
            synchronized (c1073k) {
                c1164i = C1164i.f15543e;
                if (c1164i == null) {
                    C1227b a2 = C1227b.a(s.a());
                    kotlin.jvm.internal.k.e(a2, "getInstance(applicationContext)");
                    SharedPreferences sharedPreferences = s.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                    kotlin.jvm.internal.k.e(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
                    C0823f c0823f = new C0823f();
                    c0823f.f12621a = sharedPreferences;
                    C1164i c1164i2 = new C1164i(a2, c0823f);
                    C1164i.f15543e = c1164i2;
                    c1164i = c1164i2;
                }
            }
        }
        C1161f c1161f2 = (C1161f) c1164i.f15548c;
        c1164i.f15548c = c1161f;
        C0823f c0823f2 = (C0823f) c1164i.f15547b;
        if (c1161f != null) {
            try {
                c0823f2.f12621a.edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", c1161f.a().toString()).apply();
            } catch (JSONException unused) {
            }
        } else {
            c0823f2.f12621a.edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
            N.c(s.a());
        }
        if (c1161f2 == null ? c1161f == null : c1161f2.equals(c1161f)) {
            return;
        }
        Intent intent = new Intent(s.a(), (Class<?>) AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_AUTHENTICATION_TOKEN", c1161f2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_AUTHENTICATION_TOKEN", c1161f);
        c1164i.f15546a.c(intent);
    }

    public static void v(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = L.f6624a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z8 = onLongClickListener != null;
        boolean z9 = hasOnClickListeners || z8;
        checkableImageButton.setFocusable(z9);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z8);
        checkableImageButton.setImportantForAccessibility(z9 ? 1 : 2);
    }

    public static void w(Activity activity) {
        View n2;
        int hashCode = activity.hashCode();
        HashMap hashMap = H2.e.f2832d;
        HashMap hashMap2 = null;
        if (!O2.a.b(H2.e.class)) {
            try {
                hashMap2 = H2.e.f2832d;
            } catch (Throwable th) {
                O2.a.a(th, H2.e.class);
            }
        }
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap2.get(valueOf);
        if (obj == null) {
            obj = new H2.e(activity);
            hashMap2.put(valueOf, obj);
        }
        H2.e eVar = (H2.e) obj;
        if (O2.a.b(H2.e.class)) {
            return;
        }
        try {
            if (O2.a.b(eVar)) {
                return;
            }
            try {
                if (!eVar.f2835c.getAndSet(true) && (n2 = D2.e.n((Activity) eVar.f2833a.get())) != null) {
                    ViewTreeObserver viewTreeObserver = n2.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(eVar);
                        eVar.a();
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, eVar);
            }
        } catch (Throwable th3) {
            O2.a.a(th3, H2.e.class);
        }
    }

    public static void x(Activity activity) {
        View n2;
        int hashCode = activity.hashCode();
        HashMap hashMap = H2.e.f2832d;
        HashMap hashMap2 = null;
        if (!O2.a.b(H2.e.class)) {
            try {
                hashMap2 = H2.e.f2832d;
            } catch (Throwable th) {
                O2.a.a(th, H2.e.class);
            }
        }
        H2.e eVar = (H2.e) hashMap2.remove(Integer.valueOf(hashCode));
        if (eVar == null || O2.a.b(H2.e.class)) {
            return;
        }
        try {
            if (O2.a.b(eVar)) {
                return;
            }
            try {
                if (eVar.f2835c.getAndSet(false) && (n2 = D2.e.n((Activity) eVar.f2833a.get())) != null) {
                    ViewTreeObserver viewTreeObserver = n2.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(eVar);
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, eVar);
            }
        } catch (Throwable th3) {
            O2.a.a(th3, H2.e.class);
        }
    }

    public static final boolean y(PublicKey publicKey, String data, String signature) {
        kotlin.jvm.internal.k.f(data, "data");
        kotlin.jvm.internal.k.f(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(a.f5348a);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] decode = Base64.decode(signature, 8);
            kotlin.jvm.internal.k.e(decode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(decode);
        } catch (Exception unused) {
            return false;
        }
    }
}
