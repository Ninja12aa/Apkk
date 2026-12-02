package e3;

import N2.u;
import O2.AbstractC0192d7;
import O2.AbstractC0351t7;
import O2.F6;
import O2.N6;
import O3.y;
import W2.A;
import W2.B;
import W2.D;
import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import com.google.crypto.tink.shaded.protobuf.G;
import d2.InterfaceC0907b;
import e0.AbstractC0916b;
import e3.m;
import f0.AbstractC0932e;
import f3.C0958j;
import f3.w;
import f3.x;
import f5.C0984g;
import g5.C1013g;
import g5.C1024r;
import g5.C1025s;
import g5.InterfaceC1008b;
import g5.InterfaceC1010d;
import g5.InterfaceC1012f;
import g5.InterfaceC1014h;
import g5.InterfaceC1019m;
import h2.C1030a;
import h2.C1031b;
import h2.EnumC1032c;
import i2.InterfaceC1049d;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugins.googlemaps.I0;
import io.flutter.plugins.googlemaps.K0;
import io.flutter.plugins.googlemaps.x0;
import io.flutter.plugins.googlemaps.z0;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.sentry.C1174q;
import io.sentry.android.core.Z;
import j$.util.concurrent.ConcurrentHashMap;
import j3.C1361a;
import j3.C1362b;
import j3.C1363c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;
import k3.C1371b;
import l2.AbstractC1382a;
import m3.C1401a;
import o3.C1498a;
import o4.C1501b;
import o5.AbstractC1507D;
import o5.C1506C;
import o5.C1511H;
import o5.C1516e;
import o5.C1518g;
import o5.EnumC1509F;
import o5.InterfaceC1517f;
import org.xmlpull.v1.XmlPullParserException;
import p5.C1547a;
import p5.C1548b;
import p5.C1549c;
import p5.C1551e;
import q3.C1588i0;
import q3.C1615w0;
import q3.EnumC1613v0;
import q3.EnumC1617x0;
import q3.G0;
import q3.H0;
import q3.X0;
import r2.C1635b;
import r5.InterfaceC1637a;
import s3.C1668a;
import s5.C1686n;
import t5.AbstractC1729h;
import u.C1737A;
import u.RunnableC1762w;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements InterfaceC0907b, InterfaceC1010d, B, InterfaceC1014h, InterfaceC1517f, S5.d, b3.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7335H;

    /* renamed from: L, reason: collision with root package name */
    public Object f7336L;

    /* renamed from: M, reason: collision with root package name */
    public Object f7337M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f7338Q;

    public /* synthetic */ m(int i6) {
        this.f7335H = i6;
    }

    public static Bundle G(Map map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }

    public static final m H(H0 h0) {
        Integer valueOf;
        if (h0.z() > 0) {
            ArrayList arrayList = new ArrayList(h0.z());
            for (G0 g02 : h0.A()) {
                g02.getClass();
                int B6 = g02.B();
                if (g02.C() == X0.RAW) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(B6);
                }
                try {
                    try {
                        AbstractC0924c a6 = l3.k.f11514b.a(l3.q.i(g02.A().B(), g02.A().C(), g02.A().A(), g02.C(), valueOf));
                        int i6 = k.f7333a[g02.D().ordinal()];
                        if (i6 != 1 && i6 != 2 && i6 != 3) {
                            throw new GeneralSecurityException("Unknown key status");
                            break;
                        }
                        arrayList.add(new l(a6));
                    } catch (GeneralSecurityException unused) {
                        arrayList.add(null);
                    }
                } catch (GeneralSecurityException e5) {
                    throw new RuntimeException("Creating a protokey serialization failed", e5);
                }
            }
            return new m(h0, Collections.unmodifiableList(arrayList));
        }
        throw new GeneralSecurityException("empty keyset");
    }

    public static m O(Context context, AttributeSet attributeSet, int[] iArr, int i6) {
        return new m(context, context.obtainStyledAttributes(attributeSet, iArr, i6, 0));
    }

    public static final m Q(g gVar, C1371b c1371b) {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) gVar.f7329b;
        try {
            C1588i0 A6 = C1588i0.A(byteArrayInputStream, C0888p.a());
            byteArrayInputStream.close();
            if (A6.y().size() != 0) {
                try {
                    H0 E6 = H0.E(c1371b.b(A6.y().h(), bArr), C0888p.a());
                    if (E6.z() > 0) {
                        return H(E6);
                    }
                    throw new GeneralSecurityException("empty keyset");
                } catch (G unused) {
                    throw new GeneralSecurityException("invalid keyset, corrupted key material");
                }
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static void V(InterfaceC1012f interfaceC1012f, final m mVar) {
        C1549c c1549c = C1549c.f12368d;
        Object obj = null;
        y yVar = new y((Object) interfaceC1012f, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", (Object) c1549c, obj);
        if (mVar != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b(mVar) { // from class: p5.d

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ m f12370L;

                {
                    this.f12370L = mVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i6) {
                        case 0:
                            m mVar2 = this.f12370L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, mVar2.C((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC0351t7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            m mVar3 = this.f12370L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, mVar3.N((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0351t7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            m mVar4 = this.f12370L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, mVar4.P((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1551e) arrayList5.get(2), (C1547a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0351t7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            m mVar5 = this.f12370L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, mVar5.W());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0351t7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            m mVar6 = this.f12370L;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) mVar6.f7337M).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0351t7.a(th5);
                            }
                            aVar.K(arrayList7);
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", (Object) c1549c, obj);
        if (mVar != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b(mVar) { // from class: p5.d

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ m f12370L;

                {
                    this.f12370L = mVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i7) {
                        case 0:
                            m mVar2 = this.f12370L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, mVar2.C((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC0351t7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            m mVar3 = this.f12370L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, mVar3.N((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0351t7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            m mVar4 = this.f12370L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, mVar4.P((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1551e) arrayList5.get(2), (C1547a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0351t7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            m mVar5 = this.f12370L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, mVar5.W());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0351t7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            m mVar6 = this.f12370L;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) mVar6.f7337M).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0351t7.a(th5);
                            }
                            aVar.K(arrayList7);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", (Object) c1549c, obj);
        if (mVar != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b(mVar) { // from class: p5.d

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ m f12370L;

                {
                    this.f12370L = mVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i8) {
                        case 0:
                            m mVar2 = this.f12370L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, mVar2.C((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC0351t7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            m mVar3 = this.f12370L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, mVar3.N((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0351t7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            m mVar4 = this.f12370L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, mVar4.P((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1551e) arrayList5.get(2), (C1547a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0351t7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            m mVar5 = this.f12370L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, mVar5.W());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0351t7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            m mVar6 = this.f12370L;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) mVar6.f7337M).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0351t7.a(th5);
                            }
                            aVar.K(arrayList7);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        y yVar4 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", (Object) c1549c, obj);
        if (mVar != null) {
            final int i9 = 3;
            yVar4.J(new InterfaceC1008b(mVar) { // from class: p5.d

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ m f12370L;

                {
                    this.f12370L = mVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i9) {
                        case 0:
                            m mVar2 = this.f12370L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, mVar2.C((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC0351t7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            m mVar3 = this.f12370L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, mVar3.N((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0351t7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            m mVar4 = this.f12370L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, mVar4.P((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1551e) arrayList5.get(2), (C1547a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0351t7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            m mVar5 = this.f12370L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, mVar5.W());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0351t7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            m mVar6 = this.f12370L;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) mVar6.f7337M).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0351t7.a(th5);
                            }
                            aVar.K(arrayList7);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
        y yVar5 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", (Object) c1549c, obj);
        if (mVar != null) {
            final int i10 = 4;
            yVar5.J(new InterfaceC1008b(mVar) { // from class: p5.d

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ m f12370L;

                {
                    this.f12370L = mVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i10) {
                        case 0:
                            m mVar2 = this.f12370L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, mVar2.C((String) ((ArrayList) obj2).get(0)));
                            } catch (Throwable th) {
                                arrayList = AbstractC0351t7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            m mVar3 = this.f12370L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            try {
                                arrayList2.add(0, mVar3.N((String) arrayList3.get(0), (Map) arrayList3.get(1), (Boolean) arrayList3.get(2)));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0351t7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            m mVar4 = this.f12370L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            try {
                                arrayList4.add(0, mVar4.P((String) arrayList5.get(0), (Boolean) arrayList5.get(1), (C1551e) arrayList5.get(2), (C1547a) arrayList5.get(3)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0351t7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            m mVar5 = this.f12370L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, mVar5.W());
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0351t7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            m mVar6 = this.f12370L;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                ((Context) mVar6.f7337M).sendBroadcast(new Intent("close action"));
                                arrayList7.add(0, null);
                            } catch (Throwable th5) {
                                arrayList7 = AbstractC0351t7.a(th5);
                            }
                            aVar.K(arrayList7);
                            return;
                    }
                }
            });
        } else {
            yVar5.J(null);
        }
    }

    public m3.d A() {
        Integer num = (Integer) this.f7337M;
        if (num != null) {
            if (((Integer) this.f7338Q) != null) {
                if (((m3.c) this.f7336L) != null) {
                    return new m3.d(num.intValue(), ((Integer) this.f7338Q).intValue(), (m3.c) this.f7336L);
                }
                throw new GeneralSecurityException("variant not set");
            }
            throw new GeneralSecurityException("tag size not set");
        }
        throw new GeneralSecurityException("key size not set");
    }

    public m3.j B() {
        C1174q c1174q;
        C1668a a6;
        m3.l lVar = (m3.l) this.f7337M;
        if (lVar != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (lVar.f11739b == ((C1668a) c1174q.f10241H).f12805a.length) {
                m3.c cVar = lVar.f11741d;
                m3.c cVar2 = m3.c.f11724o;
                if (cVar != cVar2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (cVar != cVar2 || ((Integer) this.f7336L) == null) {
                    if (cVar == cVar2) {
                        a6 = C1668a.a(new byte[0]);
                    } else if (cVar != m3.c.f11723n && cVar != m3.c.f11722m) {
                        if (cVar == m3.c.f11721l) {
                            a6 = C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                        } else {
                            throw new IllegalStateException("Unknown HmacParameters.Variant: " + ((m3.l) this.f7337M).f11741d);
                        }
                    } else {
                        a6 = C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    }
                    return new m3.j((m3.l) this.f7337M, a6);
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public Boolean C(String str) {
        String shortString;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName resolveActivity = intent.resolveActivity(((Context) ((Z) this.f7338Q).f9036L).getPackageManager());
        if (resolveActivity == null) {
            shortString = null;
        } else {
            shortString = resolveActivity.toShortString();
        }
        if (shortString == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString));
    }

    public SharedPreferences D(C1518g c1518g) {
        Context context = (Context) this.f7338Q;
        String str = c1518g.f12252a;
        if (str == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
            G5.i.c(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(str, 0);
        G5.i.c(sharedPreferences2);
        return sharedPreferences2;
    }

    public void E(int i6, io.flutter.view.f fVar) {
        ((FlutterJNI) this.f7338Q).dispatchSemanticsAction(i6, fVar);
    }

    public void F(int i6, io.flutter.view.f fVar, Serializable serializable) {
        ((FlutterJNI) this.f7338Q).dispatchSemanticsAction(i6, fVar, serializable);
    }

    public ColorStateList I(int i6) {
        int resourceId;
        ColorStateList a6;
        TypedArray typedArray = (TypedArray) this.f7338Q;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0 && (a6 = AbstractC0192d7.a((Context) this.f7337M, resourceId)) != null) {
            return a6;
        }
        return typedArray.getColorStateList(i6);
    }

    public Drawable J(int i6) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f7338Q;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0) {
            return AbstractC0192d7.b((Context) this.f7337M, resourceId);
        }
        return typedArray.getDrawable(i6);
    }

    public Typeface K(int i6, int i7, E4.b bVar) {
        E4.b bVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.f7338Q).getResourceId(i6, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.f7336L) == null) {
                this.f7336L = new TypedValue();
            }
            Context context = (Context) this.f7337M;
            TypedValue typedValue = (TypedValue) this.f7336L;
            ThreadLocal threadLocal = e0.j.f7288a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        bVar.a();
                        return null;
                    }
                    int i8 = typedValue.assetCookie;
                    Y.j jVar = AbstractC0932e.f7373b;
                    Typeface typeface = (Typeface) jVar.a(AbstractC0932e.b(resources, resourceId, charSequence2, i8, i7));
                    int i9 = 3;
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new U1.y(bVar, i9, typeface));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            e0.d d6 = AbstractC0916b.d(resources.getXml(resourceId), resources);
                            if (d6 == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    bVar.a();
                                    return null;
                                } catch (IOException e5) {
                                    iOException = e5;
                                    bVar2 = bVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    bVar2.a();
                                    return null;
                                } catch (XmlPullParserException e6) {
                                    xmlPullParserException = e6;
                                    bVar2 = bVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    bVar2.a();
                                    return null;
                                }
                            }
                            try {
                                return AbstractC0932e.a(context, d6, resources, resourceId, charSequence2, typedValue.assetCookie, i7, bVar);
                            } catch (IOException e7) {
                                e = e7;
                                bVar2 = bVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                bVar2.a();
                                return null;
                            } catch (XmlPullParserException e8) {
                                e = e8;
                                bVar2 = bVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                bVar2.a();
                                return null;
                            }
                        }
                        bVar2 = bVar;
                        try {
                            int i10 = typedValue.assetCookie;
                            Typeface e9 = AbstractC0932e.f7372a.e(context, resources, resourceId, charSequence2, i7);
                            if (e9 != null) {
                                jVar.b(AbstractC0932e.b(resources, resourceId, charSequence2, i10, i7), e9);
                            }
                            if (e9 != null) {
                                new Handler(Looper.getMainLooper()).post(new U1.y(bVar2, i9, e9));
                            } else {
                                bVar2.a();
                            }
                            return e9;
                        } catch (IOException e10) {
                            e = e10;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            bVar2.a();
                            return null;
                        } catch (XmlPullParserException e11) {
                            e = e11;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            bVar2.a();
                            return null;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        bVar2 = bVar;
                    } catch (XmlPullParserException e13) {
                        e = e13;
                        bVar2 = bVar;
                    }
                } else {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    /* JADX WARN: Type inference failed for: r3v0, types: [H.i, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object L(Class cls) {
        Class cls2;
        Object obj;
        Object obj2;
        AtomicReference atomicReference = s.f7349a;
        try {
            cls2 = l3.j.f11512b.a(cls);
        } catch (GeneralSecurityException unused) {
            cls2 = null;
        }
        if (cls2 != null) {
            List list = (List) this.f7338Q;
            H0 h0 = (H0) this.f7337M;
            int i6 = t.f7353a;
            int B6 = h0.B();
            int i7 = 0;
            boolean z3 = false;
            boolean z4 = true;
            for (G0 g02 : h0.A()) {
                if (g02.D() == EnumC1617x0.ENABLED) {
                    if (g02.E()) {
                        if (g02.C() != X0.UNKNOWN_PREFIX) {
                            if (g02.D() != EnumC1617x0.UNKNOWN_STATUS) {
                                if (g02.B() == B6) {
                                    if (!z3) {
                                        z3 = true;
                                    } else {
                                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                                    }
                                }
                                if (g02.A().A() != EnumC1613v0.ASYMMETRIC_PUBLIC) {
                                    z4 = false;
                                }
                                i7++;
                            } else {
                                throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(g02.B())));
                            }
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(g02.B())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(g02.B())));
                    }
                }
            }
            if (i7 != 0) {
                if (!z3 && !z4) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                ?? obj3 = new Object();
                obj3.f1327L = new ConcurrentHashMap();
                obj3.f1328M = new ArrayList();
                obj3.f1326H = cls2;
                obj3.f1330X = C1498a.f12188b;
                C1498a c1498a = (C1498a) this.f7336L;
                if (((ConcurrentHashMap) obj3.f1327L) != null) {
                    obj3.f1330X = c1498a;
                    for (int i8 = 0; i8 < h0.z(); i8++) {
                        G0 y2 = h0.y(i8);
                        if (y2.D().equals(EnumC1617x0.ENABLED)) {
                            try {
                                C1615w0 A6 = y2.A();
                                AtomicReference atomicReference2 = s.f7349a;
                                obj = s.c(A6.B(), A6.C(), cls2);
                            } catch (GeneralSecurityException e5) {
                                if (!e5.getMessage().contains("No key manager found for key type ") && !e5.getMessage().contains(" not supported by key manager of type ")) {
                                    throw e5;
                                }
                                obj = null;
                            }
                            if (list.get(i8) != null) {
                                try {
                                    obj2 = s.b(((l) list.get(i8)).f7334a, cls2);
                                } catch (GeneralSecurityException unused2) {
                                }
                                if (obj2 != null && obj == null) {
                                    throw new GeneralSecurityException("Unable to get primitive " + cls2 + " for key of type " + y2.A().B());
                                }
                                if (y2.B() != h0.B()) {
                                    obj3.a(obj2, obj, y2, true);
                                } else {
                                    obj3.a(obj2, obj, y2, false);
                                }
                            }
                            obj2 = null;
                            if (obj2 != null) {
                            }
                            if (y2.B() != h0.B()) {
                            }
                        }
                    }
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj3.f1327L;
                    if (concurrentHashMap != null) {
                        p pVar = (p) obj3.f1329Q;
                        C1498a c1498a2 = (C1498a) obj3.f1330X;
                        Class cls3 = (Class) obj3.f1326H;
                        m mVar = new m(concurrentHashMap, pVar, c1498a2, cls3);
                        obj3.f1327L = null;
                        AtomicReference atomicReference3 = s.f7349a;
                        HashMap hashMap = ((l3.p) l3.j.f11512b.f11513a.get()).f11523b;
                        if (hashMap.containsKey(cls)) {
                            r rVar = (r) hashMap.get(cls);
                            if (cls3.equals(rVar.a()) && rVar.a().equals(cls3)) {
                                return rVar.b(mVar);
                            }
                            throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
                        }
                        throw new GeneralSecurityException("No wrapper found for " + cls);
                    }
                    throw new IllegalStateException("build cannot be called twice");
                }
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
    }

    public List M(byte[] bArr) {
        List list = (List) ((ConcurrentMap) this.f7337M).get(new q(bArr));
        if (list != null) {
            return list;
        }
        return Collections.EMPTY_LIST;
    }

    public Boolean N(String str, Map map, Boolean bool) {
        if (((Activity) this.f7336L) != null) {
            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", G(map));
            if (bool.booleanValue() && Build.VERSION.SDK_INT >= 30) {
                putExtra.addFlags(RecognitionOptions.UPC_E);
            }
            try {
                ((Activity) this.f7336L).startActivity(putExtra);
                return Boolean.TRUE;
            } catch (ActivityNotFoundException unused) {
                return Boolean.FALSE;
            }
        }
        throw new C1548b();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0067. Please report as an issue. */
    public Boolean P(String str, Boolean bool, C1551e c1551e, C1547a c1547a) {
        if (((Activity) this.f7336L) != null) {
            Bundle G4 = G(c1551e.f12373c);
            if (bool.booleanValue()) {
                Iterator it = c1551e.f12373c.keySet().iterator();
                while (true) {
                    char c6 = 3;
                    if (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
                        lowerCase.getClass();
                        switch (lowerCase.hashCode()) {
                            case -1423461112:
                                if (lowerCase.equals("accept")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                            case -1229727188:
                                if (lowerCase.equals("content-language")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case 785670158:
                                if (lowerCase.equals("content-type")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case 802785917:
                                if (lowerCase.equals("accept-language")) {
                                    break;
                                }
                                break;
                        }
                        c6 = 65535;
                        switch (c6) {
                        }
                    } else {
                        Uri parse = Uri.parse(str);
                        Activity activity = (Activity) this.f7336L;
                        C0984g c0984g = new C0984g(3);
                        ((Intent) c0984g.f7542b).putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", c1547a.f12366a.booleanValue() ? 1 : 0);
                        io.sentry.util.q a6 = c0984g.a();
                        Intent intent = (Intent) a6.f10417L;
                        intent.putExtra("com.android.browser.headers", G4);
                        try {
                            intent.setData(parse);
                            activity.startActivity(intent, (Bundle) a6.f10418M);
                            return Boolean.TRUE;
                        } catch (ActivityNotFoundException unused) {
                        }
                    }
                }
            }
            Activity activity2 = (Activity) this.f7336L;
            boolean booleanValue = c1551e.f12371a.booleanValue();
            boolean booleanValue2 = c1551e.f12372b.booleanValue();
            int i6 = WebViewActivity.f8353X;
            try {
                ((Activity) this.f7336L).startActivity(new Intent(activity2, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", booleanValue).putExtra("enableDomStorage", booleanValue2).putExtra("com.android.browser.headers", G4));
                return Boolean.TRUE;
            } catch (ActivityNotFoundException unused2) {
                return Boolean.FALSE;
            }
        }
        throw new C1548b();
    }

    public void R() {
        ((TypedArray) this.f7338Q).recycle();
    }

    public void S(b2.i iVar, int i6, boolean z3) {
        Long l4;
        C1030a c1030a = (C1030a) this.f7336L;
        Context context = (Context) this.f7337M;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = iVar.f6206a;
        String str2 = iVar.f6206a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        Y1.d dVar = iVar.f6208c;
        adler32.update(allocate.putInt(AbstractC1382a.a(dVar)).array());
        byte[] bArr = iVar.f6207b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z3) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i7 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i7 >= i6) {
                        F6.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", iVar);
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((i2.h) ((InterfaceC1049d) this.f7338Q)).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(AbstractC1382a.a(dVar))});
        try {
            if (rawQuery.moveToNext()) {
                l4 = Long.valueOf(rawQuery.getLong(0));
            } else {
                l4 = 0L;
            }
            rawQuery.close();
            long longValue = l4.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(c1030a.a(dVar, longValue, i6));
            Set set = ((C1031b) c1030a.f7655b.get(dVar)).f7658c;
            if (set.contains(EnumC1032c.NETWORK_UNMETERED)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC1032c.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC1032c.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i6);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt("priority", AbstractC1382a.a(dVar));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {iVar, Integer.valueOf(value), Long.valueOf(c1030a.a(dVar, longValue, i6)), l4, Integer.valueOf(i6)};
            String c6 = F6.c("JobInfoScheduler");
            if (Log.isLoggable(c6, 3)) {
                Log.d(c6, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public void T(int i6) {
        if (i6 != 16 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i6 * 8)));
        }
        this.f7337M = Integer.valueOf(i6);
    }

    public void U(InterfaceC1014h interfaceC1014h) {
        m mVar;
        String str = (String) this.f7338Q;
        InterfaceC1012f interfaceC1012f = (InterfaceC1012f) this.f7337M;
        if (interfaceC1014h == null) {
            mVar = null;
        } else {
            mVar = new m(this, interfaceC1014h);
        }
        interfaceC1012f.a(str, mVar);
    }

    public Boolean W() {
        List list;
        String str;
        Context context = (Context) this.f7337M;
        List list2 = Collections.EMPTY_LIST;
        PackageManager packageManager = context.getPackageManager();
        if (list2 == null) {
            list = new ArrayList();
        } else {
            list = list2;
        }
        boolean z3 = false;
        ResolveInfo resolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveActivity != null) {
            String str2 = resolveActivity.activityInfo.packageName;
            ArrayList arrayList = new ArrayList(list.size() + 1);
            arrayList.add(str2);
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            list = arrayList;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                str = (String) it.next();
                intent.setPackage(str);
                if (packageManager.resolveService(intent, 0) != null) {
                    break;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 30) {
                    Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
                }
                str = null;
            }
        }
        if (str != null) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    @Override // o5.InterfaceC1517f
    public C1511H a(String str, C1518g c1518g) {
        SharedPreferences D4 = D(c1518g);
        if (!D4.contains(str)) {
            return null;
        }
        String string = D4.getString(str, "");
        G5.i.c(string);
        if (O5.p.g(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new C1511H(string, EnumC1509F.JSON_ENCODED);
        }
        if (O5.p.g(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            return new C1511H(null, EnumC1509F.PLATFORM_ENCODED);
        }
        return new C1511H(null, EnumC1509F.UNEXPECTED_STRING);
    }

    @Override // o5.InterfaceC1517f
    public void b(List list, C1518g c1518g) {
        Set set;
        SharedPreferences D4 = D(c1518g);
        SharedPreferences.Editor edit = D4.edit();
        G5.i.e("edit(...)", edit);
        Map<String, ?> all = D4.getAll();
        G5.i.e("getAll(...)", all);
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            Object obj = all.get(str);
            if (list != null) {
                set = AbstractC1729h.A(list);
            } else {
                set = null;
            }
            if (AbstractC1507D.b(str, obj, set)) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        G5.i.e("iterator(...)", it);
        while (it.hasNext()) {
            Object next = it.next();
            G5.i.e("next(...)", next);
            edit.remove((String) next);
        }
        edit.apply();
    }

    @Override // o5.InterfaceC1517f
    public void c(String str, double d6, C1518g c1518g) {
        D(c1518g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d6).apply();
    }

    @Override // o5.InterfaceC1517f
    public void d(String str, String str2, C1518g c1518g) {
        D(c1518g).edit().putString(str, str2).apply();
    }

    @Override // o5.InterfaceC1517f
    public Long e(String str, C1518g c1518g) {
        long j;
        SharedPreferences D4 = D(c1518g);
        if (D4.contains(str)) {
            try {
                j = D4.getLong(str, 0L);
            } catch (ClassCastException unused) {
                j = D4.getInt(str, 0);
            }
            return Long.valueOf(j);
        }
        return null;
    }

    @Override // o5.InterfaceC1517f
    public void f(String str, long j, C1518g c1518g) {
        D(c1518g).edit().putLong(str, j).apply();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [io.flutter.plugins.googlemaps.t0, java.lang.Object] */
    @Override // W2.B
    public W2.y g(int i6, int i7, int i8) {
        K0 k02 = new K0(this, i6, i7, i8);
        int i9 = k02.f8052c;
        W2.y yVar = B.f4819S;
        int i10 = k02.f8050a;
        Long valueOf = Long.valueOf(i10);
        int i11 = k02.f8051b;
        Long valueOf2 = Long.valueOf(i11);
        ?? obj = new Object();
        obj.f8267a = valueOf;
        obj.f8268b = valueOf2;
        ((Handler) this.f7336L).post(new U1.y(k02, 5, (Object) obj));
        try {
            ((CountDownLatch) k02.f8053d).await();
        } catch (InterruptedException e5) {
            Log.e("TileProviderController", String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i9)), e5);
        }
        try {
            x0 x0Var = (x0) k02.f8054e;
            if (x0Var == null) {
                Log.e("TileProviderController", String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i9)));
                return yVar;
            }
            return new W2.y(x0Var.f8307c, x0Var.f8305a.intValue(), x0Var.f8306b.intValue());
        } catch (Exception e6) {
            Log.e("TileProviderController", "Can't parse tile data", e6);
            return yVar;
        }
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new m((Context) ((InterfaceC1637a) this.f7337M).get(), (InterfaceC1049d) ((InterfaceC1637a) this.f7338Q).get(), (C1030a) ((C1501b) this.f7336L).get(), 10);
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        C1635b c1635b = (C1635b) this.f7337M;
        String str = (String) this.f7338Q;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f7336L;
        synchronized (c1635b.f12493a) {
            c1635b.f12493a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // o5.InterfaceC1517f
    public List i(List list, C1518g c1518g) {
        Set set;
        Map<String, ?> all = D(c1518g).getAll();
        G5.i.e("getAll(...)", all);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            G5.i.e("<get-key>(...)", key);
            String str = key;
            Object value = entry.getValue();
            if (list != null) {
                set = AbstractC1729h.A(list);
            } else {
                set = null;
            }
            if (AbstractC1507D.b(str, value, set)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC1729h.x(linkedHashMap.keySet());
    }

    @Override // o5.InterfaceC1517f
    public void j(String str, String str2, C1518g c1518g) {
        D(c1518g).edit().putString(str, str2).apply();
    }

    @Override // S5.d
    public Object k(S5.e eVar, v5.e eVar2) {
        Object k6 = ((S5.d) this.f7337M).k(new S5.l(eVar, (v0.c) this.f7338Q, (C1506C) this.f7336L), eVar2);
        if (k6 == EnumC1877a.COROUTINE_SUSPENDED) {
            return k6;
        }
        return C1686n.f12852a;
    }

    @Override // o5.InterfaceC1517f
    public Map l(List list, C1518g c1518g) {
        Set set;
        Object value;
        Map<String, ?> all = D(c1518g).getAll();
        G5.i.e("getAll(...)", all);
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value2 = entry.getValue();
            if (list != null) {
                set = AbstractC1729h.A(list);
            } else {
                set = null;
            }
            if (AbstractC1507D.b(key, value2, set) && (value = entry.getValue()) != null) {
                String key2 = entry.getKey();
                Object c6 = AbstractC1507D.c(value, (u) this.f7336L);
                G5.i.d("null cannot be cast to non-null type kotlin.Any", c6);
                hashMap.put(key2, c6);
            }
        }
        return hashMap;
    }

    @Override // o5.InterfaceC1517f
    public void m(String str, List list, C1518g c1518g) {
        D(c1518g).edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(((u) this.f7336L).b(list))).apply();
    }

    @Override // g5.InterfaceC1014h
    public void n(Object obj, C1013g c1013g) {
        if (((Context) this.f7338Q) == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        O3.B b6 = new O3.B(1, c1013g);
        this.f7336L = b6;
        d0.c.c((Context) this.f7338Q, b6, intentFilter);
    }

    @Override // o5.InterfaceC1517f
    public void o(String str, boolean z3, C1518g c1518g) {
        D(c1518g).edit().putBoolean(str, z3).apply();
    }

    @Override // g5.InterfaceC1014h
    public void onCancel() {
        O3.B b6;
        Context context = (Context) this.f7338Q;
        if (context != null && (b6 = (O3.B) this.f7336L) != null) {
            context.unregisterReceiver(b6);
        }
    }

    @Override // o5.InterfaceC1517f
    public ArrayList p(String str, C1518g c1518g) {
        List list;
        SharedPreferences D4 = D(c1518g);
        if (D4.contains(str)) {
            String string = D4.getString(str, "");
            G5.i.c(string);
            if (O5.p.g(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !O5.p.g(string, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && (list = (List) AbstractC1507D.c(D4.getString(str, ""), (u) this.f7336L)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            return null;
        }
        return null;
    }

    @Override // o5.InterfaceC1517f
    public Double q(String str, C1518g c1518g) {
        SharedPreferences D4 = D(c1518g);
        if (D4.contains(str)) {
            Object c6 = AbstractC1507D.c(D4.getString(str, ""), (u) this.f7336L);
            G5.i.d("null cannot be cast to non-null type kotlin.Double", c6);
            return (Double) c6;
        }
        return null;
    }

    @Override // o5.InterfaceC1517f
    public Boolean r(String str, C1518g c1518g) {
        SharedPreferences D4 = D(c1518g);
        if (D4.contains(str)) {
            return Boolean.valueOf(D4.getBoolean(str, true));
        }
        return null;
    }

    @Override // o5.InterfaceC1517f
    public String s(String str, C1518g c1518g) {
        SharedPreferences D4 = D(c1518g);
        if (D4.contains(str)) {
            return D4.getString(str, "");
        }
        return null;
    }

    @Override // g5.InterfaceC1010d
    public void t(ByteBuffer byteBuffer, X4.f fVar) {
        AtomicReference atomicReference = (AtomicReference) this.f7338Q;
        InterfaceC1014h interfaceC1014h = (InterfaceC1014h) this.f7337M;
        m mVar = (m) this.f7336L;
        String str = (String) mVar.f7338Q;
        InterfaceC1019m interfaceC1019m = (InterfaceC1019m) mVar.f7336L;
        MethodCall d6 = interfaceC1019m.d(byteBuffer);
        String str2 = d6.f7810a;
        Object obj = d6.f7811b;
        if (str2.equals("listen")) {
            C1013g c1013g = new C1013g(this);
            if (((C1013g) atomicReference.getAndSet(c1013g)) != null) {
                try {
                    interfaceC1014h.onCancel();
                } catch (RuntimeException e5) {
                    Log.e("EventChannel#" + str, "Failed to close existing event stream", e5);
                }
            }
            try {
                interfaceC1014h.n(obj, c1013g);
                fVar.a(interfaceC1019m.a(null));
                return;
            } catch (RuntimeException e6) {
                atomicReference.set(null);
                Log.e("EventChannel#" + str, "Failed to open event stream", e6);
                fVar.a(interfaceC1019m.c("error", e6.getMessage(), null));
                return;
            }
        }
        if (str2.equals("cancel")) {
            if (((C1013g) atomicReference.getAndSet(null)) != null) {
                try {
                    interfaceC1014h.onCancel();
                    fVar.a(interfaceC1019m.a(null));
                    return;
                } catch (RuntimeException e7) {
                    Log.e("EventChannel#" + str, "Failed to close event stream", e7);
                    fVar.a(interfaceC1019m.c("error", e7.getMessage(), null));
                    return;
                }
            }
            fVar.a(interfaceC1019m.c("error", "No active stream to cancel", null));
            return;
        }
        fVar.a(null);
    }

    public String toString() {
        switch (this.f7335H) {
            case 0:
                return t.a((H0) this.f7337M).toString();
            default:
                return super.toString();
        }
    }

    public void u(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z0 z0Var = (z0) it.next();
            A2.f fVar = new A2.f(29);
            String l4 = N6.l(z0Var, fVar);
            m mVar = new m((V0.a) this.f7338Q, l4);
            A a6 = (A) fVar.f35L;
            a6.f4814H = new D(a6, mVar);
            ((HashMap) this.f7337M).put(l4, new I0(((io.sentry.internal.debugmeta.b) this.f7336L).d(a6)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [f3.n, java.lang.Object] */
    public f3.n v() {
        C1174q c1174q;
        f3.o oVar = (f3.o) this.f7337M;
        if (oVar != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (oVar.f7464b == ((C1668a) c1174q.f10241H).f12805a.length) {
                C0958j c0958j = oVar.f7467e;
                C0958j c0958j2 = C0958j.f7438m;
                if (c0958j != c0958j2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (c0958j != c0958j2 || ((Integer) this.f7336L) == null) {
                    if (c0958j == c0958j2) {
                        C1668a.a(new byte[0]);
                    } else if (c0958j == C0958j.f7437l) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    } else if (c0958j == C0958j.f7436k) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                    } else {
                        throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + ((f3.o) this.f7337M).f7467e);
                    }
                    return new Object();
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, f3.s] */
    public f3.s w() {
        C1174q c1174q;
        f3.t tVar = (f3.t) this.f7337M;
        if (tVar != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (tVar.f7474b == ((C1668a) c1174q.f10241H).f12805a.length) {
                C0958j c0958j = tVar.f7477e;
                C0958j c0958j2 = C0958j.f7441p;
                if (c0958j != c0958j2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (c0958j != c0958j2 || ((Integer) this.f7336L) == null) {
                    if (c0958j == c0958j2) {
                        C1668a.a(new byte[0]);
                    } else if (c0958j == C0958j.f7440o) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    } else if (c0958j == C0958j.f7439n) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                    } else {
                        throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + ((f3.t) this.f7337M).f7477e);
                    }
                    return new Object();
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [f3.w, java.lang.Object] */
    public w x() {
        C1174q c1174q;
        x xVar = (x) this.f7337M;
        if (xVar != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (xVar.f7483b == ((C1668a) c1174q.f10241H).f12805a.length) {
                C0958j c0958j = xVar.f7484c;
                C0958j c0958j2 = C0958j.f7444s;
                if (c0958j != c0958j2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (c0958j != c0958j2 || ((Integer) this.f7336L) == null) {
                    if (c0958j == c0958j2) {
                        C1668a.a(new byte[0]);
                    } else if (c0958j == C0958j.f7443r) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    } else if (c0958j == C0958j.f7442q) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                    } else {
                        throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + ((x) this.f7337M).f7484c);
                    }
                    return new Object();
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, j3.a] */
    public C1361a y() {
        C1174q c1174q;
        C1363c c1363c = (C1363c) this.f7337M;
        if (c1363c != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (c1363c.f11363b == ((C1668a) c1174q.f10241H).f12805a.length) {
                C1362b c1362b = c1363c.f11364c;
                C1362b c1362b2 = C1362b.f11361d;
                if (c1362b != c1362b2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (c1362b != c1362b2 || ((Integer) this.f7336L) == null) {
                    if (c1362b == c1362b2) {
                        C1668a.a(new byte[0]);
                    } else if (c1362b == C1362b.f11360c) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    } else if (c1362b == C1362b.f11359b) {
                        C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                    } else {
                        throw new IllegalStateException("Unknown AesSivParameters.Variant: " + ((C1363c) this.f7337M).f11364c);
                    }
                    return new Object();
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new IllegalArgumentException("Cannot build without parameters and/or key material");
    }

    public C1401a z() {
        C1174q c1174q;
        C1668a a6;
        m3.d dVar = (m3.d) this.f7337M;
        if (dVar != null && (c1174q = (C1174q) this.f7338Q) != null) {
            if (dVar.f11727b == ((C1668a) c1174q.f10241H).f12805a.length) {
                m3.c cVar = dVar.f11729d;
                m3.c cVar2 = m3.c.f11716f;
                if (cVar != cVar2 && ((Integer) this.f7336L) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (cVar != cVar2 || ((Integer) this.f7336L) == null) {
                    if (cVar == cVar2) {
                        a6 = C1668a.a(new byte[0]);
                    } else if (cVar != m3.c.f11715e && cVar != m3.c.f11714d) {
                        if (cVar == m3.c.f11713c) {
                            a6 = C1668a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f7336L).intValue()).array());
                        } else {
                            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + ((m3.d) this.f7337M).f11729d);
                        }
                    } else {
                        a6 = C1668a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f7336L).intValue()).array());
                    }
                    return new C1401a((m3.d) this.f7337M, a6);
                }
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, int i6) {
        this.f7335H = i6;
        this.f7337M = obj;
        this.f7338Q = obj2;
        this.f7336L = obj3;
    }

    public m(V0.a aVar) {
        this.f7335H = 11;
        this.f7337M = new HashMap();
        this.f7338Q = aVar;
    }

    public m(V0.a aVar, String str) {
        this.f7335H = 12;
        this.f7336L = new Handler(Looper.getMainLooper());
        this.f7337M = str;
        this.f7338Q = aVar;
    }

    public m(InterfaceC1012f interfaceC1012f, String str) {
        this.f7335H = 9;
        C1025s c1025s = C1025s.f7650a;
        this.f7337M = interfaceC1012f;
        this.f7338Q = str;
        this.f7336L = c1025s;
    }

    public m(Context context) {
        this.f7335H = 26;
        Z z3 = new Z(22, context);
        this.f7337M = context;
        this.f7338Q = z3;
    }

    public m(Context context, TypedArray typedArray) {
        this.f7335H = 22;
        this.f7337M = context;
        this.f7338Q = typedArray;
    }

    public m(Runnable runnable) {
        this.f7335H = 23;
        this.f7338Q = new CopyOnWriteArrayList();
        this.f7336L = new HashMap();
        this.f7337M = runnable;
    }

    public m(X4.b bVar, FlutterJNI flutterJNI) {
        this.f7335H = 5;
        A.j jVar = new A.j(26, this);
        y yVar = new y((Object) bVar, "flutter/accessibility", (Object) C1024r.f7647a, (Object) null);
        this.f7337M = yVar;
        yVar.J(jVar);
        this.f7338Q = flutterJNI;
    }

    public m() {
        this.f7335H = 6;
        this.f7337M = new ConcurrentLinkedQueue();
    }

    public m(m mVar, InterfaceC1014h interfaceC1014h) {
        this.f7335H = 8;
        this.f7336L = mVar;
        this.f7338Q = new AtomicReference(null);
        this.f7337M = interfaceC1014h;
    }

    public m(ConcurrentMap concurrentMap, p pVar, C1498a c1498a, Class cls) {
        this.f7335H = 1;
        this.f7337M = concurrentMap;
        this.f7338Q = pVar;
        this.f7336L = c1498a;
    }

    public m(InterfaceC1012f interfaceC1012f, Context context, u uVar) {
        this.f7335H = 24;
        G5.i.f("messenger", interfaceC1012f);
        G5.i.f("context", context);
        this.f7337M = interfaceC1012f;
        this.f7338Q = context;
        this.f7336L = uVar;
        try {
            InterfaceC1517f.f12251U.getClass();
            C1516e.b(interfaceC1012f, this, "shared_preferences");
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", e5);
        }
    }

    public m(io.flutter.plugins.firebase.messaging.a aVar) {
        this.f7335H = 21;
        this.f7336L = aVar;
        this.f7337M = Executors.newSingleThreadExecutor();
        this.f7338Q = new Handler(Looper.getMainLooper());
    }

    public m(H0 h0, List list) {
        this.f7335H = 0;
        this.f7337M = h0;
        this.f7338Q = list;
        this.f7336L = C1498a.f12188b;
    }

    public m(io.sentry.util.q qVar) {
        this.f7335H = 29;
        this.f7336L = qVar;
        this.f7338Q = new AtomicBoolean(false);
        this.f7337M = ((C1737A) qVar.f10418M).f13092Q.schedule(new RunnableC1762w(this, 1), 2000L, TimeUnit.MILLISECONDS);
    }
}
