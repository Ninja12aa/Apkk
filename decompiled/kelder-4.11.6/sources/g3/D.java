package g3;

import C0.C0058o;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0844h1;
import j2.EnumC1468d;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import o2.InterfaceC1662b;
import s2.C1732a;
import v2.InterfaceC1810a;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements InterfaceC1412w, InterfaceC1662b, InterfaceC1810a {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ D f9020T = new D(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ D f9021U = new D(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ D f9022V = new D(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ D f9023W = new D(3);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ D f9024X = new D(4);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ D f9025Y = new D(5);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ D f9026Z = new D(6);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ D f9027a0 = new D(7);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ D f9028b0 = new D(8);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ D f9029c0 = new D(9);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ D f9030d0 = new D(10);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9031S;

    public /* synthetic */ D(int i5) {
        this.f9031S = i5;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static U.g c(Context context, String[] strArr, String str, C0058o c0058o) {
        String[] e6 = e(context);
        int length = e6.length;
        int i5 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i5 >= length) {
                return null;
            }
            String str2 = e6[i5];
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i6 = i7;
                }
            }
            if (zipFile != null) {
                int i8 = 0;
                while (true) {
                    int i9 = i8 + 1;
                    if (i8 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c6 = File.separatorChar;
                            sb.append(c6);
                            sb.append(str3);
                            sb.append(c6);
                            sb.append(str);
                            String sb2 = sb.toString();
                            c0058o.s("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                U.g gVar = new U.g(25);
                                gVar.f3121T = zipFile;
                                gVar.f3122U = entry;
                                return gVar;
                            }
                        }
                        i8 = i9;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i5++;
        }
    }

    public static String[] d(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c6 = File.separatorChar;
        sb.append(c6);
        sb.append("([^\\");
        sb.append(c6);
        sb.append("]*)");
        sb.append(c6);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : e(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // v2.InterfaceC1810a
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // E4.a
    public Object get() {
        C1419z c1419z = new C1419z(14);
        HashMap hashMap = new HashMap();
        EnumC1468d enumC1468d = EnumC1468d.f10266S;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(enumC1468d, new s2.b(30000L, 86400000L, set));
        EnumC1468d enumC1468d2 = EnumC1468d.f10268U;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(enumC1468d2, new s2.b(1000L, 86400000L, set));
        EnumC1468d enumC1468d3 = EnumC1468d.f10267T;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(s2.d.f11724T)));
        if (unmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(enumC1468d3, new s2.b(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() < EnumC1468d.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C1732a(c1419z, hashMap);
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f9031S) {
            case 0:
                List list = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(500L, "measurement.upload.max_event_parameter_value_length", 19).get()).longValue());
            case 1:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(7L, "measurement.rb.attribution.client.min_ad_services_version", 26).get()).longValue());
            case 2:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(3600000L, "measurement.session.engagement_interval", 12).get();
            case 3:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(65536L, "measurement.upload.max_batch_size", 75).get()).longValue());
            case 4:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(1000L, "measurement.rb.max_trigger_registrations_per_day", 24).get()).longValue());
            case 5:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(3600000L, "45769094", 11).get();
            case 6:
                List list7 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.M1.f7037a.get();
            case 7:
                List list8 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.A1.f6727b.get();
            case 8:
                List list9 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(1, "measurement.rb.attribution.client2", true).get();
            case 9:
                List list10 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(2, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get();
            default:
                return new Boolean(((Boolean) com.google.android.gms.internal.measurement.J1.f6916a.get()).booleanValue());
        }
    }
}
