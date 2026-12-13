package A0;

import C0.C0030x;
import H1.E;
import H1.H;
import I.RunnableC0054c;
import N1.X;
import N1.d0;
import N1.g0;
import N1.h0;
import N1.i0;
import O0.C0192c;
import O0.F;
import O6.J;
import a.AbstractC0345a;
import a1.C0358j;
import a1.I;
import a1.InterfaceC0359k;
import a1.K;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.metadata.ClimateForcast;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;
import v0.C1342E;
import x.AbstractC1430h;
import x.C1429g;
import x.C1432j;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import y0.AbstractC1506a;
import y0.AbstractC1509d;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;
import y0.InterfaceC1511f;
import z5.C1563d;

/* loaded from: classes.dex */
public final class l implements g, x1.l, InterfaceC0359k, H1.C, J0.s, Z6.p, L0.k, L0.l, W0.p, a1.s, O6.C {

    /* renamed from: d, reason: collision with root package name */
    public static l f48d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49a;

    /* renamed from: b, reason: collision with root package name */
    public Object f50b;

    /* renamed from: c, reason: collision with root package name */
    public Object f51c;

    public /* synthetic */ l(int i9, Object obj, Object obj2) {
        this.f49a = i9;
        this.f50b = obj;
        this.f51c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l G(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e9) {
                e = e9;
                fileLock = null;
            }
            try {
                return new l(4, fileChannel, fileLock);
            } catch (IOException e10) {
                e = e10;
                Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (IOException unused) {
                    }
                }
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            } catch (Error e11) {
                e = e11;
                Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                if (fileLock != null) {
                }
                if (fileChannel != null) {
                }
                return null;
            } catch (OverlappingFileLockException e12) {
                e = e12;
                Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                if (fileLock != null) {
                }
                if (fileChannel != null) {
                }
                return null;
            }
        } catch (IOException | Error | OverlappingFileLockException e13) {
            e = e13;
            fileChannel = null;
            fileLock = null;
        }
    }

    public static int O(int i9, int i10) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i9; i13++) {
            i11++;
            if (i11 == i10) {
                i12++;
                i11 = 0;
            } else if (i11 > i10) {
                i12++;
                i11 = 1;
            }
        }
        return i11 + 1 > i10 ? i12 + 1 : i12;
    }

    @Override // L0.l
    public int B() {
        return ((MediaCodec) this.f50b).dequeueInputBuffer(0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x0123, code lost:
    
        r3 = r5;
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03a2, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0114, code lost:
    
        if (")".equals(G1.a.b(r8, r11)) == false) goto L36;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // x1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(byte[] bArr, int i9, int i10, x1.k kVar, InterfaceC1511f interfaceC1511f) {
        int i11;
        int i12;
        G1.c cVar;
        String str;
        int i13;
        String sb;
        char c3;
        l lVar = this;
        int i14 = 2;
        boolean z8 = false;
        int i15 = -1;
        int i16 = 1;
        C1521p c1521p = (C1521p) lVar.f50b;
        c1521p.H(bArr, i9 + i10);
        c1521p.J(i9);
        ArrayList arrayList = new ArrayList();
        try {
            G1.i.d(c1521p);
            while (!TextUtils.isEmpty(c1521p.l(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i17 = z8 ? 1 : 0;
                int i18 = i15;
                while (i18 == i15) {
                    i17 = c1521p.f17718b;
                    String l = c1521p.l(StandardCharsets.UTF_8);
                    i18 = l == null ? z8 ? 1 : 0 : "STYLE".equals(l) ? i14 : l.startsWith("NOTE") ? i16 : 3;
                }
                c1521p.J(i17);
                if (i18 == 0) {
                    AbstractC0345a.t(new p2.b(arrayList2), kVar, interfaceC1511f);
                    return;
                }
                if (i18 == i16) {
                    while (!TextUtils.isEmpty(c1521p.l(StandardCharsets.UTF_8))) {
                    }
                } else {
                    String str2 = null;
                    if (i18 != i14) {
                        i11 = i14;
                        i12 = i16;
                        if (i18 == 3) {
                            Pattern pattern = G1.h.f2422a;
                            Charset charset = StandardCharsets.UTF_8;
                            String l8 = c1521p.l(charset);
                            if (l8 == null) {
                                cVar = null;
                            } else {
                                Pattern pattern2 = G1.h.f2422a;
                                Matcher matcher = pattern2.matcher(l8);
                                if (matcher.matches()) {
                                    cVar = G1.h.d(null, matcher, c1521p, arrayList);
                                } else {
                                    cVar = null;
                                    String l9 = c1521p.l(charset);
                                    if (l9 != null) {
                                        Matcher matcher2 = pattern2.matcher(l9);
                                        if (matcher2.matches()) {
                                            cVar = G1.h.d(l8.trim(), matcher2, c1521p, arrayList);
                                        }
                                    }
                                }
                            }
                            if (cVar != null) {
                                arrayList2.add(cVar);
                            }
                        }
                    } else {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        c1521p.l(StandardCharsets.UTF_8);
                        G1.a aVar = (G1.a) lVar.f51c;
                        StringBuilder sb2 = aVar.f2383b;
                        sb2.setLength(z8 ? 1 : 0);
                        int i19 = c1521p.f17718b;
                        while (!TextUtils.isEmpty(c1521p.l(StandardCharsets.UTF_8))) {
                        }
                        byte[] bArr2 = c1521p.f17717a;
                        int i20 = c1521p.f17718b;
                        C1521p c1521p2 = aVar.f2382a;
                        c1521p2.H(bArr2, i20);
                        c1521p2.J(i19);
                        ArrayList arrayList3 = new ArrayList();
                        boolean z9 = z8;
                        while (true) {
                            G1.a.c(c1521p2);
                            if (c1521p2.a() >= 5 && "::cue".equals(c1521p2.v(5, StandardCharsets.UTF_8))) {
                                int i21 = c1521p2.f17718b;
                                String b9 = G1.a.b(c1521p2, sb2);
                                if (b9 != null) {
                                    if ("{".equals(b9)) {
                                        c1521p2.J(i21);
                                        str = StringUtils.EMPTY;
                                    } else if ("(".equals(b9)) {
                                        int i22 = c1521p2.f17718b;
                                        int i23 = c1521p2.f17719c;
                                        int i24 = z9 ? 1 : 0;
                                        while (i22 < i23 && i24 == 0) {
                                            int i25 = i22 + 1;
                                            i24 = ((char) c1521p2.f17717a[i22]) == ')' ? i16 : z9 ? 1 : 0;
                                            i22 = i25;
                                        }
                                        str = c1521p2.v((i22 + i15) - c1521p2.f17718b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        str = str2;
                                    }
                                    if (str == null && "{".equals(G1.a.b(c1521p2, sb2))) {
                                        G1.b bVar = new G1.b();
                                        bVar.f2384a = StringUtils.EMPTY;
                                        bVar.f2385b = StringUtils.EMPTY;
                                        bVar.f2386c = Collections.EMPTY_SET;
                                        bVar.f2387d = StringUtils.EMPTY;
                                        bVar.f2388e = str2;
                                        bVar.f2390g = z9;
                                        bVar.f2392i = z9;
                                        bVar.f2393j = i15;
                                        bVar.f2394k = i15;
                                        bVar.l = i15;
                                        bVar.m = i15;
                                        bVar.f2395n = i15;
                                        bVar.f2397p = i15;
                                        bVar.f2398q = z9;
                                        if (!str.isEmpty()) {
                                            int indexOf = str.indexOf(91);
                                            if (indexOf != i15) {
                                                Matcher matcher3 = G1.a.f2380c.matcher(str.substring(indexOf));
                                                if (matcher3.matches()) {
                                                    String group = matcher3.group(i16);
                                                    group.getClass();
                                                    bVar.f2387d = group;
                                                }
                                                str = str.substring(z9 ? 1 : 0, indexOf);
                                            }
                                            String str3 = AbstractC1527v.f17731a;
                                            String[] split = str.split("\\.", i15);
                                            String str4 = split[z9 ? 1 : 0];
                                            int indexOf2 = str4.indexOf(35);
                                            if (indexOf2 != i15) {
                                                bVar.f2385b = str4.substring(z9 ? 1 : 0, indexOf2);
                                                bVar.f2384a = str4.substring(indexOf2 + i16);
                                            } else {
                                                bVar.f2385b = str4;
                                            }
                                            if (split.length > i16) {
                                                int length = split.length;
                                                AbstractC1506a.c(length <= split.length ? i16 : z9 ? 1 : 0);
                                                bVar.f2386c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, i16, length)));
                                            }
                                        }
                                        int i26 = z9 ? 1 : 0;
                                        String str5 = str2;
                                        int i27 = z9;
                                        while (i26 == 0) {
                                            int i28 = c1521p2.f17718b;
                                            str5 = G1.a.b(c1521p2, sb2);
                                            int i29 = (str5 == null || "}".equals(str5)) ? i16 : i27;
                                            if (i29 == 0) {
                                                c1521p2.J(i28);
                                                G1.a.c(c1521p2);
                                                String a2 = G1.a.a(c1521p2, sb2);
                                                if (!a2.isEmpty() && TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER.equals(G1.a.b(c1521p2, sb2))) {
                                                    G1.a.c(c1521p2);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    boolean z10 = false;
                                                    while (true) {
                                                        if (z10) {
                                                            sb = sb3.toString();
                                                        } else {
                                                            int i30 = c1521p2.f17718b;
                                                            String b10 = G1.a.b(c1521p2, sb2);
                                                            if (b10 == null) {
                                                                sb = null;
                                                            } else if ("}".equals(b10) || ";".equals(b10)) {
                                                                c1521p2.J(i30);
                                                                z10 = true;
                                                            } else {
                                                                sb3.append(b10);
                                                            }
                                                        }
                                                    }
                                                    if (sb != null && !sb.isEmpty()) {
                                                        int i31 = c1521p2.f17718b;
                                                        String b11 = G1.a.b(c1521p2, sb2);
                                                        if (!";".equals(b11)) {
                                                            if ("}".equals(b11)) {
                                                                c1521p2.J(i31);
                                                            }
                                                        }
                                                        if ("color".equals(a2)) {
                                                            i13 = 1;
                                                            bVar.f2389f = AbstractC1509d.a(sb, true);
                                                            bVar.f2390g = true;
                                                        } else {
                                                            i13 = 1;
                                                            if ("background-color".equals(a2)) {
                                                                bVar.f2391h = AbstractC1509d.a(sb, true);
                                                                bVar.f2392i = true;
                                                            } else {
                                                                if ("ruby-position".equals(a2)) {
                                                                    if ("over".equals(sb)) {
                                                                        bVar.f2397p = 1;
                                                                    } else if ("under".equals(sb)) {
                                                                        bVar.f2397p = 2;
                                                                        i13 = 1;
                                                                    }
                                                                } else if ("text-combine-upright".equals(a2)) {
                                                                    bVar.f2398q = "all".equals(sb) || sb.startsWith("digits");
                                                                } else if ("text-decoration".equals(a2)) {
                                                                    if ("underline".equals(sb)) {
                                                                        i13 = 1;
                                                                        bVar.f2394k = 1;
                                                                    }
                                                                } else if ("font-family".equals(a2)) {
                                                                    bVar.f2388e = s8.k.v(sb);
                                                                } else if (!"font-weight".equals(a2)) {
                                                                    i13 = 1;
                                                                    if ("font-style".equals(a2)) {
                                                                        if ("italic".equals(sb)) {
                                                                            bVar.m = 1;
                                                                        }
                                                                    } else if ("font-size".equals(a2)) {
                                                                        Matcher matcher4 = G1.a.f2381d.matcher(s8.k.v(sb));
                                                                        if (matcher4.matches()) {
                                                                            String group2 = matcher4.group(2);
                                                                            group2.getClass();
                                                                            switch (group2.hashCode()) {
                                                                                case 37:
                                                                                    if (group2.equals("%")) {
                                                                                        c3 = 0;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case 3240:
                                                                                    if (group2.equals("em")) {
                                                                                        c3 = 1;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case 3592:
                                                                                    if (group2.equals("px")) {
                                                                                        c3 = 2;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            c3 = 65535;
                                                                            switch (c3) {
                                                                                case 0:
                                                                                    i13 = 1;
                                                                                    bVar.f2395n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i13 = 1;
                                                                                    bVar.f2395n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i13 = 1;
                                                                                    bVar.f2395n = 1;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalStateException();
                                                                            }
                                                                            String group3 = matcher4.group(i13);
                                                                            group3.getClass();
                                                                            bVar.f2396o = Float.parseFloat(group3);
                                                                        } else {
                                                                            AbstractC1506a.A("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                        }
                                                                    }
                                                                } else if ("bold".equals(sb)) {
                                                                    i13 = 1;
                                                                    bVar.l = 1;
                                                                }
                                                                i16 = i13;
                                                                i26 = i29;
                                                                i27 = 0;
                                                            }
                                                        }
                                                        i16 = i13;
                                                        i26 = i29;
                                                        i27 = 0;
                                                    }
                                                    i13 = 1;
                                                    i16 = i13;
                                                    i26 = i29;
                                                    i27 = 0;
                                                }
                                            }
                                            i13 = i16;
                                            i16 = i13;
                                            i26 = i29;
                                            i27 = 0;
                                        }
                                        int i32 = i16;
                                        if ("}".equals(str5)) {
                                            arrayList3.add(bVar);
                                        }
                                        i16 = i32;
                                        z9 = 0;
                                        i15 = -1;
                                        str2 = null;
                                    }
                                }
                            }
                            str = str2;
                            if (str == null) {
                            }
                        }
                    }
                    i14 = i11;
                    i16 = i12;
                    z8 = false;
                    i15 = -1;
                    lVar = this;
                }
            }
        } catch (C1342E e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    @Override // W0.p
    public Object D(Uri uri, j jVar) {
        N0.a aVar = (N0.a) ((W0.p) this.f50b).D(uri, jVar);
        List list = (List) this.f51c;
        return (list == null || list.isEmpty()) ? aVar : (N0.a) aVar.a(list);
    }

    @Override // a1.InterfaceC0359k
    public void E() {
        byte[] bArr = AbstractC1527v.f17732b;
        C1521p c1521p = (C1521p) this.f51c;
        c1521p.getClass();
        c1521p.H(bArr, bArr.length);
    }

    @Override // O6.C
    public void F(KeyEvent keyEvent, D2.p pVar) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            pVar.h(false);
            return;
        }
        Character a2 = ((J2.D) this.f51c).a(keyEvent.getUnicodeChar());
        boolean z8 = action != 0;
        C0030x c0030x = new C0030x(pVar, 17);
        E0.x xVar = (E0.x) this.f50b;
        HashMap hashMap = new HashMap();
        hashMap.put("type", z8 ? "keyup" : "keydown");
        hashMap.put("keymap", "android");
        hashMap.put("flags", Integer.valueOf(keyEvent.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        hashMap.put("character", a2.toString());
        hashMap.put(ClimateForcast.SOURCE, Integer.valueOf(keyEvent.getSource()));
        hashMap.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        hashMap.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        ((J5.B) xVar.f2012b).E(hashMap, new C0030x(c0030x, 23));
    }

    public void H(X x8, D0.j jVar) {
        C1432j c1432j = (C1432j) this.f50b;
        i0 i0Var = (i0) c1432j.get(x8);
        if (i0Var == null) {
            i0Var = i0.a();
            c1432j.put(x8, i0Var);
        }
        i0Var.f4596c = jVar;
        i0Var.f4594a |= 8;
    }

    public void I() {
        this.f50b = null;
        this.f51c = null;
    }

    @Override // L0.k
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public L0.d A(com.google.crypto.tink.internal.r rVar) {
        MediaCodec mediaCodec;
        String str = ((L0.o) rVar.f10776a).f4186a;
        L0.d dVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                L0.d dVar2 = new L0.d(mediaCodec, (HandlerThread) ((L0.c) this.f50b).get(), new L0.f(mediaCodec, (HandlerThread) ((L0.c) this.f51c).get()), (p2.b) rVar.f10781f);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) rVar.f10779d;
                    L0.d.a(dVar2, (MediaFormat) rVar.f10777b, surface, (MediaCrypto) rVar.f10780e, (surface == null && ((L0.o) rVar.f10776a).f4193h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    return dVar2;
                } catch (Exception e9) {
                    e = e9;
                    dVar = dVar2;
                    if (dVar != null) {
                        dVar.release();
                    } else if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            mediaCodec = null;
        }
    }

    public void K(int i9) {
        int[] iArr = (int[]) this.f50b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i9, 10) + 1];
            this.f50b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i9 >= iArr.length) {
            int length = iArr.length;
            while (length <= i9) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f50b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f50b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View L(int i9, int i10, int i11, int i12) {
        h0 h0Var = (h0) this.f50b;
        int x8 = h0Var.x();
        int g2 = h0Var.g();
        int i13 = i10 > i9 ? 1 : -1;
        View view = null;
        while (i9 != i10) {
            View u6 = h0Var.u(i9);
            int j9 = h0Var.j(u6);
            int z8 = h0Var.z(u6);
            g0 g0Var = (g0) this.f51c;
            g0Var.f4577c = x8;
            g0Var.f4578d = g2;
            g0Var.f4579e = j9;
            g0Var.f4580f = z8;
            if (i11 != 0) {
                g0Var.f4576b = i11;
                if (g0Var.a()) {
                    return u6;
                }
            }
            if (i12 != 0) {
                g0Var.f4576b = i12;
                if (g0Var.a()) {
                    view = u6;
                }
            }
            i9 += i13;
        }
        return view;
    }

    public File M() {
        if (((File) this.f50b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f50b) == null) {
                        Q4.i iVar = (Q4.i) this.f51c;
                        iVar.b();
                        this.f50b = new File(iVar.f5448a.getFilesDir(), "PersistedInstallation." + ((Q4.i) this.f51c).h() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.f50b;
    }

    public synchronized Map N() {
        try {
            if (((Map) this.f51c) == null) {
                this.f51c = Collections.unmodifiableMap(new HashMap((HashMap) this.f50b));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f51c;
    }

    public void P(D5.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.f1518a);
            jSONObject.put("Status", B.j.d(bVar.f1519b));
            jSONObject.put("AuthToken", bVar.f1520c);
            jSONObject.put("RefreshToken", bVar.f1521d);
            jSONObject.put("TokenCreationEpochInSecs", bVar.f1523f);
            jSONObject.put("ExpiresInSecs", bVar.f1522e);
            jSONObject.put("FisError", bVar.f1524g);
            Q4.i iVar = (Q4.i) this.f51c;
            iVar.b();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", iVar.f5448a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(M())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void Q() {
        ((SparseIntArray) this.f50b).clear();
    }

    public boolean R(View view) {
        h0 h0Var = (h0) this.f50b;
        int x8 = h0Var.x();
        int g2 = h0Var.g();
        int j9 = h0Var.j(view);
        int z8 = h0Var.z(view);
        g0 g0Var = (g0) this.f51c;
        g0Var.f4577c = x8;
        g0Var.f4578d = g2;
        g0Var.f4579e = j9;
        g0Var.f4580f = z8;
        g0Var.f4576b = 24579;
        return g0Var.a();
    }

    public void S(int i9, int i10) {
        int[] iArr = (int[]) this.f50b;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        K(i11);
        int[] iArr2 = (int[]) this.f50b;
        System.arraycopy(iArr2, i9, iArr2, i11, (iArr2.length - i9) - i10);
        Arrays.fill((int[]) this.f50b, i9, i11, -1);
        ArrayList arrayList = (ArrayList) this.f51c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d0 d0Var = (d0) ((ArrayList) this.f51c).get(size);
            int i12 = d0Var.f4539a;
            if (i12 >= i9) {
                d0Var.f4539a = i12 + i10;
            }
        }
    }

    public void T(int i9, int i10) {
        int[] iArr = (int[]) this.f50b;
        if (iArr == null || i9 >= iArr.length) {
            return;
        }
        int i11 = i9 + i10;
        K(i11);
        int[] iArr2 = (int[]) this.f50b;
        System.arraycopy(iArr2, i11, iArr2, i9, (iArr2.length - i9) - i10);
        int[] iArr3 = (int[]) this.f50b;
        Arrays.fill(iArr3, iArr3.length - i10, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f51c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d0 d0Var = (d0) ((ArrayList) this.f51c).get(size);
            int i12 = d0Var.f4539a;
            if (i12 >= i9) {
                if (i12 < i11) {
                    ((ArrayList) this.f51c).remove(size);
                } else {
                    d0Var.f4539a = i12 - i10;
                }
            }
        }
    }

    public void U(l lVar) {
        C0192c c0192c;
        O0.C c3 = O0.C.f4779c;
        String str = (String) ((F) lVar.f51c).f4797a.get("range");
        O0.n nVar = (O0.n) this.f51c;
        if (str != null) {
            try {
                c3 = O0.C.a(str);
            } catch (C1342E e9) {
                nVar.f4898a.f("SDP format error.", e9);
                return;
            }
        }
        Uri uri = nVar.f4905u;
        AbstractC1484t.d(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            x4.i0 i0Var = ((F) lVar.f51c).f4798b;
            if (i9 < i0Var.f17554d) {
                c0192c = (C0192c) i0Var.get(i9);
                String w9 = s8.k.w(c0192c.f4840j.f4828b);
                w9.getClass();
                switch (w9) {
                    case "MPEG4-GENERIC":
                    case "L8":
                    case "AC3":
                    case "AMR":
                    case "L16":
                    case "VP8":
                    case "VP9":
                    case "H264":
                    case "H265":
                    case "OPUS":
                    case "PCMA":
                    case "PCMU":
                    case "MP4A-LATM":
                    case "AMR-WB":
                    case "MP4V-ES":
                    case "H263-1998":
                    case "H263-2000":
                        O0.w wVar = new O0.w((O0.o) lVar.f50b, c0192c, uri);
                        int i11 = i10 + 1;
                        int e10 = AbstractC1444E.e(objArr.length, i11);
                        if (e10 > objArr.length) {
                            objArr = Arrays.copyOf(objArr, e10);
                        }
                        objArr[i10] = wVar;
                        i10 = i11;
                        break;
                }
                i9++;
            } else {
                x4.i0 B8 = AbstractC1451L.B(i10, objArr);
                boolean isEmpty = B8.isEmpty();
                F0.i iVar = nVar.f4898a;
                if (isEmpty) {
                    iVar.f("No playable track.", null);
                    return;
                }
                iVar.getClass();
                int i12 = 0;
                while (true) {
                    int i13 = B8.f17554d;
                    O0.s sVar = (O0.s) iVar.f2143b;
                    if (i12 >= i13) {
                        E0.x xVar = sVar.f4939t;
                        long j9 = c3.f4781a;
                        long j10 = c3.f4782b;
                        long M8 = AbstractC1527v.M(j10 - j9);
                        O0.v vVar = (O0.v) xVar.f2012b;
                        vVar.f4954y = M8;
                        vVar.f4955z = !(j10 == -9223372036854775807L);
                        vVar.f4947A = j10 == -9223372036854775807L;
                        vVar.f4948B = false;
                        vVar.x();
                        nVar.f4894C = true;
                        return;
                    }
                    O0.r rVar = new O0.r(sVar, (O0.w) B8.get(i12), i12, sVar.f4940u);
                    sVar.f4937e.add(rVar);
                    rVar.f4919b.f(rVar.f4918a.f4915b, sVar.f4935c, 0);
                    i12++;
                }
            }
        }
    }

    public void V() {
        O0.n nVar = (O0.n) this.f51c;
        AbstractC1506a.i(nVar.f4893B == 2);
        nVar.f4893B = 1;
        nVar.f4896E = false;
        long j9 = nVar.f4897F;
        if (j9 != -9223372036854775807L) {
            nVar.e(AbstractC1527v.Y(j9));
        }
    }

    public void W(R.g gVar) {
        int i9 = gVar.f5647b;
        Q.b bVar = (Q.b) this.f51c;
        L5.c cVar = (L5.c) this.f50b;
        if (i9 != 0) {
            bVar.execute(new R.a(cVar, i9, 0));
        } else {
            bVar.execute(new RunnableC0054c(4, cVar, gVar.f5646a));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void X(Context context, XmlResourceParser xmlResourceParser) {
        int eventType;
        E.i iVar;
        E.n nVar = new E.n();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i9 = 0; i9 < attributeCount; i9++) {
            if ("id".equals(xmlResourceParser.getAttributeName(i9))) {
                String attributeValue = xmlResourceParser.getAttributeValue(i9);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlResourceParser.getEventType();
                    iVar = null;
                } catch (IOException e9) {
                    e9.printStackTrace();
                } catch (XmlPullParserException e10) {
                    e10.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        char c3 = 3;
                        if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        c3 = 5;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        c3 = 6;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        c3 = 4;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        c3 = 7;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        c3 = 0;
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
                                    iVar = E.n.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 1:
                                    iVar = E.n.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    iVar.f1693d.f1722a = true;
                                    break;
                                case 2:
                                    iVar = E.n.d(context, Xml.asAttributeSet(xmlResourceParser));
                                    iVar.f1693d.f1727c0 = 1;
                                    break;
                                case 3:
                                    if (iVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    iVar.f1691b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 4:
                                    if (iVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    iVar.f1694e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 5:
                                    if (iVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    iVar.f1693d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 6:
                                    if (iVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    iVar.f1692c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                case 7:
                                    if (iVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                    E.b.a(context, xmlResourceParser, iVar.f1695f);
                                    break;
                            }
                        } else if (eventType != 3) {
                            continue;
                        } else {
                            String name2 = xmlResourceParser.getName();
                            if ("ConstraintSet".equals(name2)) {
                                ((SparseArray) this.f51c).put(identifier, nVar);
                                return;
                            } else if (name2.equalsIgnoreCase("Constraint")) {
                                nVar.f1778c.put(Integer.valueOf(iVar.f1690a), iVar);
                                iVar = null;
                            }
                        }
                    } else {
                        xmlResourceParser.getName();
                    }
                    eventType = xmlResourceParser.next();
                }
                ((SparseArray) this.f51c).put(identifier, nVar);
                return;
            }
        }
    }

    public MotionEvent Y(J j9) {
        PriorityQueue priorityQueue;
        LongSparseArray longSparseArray;
        long j10;
        while (true) {
            priorityQueue = (PriorityQueue) this.f51c;
            boolean isEmpty = priorityQueue.isEmpty();
            longSparseArray = (LongSparseArray) this.f50b;
            j10 = j9.f5057a;
            if (isEmpty || ((Long) priorityQueue.peek()).longValue() >= j10) {
                break;
            }
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j10) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j10);
        longSparseArray.remove(j10);
        return motionEvent;
    }

    public D0.j Z(X x8, int i9) {
        i0 i0Var;
        D0.j jVar;
        C1432j c1432j = (C1432j) this.f50b;
        int d4 = c1432j.d(x8);
        if (d4 >= 0 && (i0Var = (i0) c1432j.j(d4)) != null) {
            int i10 = i0Var.f4594a;
            if ((i10 & i9) != 0) {
                int i11 = i10 & (~i9);
                i0Var.f4594a = i11;
                if (i9 == 4) {
                    jVar = i0Var.f4595b;
                } else {
                    if (i9 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    jVar = i0Var.f4596c;
                }
                if ((i11 & 12) == 0) {
                    c1432j.g(d4);
                    i0Var.f4594a = 0;
                    i0Var.f4595b = null;
                    i0Var.f4596c = null;
                    i0.f4593d.c(i0Var);
                }
                return jVar;
            }
        }
        return null;
    }

    public D5.b a0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(M());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i9 = B.j.e(5)[optInt];
        if (i9 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        String str = i9 == 0 ? " registrationStatus" : StringUtils.EMPTY;
        if (str.isEmpty()) {
            return new D5.b(optString, i9, optString2, optString3, optLong2, optLong, optString4);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void b0() {
        try {
            ((FileLock) this.f51c).release();
            ((FileChannel) this.f50b).close();
        } catch (IOException e9) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e9);
        }
    }

    @Override // H1.C
    public void c(C1521p c1521p) {
        H1.F f9;
        if (c1521p.x() == 0 && (c1521p.x() & 128) != 0) {
            c1521p.K(6);
            int a2 = c1521p.a() / 4;
            int i9 = 0;
            while (true) {
                f9 = (H1.F) this.f51c;
                if (i9 >= a2) {
                    break;
                }
                K k2 = (K) this.f50b;
                c1521p.i(k2.f8279b, 0, 4);
                k2.q(0);
                int i10 = k2.i(16);
                k2.t(3);
                if (i10 == 0) {
                    k2.t(13);
                } else {
                    int i11 = k2.i(13);
                    if (f9.f2531h.get(i11) == null) {
                        f9.f2531h.put(i11, new H1.D(new E(f9, i11)));
                        f9.f2535n++;
                    }
                }
                i9++;
            }
            if (f9.f2524a != 2) {
                f9.f2531h.remove(0);
            }
        }
    }

    public void c0(X x8) {
        i0 i0Var = (i0) ((C1432j) this.f50b).get(x8);
        if (i0Var == null) {
            return;
        }
        i0Var.f4594a &= -2;
    }

    @Override // L0.l
    public void d(Bundle bundle) {
        ((MediaCodec) this.f50b).setParameters(bundle);
    }

    public void d0(X x8) {
        C1429g c1429g = (C1429g) this.f51c;
        int e9 = c1429g.e() - 1;
        while (true) {
            if (e9 < 0) {
                break;
            }
            if (x8 == c1429g.f(e9)) {
                Object[] objArr = c1429g.f17358c;
                Object obj = objArr[e9];
                Object obj2 = AbstractC1430h.f17360a;
                if (obj != obj2) {
                    objArr[e9] = obj2;
                    c1429g.f17356a = true;
                }
            } else {
                e9--;
            }
        }
        i0 i0Var = (i0) ((C1432j) this.f50b).remove(x8);
        if (i0Var != null) {
            i0Var.f4594a = 0;
            i0Var.f4595b = null;
            i0Var.f4596c = null;
            i0.f4593d.c(i0Var);
        }
    }

    @Override // L0.l
    public void e(int i9, B0.c cVar, long j9, int i10) {
        ((MediaCodec) this.f50b).queueSecureInputBuffer(i9, 0, cVar.f249i, j9, i10);
    }

    @Override // L0.l
    public void f(int i9, int i10, long j9, int i11) {
        ((MediaCodec) this.f50b).queueInputBuffer(i9, 0, i10, j9, i11);
    }

    @Override // L0.l
    public void flush() {
        ((MediaCodec) this.f50b).flush();
    }

    @Override // L0.l
    public int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.f50b).dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // L0.l
    public void i(int i9) {
        ((MediaCodec) this.f50b).releaseOutputBuffer(i9, false);
    }

    @Override // a1.s
    public void j() {
        O0.s sVar = (O0.s) this.f51c;
        sVar.f4934b.post(new O0.p(sVar, 0));
    }

    @Override // L0.l
    public void k(int i9) {
        ((MediaCodec) this.f50b).setVideoScalingMode(i9);
    }

    @Override // L0.l
    public MediaFormat n() {
        return ((MediaCodec) this.f50b).getOutputFormat();
    }

    @Override // L0.l
    public void o(Y0.k kVar, Handler handler) {
        ((MediaCodec) this.f50b).setOnFrameRenderedListener(new L0.b(this, kVar, 1), handler);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ac, code lost:
    
        if (P7.p.D(r1, "generic") == false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0266 A[LOOP:1: B:63:0x0260->B:65:0x0266, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // Z6.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(Z6.o call, Z6.q qVar) {
        boolean z8;
        Iterator it;
        int i9;
        switch (this.f49a) {
            case 13:
                kotlin.jvm.internal.k.f(call, "call");
                if (!call.f8214a.equals("getDeviceInfo")) {
                    ((Y6.i) qVar).b();
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("board", Build.BOARD);
                hashMap.put("bootloader", Build.BOOTLOADER);
                String BRAND = Build.BRAND;
                hashMap.put("brand", BRAND);
                String DEVICE = Build.DEVICE;
                hashMap.put("device", DEVICE);
                hashMap.put("display", Build.DISPLAY);
                String FINGERPRINT = Build.FINGERPRINT;
                hashMap.put("fingerprint", FINGERPRINT);
                String HARDWARE = Build.HARDWARE;
                hashMap.put("hardware", HARDWARE);
                hashMap.put("host", Build.HOST);
                hashMap.put("id", Build.ID);
                String MANUFACTURER = Build.MANUFACTURER;
                hashMap.put("manufacturer", MANUFACTURER);
                String MODEL = Build.MODEL;
                hashMap.put("model", MODEL);
                String PRODUCT = Build.PRODUCT;
                hashMap.put("product", PRODUCT);
                String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                hashMap.put("supported32BitAbis", y7.h.K(Arrays.copyOf(strArr, strArr.length)));
                String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
                hashMap.put("supported64BitAbis", y7.h.K(Arrays.copyOf(strArr2, strArr2.length)));
                String[] strArr3 = Build.SUPPORTED_ABIS;
                hashMap.put("supportedAbis", y7.h.K(Arrays.copyOf(strArr3, strArr3.length)));
                hashMap.put("tags", Build.TAGS);
                hashMap.put("type", Build.TYPE);
                kotlin.jvm.internal.k.e(BRAND, "BRAND");
                String str = "unknown";
                if (P7.p.D(BRAND, "generic")) {
                    kotlin.jvm.internal.k.e(DEVICE, "DEVICE");
                    break;
                }
                kotlin.jvm.internal.k.e(FINGERPRINT, "FINGERPRINT");
                if (!P7.p.D(FINGERPRINT, "generic") && !P7.p.D(FINGERPRINT, "unknown")) {
                    kotlin.jvm.internal.k.e(HARDWARE, "HARDWARE");
                    if (!P7.h.E(HARDWARE, "goldfish") && !P7.h.E(HARDWARE, "ranchu")) {
                        kotlin.jvm.internal.k.e(MODEL, "MODEL");
                        if (!P7.h.E(MODEL, "google_sdk") && !P7.h.E(MODEL, "Emulator") && !P7.h.E(MODEL, "Android SDK built for x86")) {
                            kotlin.jvm.internal.k.e(MANUFACTURER, "MANUFACTURER");
                            if (!P7.h.E(MANUFACTURER, "Genymotion")) {
                                kotlin.jvm.internal.k.e(PRODUCT, "PRODUCT");
                                if (!P7.h.E(PRODUCT, "sdk") && !P7.h.E(PRODUCT, "vbox86p") && !P7.h.E(PRODUCT, "emulator") && !P7.h.E(PRODUCT, "simulator")) {
                                    z8 = false;
                                    hashMap.put("isPhysicalDevice", Boolean.valueOf(!z8));
                                    FeatureInfo[] systemAvailableFeatures = ((PackageManager) this.f50b).getSystemAvailableFeatures();
                                    kotlin.jvm.internal.k.e(systemAvailableFeatures, "getSystemAvailableFeatures(...)");
                                    ArrayList arrayList = new ArrayList();
                                    for (FeatureInfo featureInfo : systemAvailableFeatures) {
                                        if (featureInfo.name != null) {
                                            arrayList.add(featureInfo);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(y7.i.L(arrayList));
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(((FeatureInfo) it.next()).name);
                                    }
                                    hashMap.put("systemFeatures", arrayList2);
                                    HashMap hashMap2 = new HashMap();
                                    i9 = Build.VERSION.SDK_INT;
                                    hashMap2.put("baseOS", Build.VERSION.BASE_OS);
                                    hashMap2.put("previewSdkInt", Integer.valueOf(Build.VERSION.PREVIEW_SDK_INT));
                                    hashMap2.put("securityPatch", Build.VERSION.SECURITY_PATCH);
                                    hashMap2.put("codename", Build.VERSION.CODENAME);
                                    hashMap2.put("incremental", Build.VERSION.INCREMENTAL);
                                    hashMap2.put("release", Build.VERSION.RELEASE);
                                    hashMap2.put("sdkInt", Integer.valueOf(i9));
                                    hashMap.put("version", hashMap2);
                                    hashMap.put("isLowRamDevice", Boolean.valueOf(((ActivityManager) this.f51c).isLowRamDevice()));
                                    if (i9 < 26) {
                                        try {
                                            str = Build.getSerial();
                                        } catch (SecurityException unused) {
                                        }
                                        hashMap.put("serialNumber", str);
                                    } else {
                                        hashMap.put("serialNumber", Build.SERIAL);
                                    }
                                    ((Y6.i) qVar).c(hashMap);
                                    return;
                                }
                            }
                        }
                    }
                }
                z8 = true;
                hashMap.put("isPhysicalDevice", Boolean.valueOf(!z8));
                FeatureInfo[] systemAvailableFeatures2 = ((PackageManager) this.f50b).getSystemAvailableFeatures();
                kotlin.jvm.internal.k.e(systemAvailableFeatures2, "getSystemAvailableFeatures(...)");
                ArrayList arrayList3 = new ArrayList();
                while (r9 < r2) {
                }
                ArrayList arrayList22 = new ArrayList(y7.i.L(arrayList3));
                it = arrayList3.iterator();
                while (it.hasNext()) {
                }
                hashMap.put("systemFeatures", arrayList22);
                HashMap hashMap22 = new HashMap();
                i9 = Build.VERSION.SDK_INT;
                hashMap22.put("baseOS", Build.VERSION.BASE_OS);
                hashMap22.put("previewSdkInt", Integer.valueOf(Build.VERSION.PREVIEW_SDK_INT));
                hashMap22.put("securityPatch", Build.VERSION.SECURITY_PATCH);
                hashMap22.put("codename", Build.VERSION.CODENAME);
                hashMap22.put("incremental", Build.VERSION.INCREMENTAL);
                hashMap22.put("release", Build.VERSION.RELEASE);
                hashMap22.put("sdkInt", Integer.valueOf(i9));
                hashMap.put("version", hashMap22);
                hashMap.put("isLowRamDevice", Boolean.valueOf(((ActivityManager) this.f51c).isLowRamDevice()));
                if (i9 < 26) {
                }
                ((Y6.i) qVar).c(hashMap);
                return;
            default:
                kotlin.jvm.internal.k.f(call, "call");
                if (!(call.f8215b instanceof Map)) {
                    throw new IllegalArgumentException("Map arguments expected");
                }
                L6.c cVar = (L6.c) this.f51c;
                cVar.getClass();
                AtomicBoolean atomicBoolean = (AtomicBoolean) cVar.f4347c;
                if (atomicBoolean.compareAndSet(true, false)) {
                    SharePlusPendingIntent.f11497a = StringUtils.EMPTY;
                    atomicBoolean.set(false);
                    cVar.f4346b = (Y6.i) qVar;
                } else {
                    Y6.i iVar = cVar.f4346b;
                    if (iVar != null) {
                        iVar.c("dev.fluttercommunity.plus/share/unavailable");
                    }
                    SharePlusPendingIntent.f11497a = StringUtils.EMPTY;
                    atomicBoolean.set(false);
                    cVar.f4346b = (Y6.i) qVar;
                }
                try {
                    String str2 = call.f8214a;
                    if (str2 != null) {
                        int hashCode = str2.hashCode();
                        C4.k kVar = (C4.k) this.f50b;
                        if (hashCode == -1811378728) {
                            if (str2.equals("shareFiles")) {
                                Object a2 = call.a("paths");
                                kotlin.jvm.internal.k.c(a2);
                                kVar.x((List) a2, (List) call.a("mimeTypes"), (String) call.a("text"), (String) call.a("subject"));
                                return;
                            }
                        } else if (hashCode == -743768819) {
                            if (str2.equals("shareUri")) {
                                Object a4 = call.a("uri");
                                kotlin.jvm.internal.k.d(a4, "null cannot be cast to non-null type kotlin.String");
                                kVar.w((String) a4, null);
                                return;
                            }
                        } else if (hashCode == 109400031 && str2.equals("share")) {
                            Object a6 = call.a("text");
                            kotlin.jvm.internal.k.d(a6, "null cannot be cast to non-null type kotlin.String");
                            kVar.w((String) a6, (String) call.a("subject"));
                            return;
                        }
                    }
                    ((Y6.i) qVar).b();
                    return;
                } catch (Throwable th) {
                    ((AtomicBoolean) cVar.f4347c).set(true);
                    cVar.f4346b = null;
                    ((Y6.i) qVar).a(th, "Share failed", th.getMessage());
                    return;
                }
        }
    }

    @Override // J0.s
    public W0.p p(J0.o oVar, J0.l lVar) {
        ((C1563d) this.f50b).getClass();
        return new l(18, new J0.r(oVar, lVar), (List) this.f51c);
    }

    @Override // L0.l
    public void q() {
        ((MediaCodec) this.f50b).detachOutputSurface();
    }

    @Override // L0.l
    public ByteBuffer r(int i9) {
        return ((MediaCodec) this.f50b).getInputBuffer(i9);
    }

    @Override // L0.l
    public void release() {
        p2.b bVar = (p2.b) this.f51c;
        MediaCodec mediaCodec = (MediaCodec) this.f50b;
        try {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 30 && i9 < 33) {
                mediaCodec.stop();
            }
            if (i9 >= 35 && bVar != null) {
                bVar.A(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && bVar != null) {
                bVar.A(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // L0.l
    public void s(Surface surface) {
        ((MediaCodec) this.f50b).setOutputSurface(surface);
    }

    @Override // A0.g
    public h t() {
        return new m((Context) this.f50b, ((n) this.f51c).t());
    }

    @Override // a1.InterfaceC0359k
    public C0358j u(a1.n nVar, long j9) {
        int a2;
        long j10 = nVar.f8368d;
        int min = (int) Math.min(20000L, nVar.f8367c - j10);
        C1521p c1521p = (C1521p) this.f51c;
        c1521p.G(min);
        nVar.t(c1521p.f17717a, 0, min, false);
        int i9 = -1;
        int i10 = -1;
        long j11 = -9223372036854775807L;
        while (c1521p.a() >= 4) {
            if (H1.y.a(c1521p.f17717a, c1521p.f17718b) != 442) {
                c1521p.K(1);
            } else {
                c1521p.K(4);
                long c3 = H1.z.c(c1521p);
                if (c3 != -9223372036854775807L) {
                    long b9 = ((C1526u) this.f50b).b(c3);
                    if (b9 > j9) {
                        return j11 == -9223372036854775807L ? new C0358j(-1, b9, j10) : new C0358j(0, -9223372036854775807L, j10 + i10);
                    }
                    if (b9 + PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH > j9) {
                        return new C0358j(0, -9223372036854775807L, j10 + c1521p.f17718b);
                    }
                    j11 = b9;
                    i10 = c1521p.f17718b;
                }
                int i11 = c1521p.f17719c;
                if (c1521p.a() >= 10) {
                    c1521p.K(9);
                    int x8 = c1521p.x() & 7;
                    if (c1521p.a() >= x8) {
                        c1521p.K(x8);
                        if (c1521p.a() >= 4) {
                            if (H1.y.a(c1521p.f17717a, c1521p.f17718b) == 443) {
                                c1521p.K(4);
                                int D8 = c1521p.D();
                                if (c1521p.a() < D8) {
                                    c1521p.J(i11);
                                } else {
                                    c1521p.K(D8);
                                }
                            }
                            while (true) {
                                if (c1521p.a() < 4 || (a2 = H1.y.a(c1521p.f17717a, c1521p.f17718b)) == 442 || a2 == 441 || (a2 >>> 8) != 1) {
                                    break;
                                }
                                c1521p.K(4);
                                if (c1521p.a() < 2) {
                                    c1521p.J(i11);
                                    break;
                                }
                                c1521p.J(Math.min(c1521p.f17719c, c1521p.f17718b + c1521p.D()));
                            }
                        } else {
                            c1521p.J(i11);
                        }
                    } else {
                        c1521p.J(i11);
                    }
                } else {
                    c1521p.J(i11);
                }
                i9 = c1521p.f17718b;
            }
        }
        return j11 != -9223372036854775807L ? new C0358j(-2, j11, j10 + i9) : C0358j.f8348d;
    }

    @Override // L0.l
    public ByteBuffer v(int i9) {
        return ((MediaCodec) this.f50b).getOutputBuffer(i9);
    }

    @Override // a1.s
    public I w(int i9, int i10) {
        return (S0.i0) this.f50b;
    }

    @Override // J0.s
    public W0.p x() {
        return new l(18, ((C1563d) this.f50b).x(), (List) this.f51c);
    }

    @Override // x1.l
    public int y() {
        return 1;
    }

    @Override // L0.l
    public void z(int i9, long j9) {
        ((MediaCodec) this.f50b).releaseOutputBuffer(i9, j9);
    }

    public /* synthetic */ l(int i9, boolean z8) {
        this.f49a = i9;
    }

    public l(C4.k kVar, L6.c manager) {
        this.f49a = 17;
        kotlin.jvm.internal.k.f(manager, "manager");
        this.f50b = kVar;
        this.f51c = manager;
    }

    public l(E0.x xVar) {
        this.f49a = 26;
        this.f51c = new J2.D();
        this.f50b = xVar;
    }

    public l(C1526u c1526u) {
        this.f49a = 9;
        this.f50b = c1526u;
        this.f51c = new C1521p();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(Context context, int i9) {
        this(context, new n(0));
        this.f49a = i9;
        switch (i9) {
            case 7:
                this.f50b = context == null ? null : context.getApplicationContext();
                break;
            default:
                break;
        }
    }

    public l(int i9) {
        this.f49a = i9;
        switch (i9) {
            case 8:
                this.f50b = new C1521p();
                this.f51c = new G1.a();
                break;
            case 19:
                this.f50b = new SparseIntArray();
                this.f51c = new SparseIntArray();
                break;
            case 22:
                this.f50b = new C1432j(0);
                this.f51c = new C1429g();
                break;
            case 27:
                this.f50b = new LongSparseArray();
                this.f51c = new PriorityQueue();
                break;
            default:
                this.f50b = new HashMap();
                break;
        }
    }

    public l(Q4.i iVar) {
        this.f49a = 5;
        this.f51c = iVar;
    }

    public l(Context context, n nVar) {
        this.f49a = 0;
        this.f50b = context.getApplicationContext();
        this.f51c = nVar;
    }

    public l(MediaCodec mediaCodec, p2.b bVar) {
        boolean addMediaCodec;
        this.f49a = 16;
        this.f50b = mediaCodec;
        this.f51c = bVar;
        if (Build.VERSION.SDK_INT < 35 || bVar == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) bVar.f14914d;
        if (loudnessCodecController != null) {
            addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            if (!addMediaCodec) {
                return;
            }
        }
        AbstractC1506a.i(((HashSet) bVar.f14912b).add(mediaCodec));
    }

    @Override // a1.s
    public void h(a1.C c3) {
    }

    public l(h0 h0Var) {
        this.f49a = 21;
        this.f50b = h0Var;
        g0 g0Var = new g0();
        g0Var.f4576b = 0;
        this.f51c = g0Var;
    }

    public l(MediaCodec.CryptoInfo cryptoInfo) {
        this.f49a = 2;
        this.f50b = cryptoInfo;
        this.f51c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public l(ArrayList arrayList, ArrayList arrayList2) {
        this.f49a = 14;
        int size = arrayList.size();
        this.f50b = new int[size];
        this.f51c = new float[size];
        for (int i9 = 0; i9 < size; i9++) {
            ((int[]) this.f50b)[i9] = ((Integer) arrayList.get(i9)).intValue();
            ((float[]) this.f51c)[i9] = ((Float) arrayList2.get(i9)).floatValue();
        }
    }

    public l(int i9, int i10) {
        this.f49a = 14;
        this.f50b = new int[]{i9, i10};
        this.f51c = new float[]{0.0f, 1.0f};
    }

    public l(int i9, int i10, int i11) {
        this.f49a = 14;
        this.f50b = new int[]{i9, i10, i11};
        this.f51c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public l(Matcher matcher, String str) {
        this.f49a = 28;
        this.f50b = matcher;
    }

    public l(O0.s sVar, S0.i0 i0Var) {
        this.f49a = 25;
        this.f51c = sVar;
        this.f50b = i0Var;
    }

    public l(O0.n nVar) {
        this.f49a = 23;
        this.f51c = nVar;
        this.f50b = AbstractC1527v.n(null);
    }

    public l(H1.F f9) {
        this.f49a = 10;
        this.f51c = f9;
        this.f50b = new K(new byte[4], 4);
    }

    @Override // H1.C
    public void b(C1526u c1526u, a1.s sVar, H h9) {
    }
}
