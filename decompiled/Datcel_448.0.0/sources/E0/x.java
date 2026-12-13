package E0;

import E0.x;
import J2.N;
import J3.C0121y;
import N1.I;
import N1.J;
import N1.h0;
import O6.ComponentCallbacks2C0210k;
import O6.L;
import O6.M;
import P6.g;
import U.InterfaceC0280e;
import U.InterfaceC0289n;
import U.m0;
import U.q0;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0316p;
import Y4.C0329g;
import a7.C0363a;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.ContentInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import c7.C0541a;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.fido.zzp;
import com.google.android.gms.internal.fido.zzs;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import f2.AbstractC0721b;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.MissingFormatArgumentException;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import v0.C1342E;

/* loaded from: classes.dex */
public class x implements InterfaceC0289n, InterfaceC0559s, h0, O4.h, L, Z6.d, W0.p, InterfaceC0280e, U3.a, Continuation, Z6.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2011a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2012b;

    public /* synthetic */ x(I3.a aVar, C0121y c0121y) {
        this.f2011a = 3;
        this.f2012b = c0121y;
    }

    public static boolean B(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x018c A[Catch: JSONException -> 0x002c, TryCatch #10 {JSONException -> 0x002c, blocks: (B:5:0x0013, B:6:0x001c, B:11:0x00d1, B:14:0x00d9, B:16:0x010d, B:19:0x0133, B:21:0x0126, B:24:0x012d, B:25:0x0145, B:27:0x016e, B:37:0x0172, B:30:0x0182, B:32:0x018c, B:34:0x019c, B:39:0x0177, B:40:0x01a4, B:42:0x01b3, B:44:0x01c7, B:47:0x01d2, B:48:0x01d7, B:50:0x0207, B:52:0x021a, B:80:0x031f, B:55:0x033f, B:57:0x034f, B:58:0x0362, B:61:0x035f, B:91:0x01fb, B:124:0x0278, B:98:0x029c, B:77:0x02e8, B:105:0x0314, B:84:0x0334, B:63:0x036a, B:126:0x0021, B:129:0x002f, B:132:0x003a, B:135:0x0046, B:138:0x0052, B:141:0x005d, B:144:0x0069, B:147:0x0073, B:150:0x007d, B:153:0x0087, B:156:0x0091, B:159:0x009b, B:162:0x00a6, B:165:0x00b1, B:168:0x00bc, B:66:0x02a8, B:68:0x02b2, B:69:0x02b5, B:71:0x02cd, B:72:0x02df, B:75:0x02d6), top: B:4:0x0013, inners: #0, #1, #7, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019c A[Catch: JSONException -> 0x002c, TryCatch #10 {JSONException -> 0x002c, blocks: (B:5:0x0013, B:6:0x001c, B:11:0x00d1, B:14:0x00d9, B:16:0x010d, B:19:0x0133, B:21:0x0126, B:24:0x012d, B:25:0x0145, B:27:0x016e, B:37:0x0172, B:30:0x0182, B:32:0x018c, B:34:0x019c, B:39:0x0177, B:40:0x01a4, B:42:0x01b3, B:44:0x01c7, B:47:0x01d2, B:48:0x01d7, B:50:0x0207, B:52:0x021a, B:80:0x031f, B:55:0x033f, B:57:0x034f, B:58:0x0362, B:61:0x035f, B:91:0x01fb, B:124:0x0278, B:98:0x029c, B:77:0x02e8, B:105:0x0314, B:84:0x0334, B:63:0x036a, B:126:0x0021, B:129:0x002f, B:132:0x003a, B:135:0x0046, B:138:0x0052, B:141:0x005d, B:144:0x0069, B:147:0x0073, B:150:0x007d, B:153:0x0087, B:156:0x0091, B:159:0x009b, B:162:0x00a6, B:165:0x00b1, B:168:0x00bc, B:66:0x02a8, B:68:0x02b2, B:69:0x02b5, B:71:0x02cd, B:72:0x02df, B:75:0x02d6), top: B:4:0x0013, inners: #0, #1, #7, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C(Z6.o oVar, Z6.q qVar) {
        char c3;
        int i9;
        Y6.a a2;
        CharSequence g2;
        ClipDescription primaryClipDescription;
        R2.C c9 = (R2.C) this.f2012b;
        if (((io.flutter.plugin.platform.m) c9.f5718c) == null) {
            return;
        }
        String str = oVar.f8214a;
        try {
            boolean z8 = false;
            switch (str.hashCode()) {
                case -1501580720:
                    if (str.equals("SystemNavigator.setFrameworkHandlesBack")) {
                        c3 = '\t';
                        break;
                    }
                    c3 = 65535;
                    break;
                case -931781241:
                    if (str.equals("Share.invoke")) {
                        c3 = 14;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -766342101:
                    if (str.equals("SystemNavigator.pop")) {
                        c3 = '\n';
                        break;
                    }
                    c3 = 65535;
                    break;
                case -720677196:
                    if (str.equals("Clipboard.setData")) {
                        c3 = '\f';
                        break;
                    }
                    c3 = 65535;
                    break;
                case -577225884:
                    if (str.equals("SystemChrome.setSystemUIChangeListener")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -548468504:
                    if (str.equals("SystemChrome.setApplicationSwitcherDescription")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -247230243:
                    if (str.equals("HapticFeedback.vibrate")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -215273374:
                    if (str.equals("SystemSound.play")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 241845679:
                    if (str.equals("SystemChrome.restoreSystemUIOverlays")) {
                        c3 = 7;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 875995648:
                    if (str.equals("Clipboard.hasStrings")) {
                        c3 = '\r';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1128339786:
                    if (str.equals("SystemChrome.setEnabledSystemUIMode")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1390477857:
                    if (str.equals("SystemChrome.setSystemUIOverlayStyle")) {
                        c3 = '\b';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1514180520:
                    if (str.equals("Clipboard.getData")) {
                        c3 = 11;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1674312266:
                    if (str.equals("SystemChrome.setEnabledSystemUIOverlays")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2119655719:
                    if (str.equals("SystemChrome.setPreferredOrientations")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            Object obj = oVar.f8215b;
            switch (c3) {
                case 0:
                    try {
                        int c10 = U4.e.c((String) obj);
                        H1.E e9 = (H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b;
                        if (c10 == 1) {
                            ((AbstractActivityC0918A) e9.f2520c).getWindow().getDecorView().playSoundEffect(0);
                        } else {
                            e9.getClass();
                        }
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException e10) {
                        ((Y6.i) qVar).a(null, "error", e10.getMessage());
                        return;
                    }
                case 1:
                    try {
                        ((io.flutter.plugin.platform.m) c9.f5718c).k(U4.e.b((String) obj));
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException e11) {
                        ((Y6.i) qVar).a(null, "error", e11.getMessage());
                        return;
                    }
                case 2:
                    try {
                        ((AbstractActivityC0918A) ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).f2520c).setRequestedOrientation(R2.C.b(c9, (JSONArray) obj));
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e12) {
                        ((Y6.i) qVar).a(null, "error", e12.getMessage());
                        return;
                    }
                case 3:
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        int i10 = jSONObject.getInt("primaryColor");
                        if (i10 != 0) {
                            i10 |= -16777216;
                        }
                        String string = jSONObject.getString("label");
                        io.flutter.plugin.platform.m mVar = (io.flutter.plugin.platform.m) c9.f5718c;
                        int i11 = Build.VERSION.SDK_INT;
                        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((H1.E) mVar.f12802b).f2520c;
                        if (i11 < 28) {
                            abstractActivityC0918A.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i10));
                        } else {
                            abstractActivityC0918A.setTaskDescription(AbstractC0721b.c(i10, string));
                        }
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (JSONException e13) {
                        ((Y6.i) qVar).a(null, "error", e13.getMessage());
                        return;
                    }
                case 4:
                    try {
                        ((io.flutter.plugin.platform.m) c9.f5718c).i(R2.C.c(c9, (JSONArray) obj));
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e14) {
                        ((Y6.i) qVar).a(null, "error", e14.getMessage());
                        return;
                    }
                case 5:
                    try {
                        int d4 = R2.C.d(c9, (String) obj);
                        H1.E e15 = (H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b;
                        e15.getClass();
                        if (d4 == 1) {
                            i9 = 1798;
                        } else if (d4 == 2) {
                            i9 = 3846;
                        } else {
                            if (d4 != 3) {
                                if (d4 == 4 && Build.VERSION.SDK_INT >= 29) {
                                    i9 = 1792;
                                }
                                ((Y6.i) qVar).c(null);
                                return;
                            }
                            i9 = 5894;
                        }
                        e15.f2519b = i9;
                        e15.n();
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e16) {
                        ((Y6.i) qVar).a(null, "error", e16.getMessage());
                        return;
                    }
                case 6:
                    H1.E e17 = (H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b;
                    View decorView = ((AbstractActivityC0918A) e17.f2520c).getWindow().getDecorView();
                    decorView.setOnSystemUiVisibilityChangeListener(new io.flutter.plugin.platform.e(e17, decorView));
                    ((Y6.i) qVar).c(null);
                    return;
                case 7:
                    ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).n();
                    ((Y6.i) qVar).c(null);
                    return;
                case '\b':
                    try {
                        ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).m(R2.C.e(c9, (JSONObject) obj));
                        ((Y6.i) qVar).c(null);
                        return;
                    } catch (NoSuchFieldException | JSONException e18) {
                        ((Y6.i) qVar).a(null, "error", e18.getMessage());
                        return;
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    boolean booleanValue = ((Boolean) obj).booleanValue();
                    ComponentCallbacks2C0210k componentCallbacks2C0210k = (ComponentCallbacks2C0210k) ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).f2522e;
                    if (componentCallbacks2C0210k != null && componentCallbacks2C0210k.f13999f.getBoolean("should_automatically_handle_on_back_pressed", false)) {
                        componentCallbacks2C0210k.f5115n0.c(booleanValue);
                    }
                    ((Y6.i) qVar).c(null);
                    return;
                case '\n':
                    ((io.flutter.plugin.platform.m) c9.f5718c).h();
                    ((Y6.i) qVar).c(null);
                    return;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    String str2 = (String) obj;
                    if (str2 != null) {
                        try {
                            a2 = Y6.a.a(str2);
                        } catch (NoSuchFieldException unused) {
                            ((Y6.i) qVar).a(null, "error", "No such clipboard content format: ".concat(str2));
                        }
                        g2 = ((io.flutter.plugin.platform.m) c9.f5718c).g(a2);
                        if (g2 != null) {
                            ((Y6.i) qVar).c(null);
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("text", g2);
                        ((Y6.i) qVar).c(jSONObject2);
                        return;
                    }
                    a2 = null;
                    g2 = ((io.flutter.plugin.platform.m) c9.f5718c).g(a2);
                    if (g2 != null) {
                    }
                case '\f':
                    ((ClipboardManager) ((AbstractActivityC0918A) ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).f2520c).getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj).getString("text")));
                    ((Y6.i) qVar).c(null);
                    return;
                case '\r':
                    ClipboardManager clipboardManager = (ClipboardManager) ((AbstractActivityC0918A) ((H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).f2520c).getSystemService("clipboard");
                    if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                        z8 = primaryClipDescription.hasMimeType("text/*");
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, z8);
                    ((Y6.i) qVar).c(jSONObject3);
                    return;
                case 14:
                    H1.E e19 = (H1.E) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b;
                    e19.getClass();
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.setType(MimeTypes.PLAIN_TEXT);
                    intent.putExtra("android.intent.extra.TEXT", (String) obj);
                    ((AbstractActivityC0918A) e19.f2520c).startActivity(Intent.createChooser(intent, null));
                    ((Y6.i) qVar).c(null);
                    return;
                default:
                    ((Y6.i) qVar).b();
                    return;
            }
        } catch (JSONException e20) {
            ((Y6.i) qVar).a(null, "error", "JSON error: " + e20.getMessage());
        }
        ((Y6.i) qVar).a(null, "error", "JSON error: " + e20.getMessage());
    }

    public static String G(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public long[] A() {
        JSONArray q4 = q("gcm.n.vibrate_timings");
        if (q4 == null) {
            return null;
        }
        try {
            if (q4.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = q4.length();
            long[] jArr = new long[length];
            for (int i9 = 0; i9 < length; i9++) {
                jArr[i9] = q4.optLong(i9);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + q4 + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    @Override // W0.p
    public Object D(Uri uri, A0.j jVar) {
        try {
            XmlPullParser newPullParser = ((XmlPullParserFactory) this.f2012b).newPullParser();
            newPullParser.setInput(jVar, null);
            return (R0.c) new R0.h(uri.toString()).e(newPullParser);
        } catch (XmlPullParserException e9) {
            throw C1342E.b(null, e9);
        }
    }

    public Bundle E() {
        Bundle bundle = (Bundle) this.f2012b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public void F(int i9) {
        RecyclerView recyclerView = (RecyclerView) this.f2012b;
        View childAt = recyclerView.getChildAt(i9);
        if (childAt != null) {
            RecyclerView.I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i9);
    }

    @Override // U.InterfaceC0280e
    public ClipData a() {
        ClipData clip;
        clip = ((ContentInfo) this.f2012b).getClip();
        return clip;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
    public void accept(Object obj, Object obj2) {
        ((zzs) ((zzp) obj).getService()).zzc(new I3.b((TaskCompletionSource) obj2), (C0121y) this.f2012b);
    }

    @Override // U.InterfaceC0280e
    public int b() {
        int flags;
        flags = ((ContentInfo) this.f2012b).getFlags();
        return flags;
    }

    @Override // U.InterfaceC0280e
    public ContentInfo c() {
        return (ContentInfo) this.f2012b;
    }

    @Override // U.InterfaceC0280e
    public int d() {
        int source;
        source = ((ContentInfo) this.f2012b).getSource();
        return source;
    }

    public void e(a1.l lVar) {
        long[] jArr = lVar.f8356e;
        if (jArr.length > 0) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2012b;
            if (linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
                return;
            }
            linkedHashMap.put(Long.valueOf(lVar.f8356e[0]), lVar);
        }
    }

    @Override // O6.L
    public void f() {
        M m = (M) this.f2012b;
        m.f5060a.setAlpha(0.0f);
        io.flutter.embedding.engine.renderer.j jVar = m.f5061b;
        if (jVar != null) {
            jVar.g(m.f5063d);
        }
        m.f5061b = null;
    }

    @Override // N1.h0
    public int g() {
        I i9 = (I) this.f2012b;
        return i9.f4444n - i9.D();
    }

    @Override // O6.L
    public void h() {
        M m = (M) this.f2012b;
        io.flutter.embedding.engine.renderer.j jVar = m.f5061b;
        if (jVar != null) {
            jVar.a(m.f5063d);
        }
    }

    @Override // U.InterfaceC0289n
    public q0 i(View view, q0 q0Var) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f2012b;
        if (!Objects.equals(coordinatorLayout.f8788A, q0Var)) {
            coordinatorLayout.f8788A = q0Var;
            boolean z8 = q0Var.d() > 0;
            coordinatorLayout.f8789B = z8;
            coordinatorLayout.setWillNotDraw(!z8 && coordinatorLayout.getBackground() == null);
            m0 m0Var = q0Var.f6712a;
            if (!m0Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = coordinatorLayout.getChildAt(i9);
                    WeakHashMap weakHashMap = U.L.f6624a;
                    if (childAt.getFitsSystemWindows() && ((G.d) childAt.getLayoutParams()).f2275a != null && m0Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return q0Var;
    }

    @Override // N1.h0
    public int j(View view) {
        J j9 = (J) view.getLayoutParams();
        ((I) this.f2012b).getClass();
        return (view.getLeft() - ((J) view.getLayoutParams()).f4447b.left) - ((ViewGroup.MarginLayoutParams) j9).leftMargin;
    }

    @Override // Z6.d
    public void k(ByteBuffer byteBuffer, Q6.g gVar) {
        Z6.y.f8226b.getClass();
        Z6.y.c(byteBuffer);
        ((Q6.b) this.f2012b).getClass();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [S6.a] */
    public Bitmap l(ByteBuffer byteBuffer, S6.d dVar) {
        ImageDecoder.Source createSource;
        Bitmap decodeBitmap;
        createSource = ImageDecoder.createSource(byteBuffer);
        try {
            decodeBitmap = ImageDecoder.decodeBitmap(createSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: S6.a
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    ColorSpace colorSpace;
                    Size size;
                    ColorSpace.Named unused;
                    x xVar = x.this;
                    xVar.getClass();
                    unused = ColorSpace.Named.SRGB;
                    colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                    imageDecoder.setTargetColorSpace(colorSpace);
                    imageDecoder.setAllocator(1);
                    g gVar = (g) xVar.f2012b;
                    if (gVar != null) {
                        size = imageInfo.getSize();
                        FlutterJNI.nativeImageHeaderCallback(gVar.f5347a, size.getWidth(), size.getHeight());
                    }
                }
            });
            return decodeBitmap;
        } catch (IOException e9) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e9);
            return null;
        }
    }

    @Override // O6.L
    public void m(io.flutter.embedding.engine.renderer.j jVar) {
        M m = (M) this.f2012b;
        io.flutter.embedding.engine.renderer.j jVar2 = m.f5061b;
        if (jVar2 != null) {
            jVar2.g(m.f5063d);
        }
        m.f5061b = jVar;
    }

    public boolean n(String str) {
        String y8 = y(str);
        return "1".equals(y8) || Boolean.parseBoolean(y8);
    }

    @Override // O4.h
    public Object o(String str) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < 3; i9++) {
            Provider provider = Security.getProvider(strArr[i9]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return ((O4.j) this.f2012b).e(str, (Provider) it.next());
            } catch (Exception e9) {
                if (exc == null) {
                    exc = e9;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.p
    public void onMethodCall(Z6.o oVar, Z6.q qVar) {
        char c3;
        Bundle bundle;
        switch (this.f2011a) {
            case 23:
                L5.c cVar = (L5.c) this.f2012b;
                if (((C0363a) cVar.f4340a) != null) {
                    String str = oVar.f8214a;
                    try {
                        if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                            try {
                                ((C0363a) cVar.f4340a).h((String) ((HashMap) oVar.f8215b).get("kind"));
                                ((Y6.i) qVar).c(Boolean.TRUE);
                            } catch (Exception e9) {
                                ((Y6.i) qVar).a(null, "error", "Error when setting cursors: " + e9.getMessage());
                            }
                        }
                    } catch (Exception e10) {
                        ((Y6.i) qVar).a(null, "error", "Unhandled error: " + e10.getMessage());
                        return;
                    }
                }
                break;
            case 24:
                C(oVar, qVar);
                break;
            case 25:
                R2.C c9 = (R2.C) this.f2012b;
                if (((C0541a) c9.f5718c) != null) {
                    String str2 = oVar.f8214a;
                    Object obj = oVar.f8215b;
                    str2.getClass();
                    if (str2.equals("ProcessText.processTextAction")) {
                        try {
                            ArrayList arrayList = (ArrayList) obj;
                            ((C0541a) c9.f5718c).a((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), (Y6.i) qVar);
                            break;
                        } catch (IllegalStateException e11) {
                            ((Y6.i) qVar).a(null, "error", e11.getMessage());
                            return;
                        }
                    } else if (!str2.equals("ProcessText.queryTextActions")) {
                        ((Y6.i) qVar).b();
                        break;
                    } else {
                        try {
                            ((Y6.i) qVar).c(((C0541a) c9.f5718c).b());
                            break;
                        } catch (IllegalStateException e12) {
                            ((Y6.i) qVar).a(null, "error", e12.getMessage());
                            return;
                        }
                    }
                }
                break;
            case 26:
            default:
                R2.C c10 = (R2.C) this.f2012b;
                if (((C0363a) c10.f5718c) != null) {
                    String str3 = oVar.f8214a;
                    str3.getClass();
                    Object obj2 = oVar.f8215b;
                    switch (str3.hashCode()) {
                        case -1779068172:
                            if (str3.equals("TextInput.setPlatformViewClient")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1015421462:
                            if (str3.equals("TextInput.setEditingState")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -37561188:
                            if (str3.equals("TextInput.setClient")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 270476819:
                            if (str3.equals("TextInput.hide")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 270803918:
                            if (str3.equals("TextInput.show")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 649192816:
                            if (str3.equals("TextInput.sendAppPrivateCommand")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1204752139:
                            if (str3.equals("TextInput.setEditableSizeAndTransform")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1727570905:
                            if (str3.equals("TextInput.finishAutofillContext")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1904427655:
                            if (str3.equals("TextInput.clearClient")) {
                                c3 = '\b';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 2113369584:
                            if (str3.equals("TextInput.requestAutofill")) {
                                c3 = '\t';
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            try {
                                JSONObject jSONObject = (JSONObject) obj2;
                                int i9 = jSONObject.getInt("platformViewId");
                                boolean optBoolean = jSONObject.optBoolean("usesVirtualDisplay", false);
                                io.flutter.plugin.editing.i iVar = (io.flutter.plugin.editing.i) ((C0363a) c10.f5718c).f8461b;
                                if (optBoolean) {
                                    View view = iVar.f12748a;
                                    view.requestFocus();
                                    iVar.f12752e = new D0.j(3, i9, 6);
                                    iVar.f12749b.restartInput(view);
                                    iVar.f12756i = false;
                                } else {
                                    iVar.getClass();
                                    iVar.f12752e = new D0.j(4, i9, 6);
                                    iVar.f12757j = null;
                                }
                                ((Y6.i) qVar).c(null);
                                break;
                            } catch (JSONException e13) {
                                ((Y6.i) qVar).a(null, "error", e13.getMessage());
                            }
                        case 1:
                            try {
                                ((C0363a) c10.f5718c).x(Y6.n.a((JSONObject) obj2));
                                ((Y6.i) qVar).c(null);
                                break;
                            } catch (JSONException e14) {
                                ((Y6.i) qVar).a(null, "error", e14.getMessage());
                                return;
                            }
                        case 2:
                            try {
                                JSONArray jSONArray = (JSONArray) obj2;
                                ((C0363a) c10.f5718c).v(jSONArray.getInt(0), Y6.l.a(jSONArray.getJSONObject(1)));
                                ((Y6.i) qVar).c(null);
                                break;
                            } catch (NoSuchFieldException | JSONException e15) {
                                ((Y6.i) qVar).a(null, "error", e15.getMessage());
                                return;
                            }
                        case 3:
                            io.flutter.plugin.editing.i iVar2 = (io.flutter.plugin.editing.i) ((C0363a) c10.f5718c).f8461b;
                            if (iVar2.f12752e.f1282b == 4) {
                                iVar2.d();
                            } else {
                                iVar2.d();
                                iVar2.f12749b.hideSoftInputFromWindow(iVar2.f12748a.getApplicationWindowToken(), 0);
                            }
                            ((Y6.i) qVar).c(null);
                            break;
                        case 4:
                            io.flutter.plugin.editing.i iVar3 = (io.flutter.plugin.editing.i) ((C0363a) c10.f5718c).f8461b;
                            View view2 = iVar3.f12748a;
                            Y6.l lVar = iVar3.f12753f;
                            InputMethodManager inputMethodManager = iVar3.f12749b;
                            if (lVar == null || lVar.f8083g.f8088a != 11) {
                                view2.requestFocus();
                                inputMethodManager.showSoftInput(view2, 0);
                            } else {
                                iVar3.d();
                                inputMethodManager.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                            }
                            ((Y6.i) qVar).c(null);
                            break;
                        case 5:
                            try {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                String string = jSONObject2.getString("action");
                                String string2 = jSONObject2.getString("data");
                                if (string2 == null || string2.isEmpty()) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    bundle.putString("data", string2);
                                }
                                io.flutter.plugin.editing.i iVar4 = (io.flutter.plugin.editing.i) ((C0363a) c10.f5718c).f8461b;
                                iVar4.f12749b.sendAppPrivateCommand(iVar4.f12748a, string, bundle);
                                ((Y6.i) qVar).c(null);
                                break;
                            } catch (JSONException e16) {
                                ((Y6.i) qVar).a(null, "error", e16.getMessage());
                                return;
                            }
                            break;
                        case 6:
                            try {
                                JSONObject jSONObject3 = (JSONObject) obj2;
                                double d4 = jSONObject3.getDouble("width");
                                double d7 = jSONObject3.getDouble("height");
                                JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                                double[] dArr = new double[16];
                                for (int i10 = 0; i10 < 16; i10++) {
                                    dArr[i10] = jSONArray2.getDouble(i10);
                                }
                                ((C0363a) c10.f5718c).w(d4, d7, dArr);
                                ((Y6.i) qVar).c(null);
                                break;
                            } catch (JSONException e17) {
                                ((Y6.i) qVar).a(null, "error", e17.getMessage());
                                return;
                            }
                        case 7:
                            C0363a c0363a = (C0363a) c10.f5718c;
                            boolean booleanValue = ((Boolean) obj2).booleanValue();
                            if (Build.VERSION.SDK_INT >= 26) {
                                AutofillManager autofillManager = ((io.flutter.plugin.editing.i) c0363a.f8461b).f12750c;
                                if (autofillManager != null) {
                                    if (booleanValue) {
                                        autofillManager.commit();
                                    } else {
                                        autofillManager.cancel();
                                    }
                                }
                            } else {
                                c0363a.getClass();
                            }
                            ((Y6.i) qVar).c(null);
                            break;
                        case '\b':
                            io.flutter.plugin.editing.i iVar5 = (io.flutter.plugin.editing.i) ((C0363a) c10.f5718c).f8461b;
                            if (iVar5.f12752e.f1282b != 3) {
                                iVar5.f12755h.e(iVar5);
                                iVar5.d();
                                iVar5.f12753f = null;
                                iVar5.e(null);
                                iVar5.f12752e = new D0.j(1, 0, 6);
                                iVar5.m = null;
                                WeakHashMap weakHashMap = U.L.f6624a;
                                View view3 = iVar5.f12748a;
                                q0 a2 = U.E.a(view3);
                                if (a2 != null && !a2.f6712a.o(8)) {
                                    iVar5.f12749b.restartInput(view3);
                                }
                            }
                            ((Y6.i) qVar).c(null);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C0363a c0363a2 = (C0363a) c10.f5718c;
                            int i11 = Build.VERSION.SDK_INT;
                            io.flutter.plugin.editing.i iVar6 = (io.flutter.plugin.editing.i) c0363a2.f8461b;
                            if (i11 < 26) {
                                iVar6.getClass();
                            } else if (iVar6.f12750c != null && iVar6.f12754g != null) {
                                String str4 = (String) iVar6.f12753f.f8086j.f3830b;
                                int[] iArr = new int[2];
                                View view4 = iVar6.f12748a;
                                view4.getLocationOnScreen(iArr);
                                Rect rect = new Rect(iVar6.m);
                                rect.offset(iArr[0], iArr[1]);
                                iVar6.f12750c.notifyViewEntered(view4, str4.hashCode(), rect);
                            }
                            ((Y6.i) qVar).c(null);
                            break;
                        default:
                            ((Y6.i) qVar).b();
                            break;
                    }
                }
                break;
            case 27:
                Y6.f fVar = (Y6.f) this.f2012b;
                if (((io.flutter.plugin.editing.g) fVar.f8065b) != null) {
                    String str5 = oVar.f8214a;
                    Object obj3 = oVar.f8215b;
                    str5.getClass();
                    if (!str5.equals("SpellCheck.initiateSpellCheck")) {
                        ((Y6.i) qVar).b();
                        break;
                    } else {
                        try {
                            ArrayList arrayList2 = (ArrayList) obj3;
                            ((io.flutter.plugin.editing.g) fVar.f8065b).a((String) arrayList2.get(0), (String) arrayList2.get(1), (Y6.i) qVar);
                            break;
                        } catch (IllegalStateException e18) {
                            ((Y6.i) qVar).a(null, "error", e18.getMessage());
                            return;
                        }
                    }
                }
                break;
        }
    }

    public Integer p(String str) {
        String y8 = y(str);
        if (TextUtils.isEmpty(y8)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(y8));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + G(str) + "(" + y8 + ") into an int");
            return null;
        }
    }

    public JSONArray q(String str) {
        String y8 = y(str);
        if (TextUtils.isEmpty(y8)) {
            return null;
        }
        try {
            return new JSONArray(y8);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + G(str) + ": " + y8 + ", falling back to default");
            return null;
        }
    }

    public int[] r() {
        JSONArray q4 = q("gcm.n.light_settings");
        if (q4 == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (q4.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int parseColor = Color.parseColor(q4.optString(0));
            if (parseColor == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = parseColor;
            iArr[1] = q4.optInt(1);
            iArr[2] = q4.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e9) {
            Log.w("NotificationParams", "LightSettings is invalid: " + q4 + ". " + e9.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + q4 + ". Skipping setting LightSettings");
            return null;
        }
    }

    public Object[] s(String str) {
        JSONArray q4 = q(str.concat("_loc_args"));
        if (q4 == null) {
            return null;
        }
        int length = q4.length();
        String[] strArr = new String[length];
        for (int i9 = 0; i9 < length; i9++) {
            strArr[i9] = q4.optString(i9);
        }
        return strArr;
    }

    public String t(String str) {
        return y(str.concat("_loc_key"));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        C0302b c0302b;
        C0316p c0316p = (C0316p) task.getResult();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) ((AbstractC0315o) this.f2012b)).f7967c));
        String str = c0316p.f7563a;
        com.google.android.gms.common.internal.D.g(str);
        firebaseAuth.getClass();
        com.google.android.gms.common.internal.D.d(str);
        String str2 = firebaseAuth.f10930i;
        if (str2 != null) {
            c0302b = new C0302b(new D.e());
            c0302b.f7541u = str2;
        } else {
            c0302b = null;
        }
        return firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0302b, str);
    }

    public String toString() {
        switch (this.f2011a) {
            case 16:
                return "ContentInfoCompat{" + ((ContentInfo) this.f2012b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // N1.h0
    public View u(int i9) {
        return ((I) this.f2012b).u(i9);
    }

    public Long v() {
        String y8 = y("gcm.n.event_time");
        if (TextUtils.isEmpty(y8)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(y8));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + G("gcm.n.event_time") + "(" + y8 + ") into a long");
            return null;
        }
    }

    public String w(Resources resources, String str, String str2) {
        String y8 = y(str2);
        if (!TextUtils.isEmpty(y8)) {
            return y8;
        }
        String t5 = t(str2);
        if (!TextUtils.isEmpty(t5)) {
            int identifier = resources.getIdentifier(t5, "string", str);
            if (identifier == 0) {
                Log.w("NotificationParams", G(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
                return null;
            }
            Object[] s5 = s(str2);
            if (s5 == null) {
                return resources.getString(identifier);
            }
            try {
                return resources.getString(identifier, s5);
            } catch (MissingFormatArgumentException e9) {
                Log.w("NotificationParams", "Missing format argument for " + G(str2) + ": " + Arrays.toString(s5) + " Default value will be used.", e9);
            }
        }
        return null;
    }

    @Override // N1.h0
    public int x() {
        return ((I) this.f2012b).C();
    }

    public String y(String str) {
        Bundle bundle = (Bundle) this.f2012b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    @Override // N1.h0
    public int z(View view) {
        J j9 = (J) view.getLayoutParams();
        ((I) this.f2012b).getClass();
        return view.getRight() + ((J) view.getLayoutParams()).f4447b.right + ((ViewGroup.MarginLayoutParams) j9).rightMargin;
    }

    public /* synthetic */ x(Object obj, int i9) {
        this.f2011a = i9;
        this.f2012b = obj;
    }

    public x(String str, Bundle bundle) {
        Uri a2;
        String str2;
        this.f2011a = 4;
        bundle = bundle == null ? new Bundle() : bundle;
        int[] e9 = B.j.e(2);
        ArrayList arrayList = new ArrayList(e9.length);
        for (int i9 : e9) {
            if (i9 == 1) {
                str2 = "context_choose";
            } else {
                if (i9 != 2) {
                    throw null;
                }
                str2 = "join_tournament";
            }
            arrayList.add(str2);
        }
        if (arrayList.contains(str)) {
            q2.s sVar = q2.s.f15565a;
            a2 = N.a(String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), "/dialog/".concat(str), bundle);
        } else {
            a2 = N.a(N.p(), q2.s.d() + "/dialog/" + str, bundle);
        }
        this.f2012b = a2;
    }

    public x(int i9) {
        this.f2011a = i9;
        switch (i9) {
            case 6:
                this.f2012b = new ConcurrentHashMap();
                return;
            case 14:
                try {
                    this.f2012b = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e9) {
                    throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e9);
                }
            case 19:
                this.f2012b = new CopyOnWriteArrayList();
                return;
            case 29:
                this.f2012b = new LinkedHashMap();
                return;
            default:
                this.f2012b = new I0.d(5, 1.0f, false);
                return;
        }
    }

    public x(Z6.f fVar) {
        this.f2011a = 22;
        this.f2012b = new J5.B((Object) fVar, "flutter/keyevent", (Object) Z6.l.f8212a, (Object) null, 16);
    }

    public x(Bundle bundle) {
        this.f2011a = 5;
        if (bundle != null) {
            this.f2012b = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    public x(Q6.b bVar) {
        this.f2011a = 26;
        new Z6.r(bVar, "flutter/scribe", Z6.m.f8213a, null).b(new D0.n(this, 26));
    }

    public x(ContentInfo contentInfo) {
        this.f2011a = 16;
        contentInfo.getClass();
        this.f2012b = D0.m.o(contentInfo);
    }
}
