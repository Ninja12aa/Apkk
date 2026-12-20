package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
class d extends DataSetObservable {

    /* renamed from: m, reason: collision with root package name */
    static final String f1745m = "d";

    /* renamed from: n, reason: collision with root package name */
    private static final Object f1746n = new Object();

    /* renamed from: o, reason: collision with root package name */
    private static final Map f1747o = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    final Context f1751d;

    /* renamed from: e, reason: collision with root package name */
    final String f1752e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f1753f;

    /* renamed from: a, reason: collision with root package name */
    private final Object f1748a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final List f1749b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List f1750c = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private b f1754g = new c();

    /* renamed from: h, reason: collision with root package name */
    private int f1755h = 50;

    /* renamed from: i, reason: collision with root package name */
    boolean f1756i = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1757j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1758k = true;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1759l = false;

    public static final class a implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        public final ResolveInfo f1760a;

        /* renamed from: b, reason: collision with root package name */
        public float f1761b;

        public a(ResolveInfo resolveInfo) {
            this.f1760a = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Float.floatToIntBits(aVar.f1761b) - Float.floatToIntBits(this.f1761b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && Float.floatToIntBits(this.f1761b) == Float.floatToIntBits(((a) obj).f1761b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f1761b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f1760a.toString() + "; weight:" + new BigDecimal(this.f1761b) + "]";
        }
    }

    public interface b {
        void a(Intent intent, List list, List list2);
    }

    private static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final Map f1762a = new HashMap();

        c() {
        }

        @Override // androidx.appcompat.widget.d.b
        public void a(Intent intent, List list, List list2) {
            Map map = this.f1762a;
            map.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar = (a) list.get(i10);
                aVar.f1761b = 0.0f;
                ActivityInfo activityInfo = aVar.f1760a.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), aVar);
            }
            float f10 = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                C0016d c0016d = (C0016d) list2.get(size2);
                a aVar2 = (a) map.get(c0016d.f1763a);
                if (aVar2 != null) {
                    aVar2.f1761b += c0016d.f1765c * f10;
                    f10 *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    /* renamed from: androidx.appcompat.widget.d$d, reason: collision with other inner class name */
    public static final class C0016d {

        /* renamed from: a, reason: collision with root package name */
        public final ComponentName f1763a;

        /* renamed from: b, reason: collision with root package name */
        public final long f1764b;

        /* renamed from: c, reason: collision with root package name */
        public final float f1765c;

        public C0016d(ComponentName componentName, long j10, float f10) {
            this.f1763a = componentName;
            this.f1764b = j10;
            this.f1765c = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0016d.class != obj.getClass()) {
                return false;
            }
            C0016d c0016d = (C0016d) obj;
            ComponentName componentName = this.f1763a;
            if (componentName == null) {
                if (c0016d.f1763a != null) {
                    return false;
                }
            } else if (!componentName.equals(c0016d.f1763a)) {
                return false;
            }
            return this.f1764b == c0016d.f1764b && Float.floatToIntBits(this.f1765c) == Float.floatToIntBits(c0016d.f1765c);
        }

        public int hashCode() {
            ComponentName componentName = this.f1763a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j10 = this.f1764b;
            return ((((hashCode + 31) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Float.floatToIntBits(this.f1765c);
        }

        public String toString() {
            return "[; activity:" + this.f1763a + "; time:" + this.f1764b + "; weight:" + new BigDecimal(this.f1765c) + "]";
        }

        public C0016d(String str, long j10, float f10) {
            this(ComponentName.unflattenFromString(str), j10, f10);
        }
    }

    private final class e extends AsyncTask {
        e() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0074, code lost:
        
            if (r15 != null) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0076, code lost:
        
            r15.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
        
            if (r15 == null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
        
            if (r15 == null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
        
            if (r15 == null) goto L33;
         */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream openFileOutput = d.this.f1751d.openFileOutput(str, 0);
                XmlSerializer newSerializer = Xml.newSerializer();
                try {
                    try {
                        try {
                            try {
                                newSerializer.setOutput(openFileOutput, null);
                                newSerializer.startDocument("UTF-8", Boolean.TRUE);
                                newSerializer.startTag(null, "historical-records");
                                int size = list.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    C0016d c0016d = (C0016d) list.remove(0);
                                    newSerializer.startTag(null, "historical-record");
                                    newSerializer.attribute(null, "activity", c0016d.f1763a.flattenToString());
                                    newSerializer.attribute(null, "time", String.valueOf(c0016d.f1764b));
                                    newSerializer.attribute(null, "weight", String.valueOf(c0016d.f1765c));
                                    newSerializer.endTag(null, "historical-record");
                                }
                                newSerializer.endTag(null, "historical-records");
                                newSerializer.endDocument();
                                d.this.f1756i = true;
                            } catch (Throwable th) {
                                d.this.f1756i = true;
                                if (openFileOutput != null) {
                                    try {
                                        openFileOutput.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e10) {
                            Log.e(d.f1745m, "Error writing historical record file: " + d.this.f1752e, e10);
                            d.this.f1756i = true;
                        }
                    } catch (IllegalStateException e11) {
                        Log.e(d.f1745m, "Error writing historical record file: " + d.this.f1752e, e11);
                        d.this.f1756i = true;
                    }
                } catch (IllegalArgumentException e12) {
                    Log.e(d.f1745m, "Error writing historical record file: " + d.this.f1752e, e12);
                    d.this.f1756i = true;
                }
                return null;
            } catch (FileNotFoundException e13) {
                Log.e(d.f1745m, "Error writing historical record file: " + str, e13);
                return null;
            }
        }
    }

    private d(Context context, String str) {
        this.f1751d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f1752e = str;
            return;
        }
        this.f1752e = str + ".xml";
    }

    private boolean a(C0016d c0016d) {
        boolean add = this.f1750c.add(c0016d);
        if (add) {
            this.f1758k = true;
            l();
            k();
            q();
            notifyChanged();
        }
        return add;
    }

    private void c() {
        boolean j10 = j() | m();
        l();
        if (j10) {
            q();
            notifyChanged();
        }
    }

    public static d d(Context context, String str) {
        d dVar;
        synchronized (f1746n) {
            try {
                Map map = f1747o;
                dVar = (d) map.get(str);
                if (dVar == null) {
                    dVar = new d(context, str);
                    map.put(str, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    private boolean j() {
        if (!this.f1759l || this.f1753f == null) {
            return false;
        }
        this.f1759l = false;
        this.f1749b.clear();
        List<ResolveInfo> queryIntentActivities = this.f1751d.getPackageManager().queryIntentActivities(this.f1753f, 0);
        int size = queryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f1749b.add(new a(queryIntentActivities.get(i10)));
        }
        return true;
    }

    private void k() {
        if (!this.f1757j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f1758k) {
            this.f1758k = false;
            if (TextUtils.isEmpty(this.f1752e)) {
                return;
            }
            new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f1750c), this.f1752e);
        }
    }

    private void l() {
        int size = this.f1750c.size() - this.f1755h;
        if (size <= 0) {
            return;
        }
        this.f1758k = true;
        for (int i10 = 0; i10 < size; i10++) {
        }
    }

    private boolean m() {
        if (!this.f1756i || !this.f1758k || TextUtils.isEmpty(this.f1752e)) {
            return false;
        }
        this.f1756i = false;
        this.f1757j = true;
        n();
        return true;
    }

    private void n() {
        FileInputStream openFileInput;
        XmlPullParser newPullParser;
        try {
            try {
                openFileInput = this.f1751d.openFileInput(this.f1752e);
                try {
                    newPullParser = Xml.newPullParser();
                    newPullParser.setInput(openFileInput, "UTF-8");
                    for (int i10 = 0; i10 != 1 && i10 != 2; i10 = newPullParser.next()) {
                    }
                } catch (IOException e10) {
                    Log.e(f1745m, "Error reading historical recrod file: " + this.f1752e, e10);
                    if (openFileInput == null) {
                        return;
                    }
                } catch (XmlPullParserException e11) {
                    Log.e(f1745m, "Error reading historical recrod file: " + this.f1752e, e11);
                    if (openFileInput == null) {
                        return;
                    }
                }
                if (!"historical-records".equals(newPullParser.getName())) {
                    throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                }
                List list = this.f1750c;
                list.clear();
                while (true) {
                    int next = newPullParser.next();
                    if (next == 1) {
                        if (openFileInput == null) {
                            return;
                        }
                    } else if (next != 3 && next != 4) {
                        if (!"historical-record".equals(newPullParser.getName())) {
                            throw new XmlPullParserException("Share records file not well-formed.");
                        }
                        list.add(new C0016d(newPullParser.getAttributeValue(null, "activity"), Long.parseLong(newPullParser.getAttributeValue(null, "time")), Float.parseFloat(newPullParser.getAttributeValue(null, "weight"))));
                    }
                }
                try {
                    openFileInput.close();
                } catch (IOException unused) {
                }
            } catch (FileNotFoundException unused2) {
            }
        } catch (Throwable th) {
            if (openFileInput != null) {
                try {
                    openFileInput.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    private boolean q() {
        if (this.f1754g == null || this.f1753f == null || this.f1749b.isEmpty() || this.f1750c.isEmpty()) {
            return false;
        }
        this.f1754g.a(this.f1753f, this.f1749b, Collections.unmodifiableList(this.f1750c));
        return true;
    }

    public Intent b(int i10) {
        synchronized (this.f1748a) {
            try {
                if (this.f1753f == null) {
                    return null;
                }
                c();
                ActivityInfo activityInfo = ((a) this.f1749b.get(i10)).f1760a.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f1753f);
                intent.setComponent(componentName);
                a(new C0016d(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo e(int i10) {
        ResolveInfo resolveInfo;
        synchronized (this.f1748a) {
            c();
            resolveInfo = ((a) this.f1749b.get(i10)).f1760a;
        }
        return resolveInfo;
    }

    public int f() {
        int size;
        synchronized (this.f1748a) {
            c();
            size = this.f1749b.size();
        }
        return size;
    }

    public int g(ResolveInfo resolveInfo) {
        synchronized (this.f1748a) {
            try {
                c();
                List list = this.f1749b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((a) list.get(i10)).f1760a == resolveInfo) {
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo h() {
        synchronized (this.f1748a) {
            try {
                c();
                if (this.f1749b.isEmpty()) {
                    return null;
                }
                return ((a) this.f1749b.get(0)).f1760a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i() {
        int size;
        synchronized (this.f1748a) {
            c();
            size = this.f1750c.size();
        }
        return size;
    }

    public void o(int i10) {
        synchronized (this.f1748a) {
            try {
                c();
                a aVar = (a) this.f1749b.get(i10);
                a aVar2 = (a) this.f1749b.get(0);
                float f10 = aVar2 != null ? (aVar2.f1761b - aVar.f1761b) + 5.0f : 1.0f;
                ActivityInfo activityInfo = aVar.f1760a.activityInfo;
                a(new C0016d(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(Intent intent) {
        synchronized (this.f1748a) {
            try {
                if (this.f1753f == intent) {
                    return;
                }
                this.f1753f = intent;
                this.f1759l = true;
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
