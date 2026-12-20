package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.s1;
import com.medallia.digital.mobilesdk.s8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class q8 implements Observer, l8 {

    /* renamed from: c, reason: collision with root package name */
    private static q8 f24228c;

    /* renamed from: a, reason: collision with root package name */
    private boolean f24229a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f24230b;

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f24231a;

        a(Object obj) {
            this.f24231a = obj;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (q8.this.f24229a) {
                return;
            }
            Object obj = this.f24231a;
            if (obj instanceof b0) {
                b0 b0Var = (b0) obj;
                if (b0Var.f() == Lifetime.Forever) {
                    e1.a().c(b0Var);
                } else if (b0Var.f() == Lifetime.Application || b0Var.f() == Lifetime.Session) {
                    e1.a().b(b0Var);
                }
                if (n0.CustomParameters.getName().equals(b0Var.getName())) {
                    j7.b().a(s1.b.customParameters);
                    return;
                }
                return;
            }
            if ((obj instanceof i) && q4.h().d().e()) {
                i iVar = (i) this.f24231a;
                if (iVar.c() == Lifetime.Forever) {
                    e1.a().c(iVar);
                } else if (iVar.c() == Lifetime.Application || iVar.c() == Lifetime.Session) {
                    e1.a().b(iVar);
                }
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24233a;

        static {
            int[] iArr = new int[c.values().length];
            f24233a = iArr;
            try {
                iArr[c.OsName.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24233a[c.DeviceId.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24233a[c.SessionId.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24233a[c.PropertyId.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private enum c {
        PropertyId,
        OsName,
        SessionId,
        DeviceId;

        static c a(String str) {
            if (str == null) {
                return null;
            }
            c cVar = PropertyId;
            if (str.equals(cVar.toString())) {
                return cVar;
            }
            c cVar2 = OsName;
            if (str.equals(cVar2.toString())) {
                return cVar2;
            }
            c cVar3 = SessionId;
            if (str.equals(cVar3.toString())) {
                return cVar3;
            }
            c cVar4 = DeviceId;
            if (str.equals(cVar4.toString())) {
                return cVar4;
            }
            return null;
        }
    }

    public q8() {
        z3.e("UserJourney was initiated");
        this.f24229a = c7.b().a(c7.a.SDK_STOPPED, false);
        CollectorsInfrastructure.getInstance().addObserverToCollectors(this);
        AnalyticsBridge.getInstance().addObserverToAnalyticsItems(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayList<b0> c(boolean z10) {
        ArrayList<? extends a0> c10;
        String str;
        ArrayList<b0> arrayList = new ArrayList<>();
        e1 a10 = e1.a();
        a0.a aVar = a0.a.UserJourneyData;
        Object[] objArr = new Object[1];
        if (z10) {
            objArr[0] = s8.d.ALL_DESC;
            c10 = a10.c(aVar, objArr);
        } else {
            objArr[0] = s8.d.ALL;
            c10 = a10.c(aVar, objArr);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<? extends a0> it = c10.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (b0Var.e() != GroupType.collector) {
                linkedHashMap2.put(b0Var.getName(), b0Var);
            } else {
                boolean equals = b0Var.getName().equals("CustomParameters");
                if (z10) {
                    if (equals) {
                        str = b0Var.getName() + UUID.randomUUID().toString();
                        linkedHashMap.put(str, b0Var);
                    }
                } else if (!equals) {
                    str = b0Var.getName();
                    linkedHashMap.put(str, b0Var);
                }
            }
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add(((Map.Entry) it2.next()).getValue());
        }
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            arrayList.add(((Map.Entry) it3.next()).getValue());
        }
        return arrayList;
    }

    protected static q8 g() {
        if (f24228c == null) {
            f24228c = new q8();
        }
        return f24228c;
    }

    protected ArrayList<i> a(long j10, Long l10, int i10) {
        z3.e("getAllAnalyticsV2RecordsForSession was called");
        return e1.a().c(a0.a.AnalyticsData, Long.valueOf(j10), l10, Integer.valueOf(i10));
    }

    protected String b() {
        try {
            return i().toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        z3.a(getClass().getSimpleName());
        f24228c = null;
    }

    protected HashMap<String, Object> d() {
        ArrayList<? extends a0> c10 = e1.a().c(a0.a.UserJourneyData, s8.d.ALL);
        HashMap<String, Object> hashMap = new HashMap<>();
        Iterator<? extends a0> it = c10.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (b0Var.e() == GroupType.collector && b0Var.getName() != null) {
                hashMap.put(b0Var.getName().toLowerCase(), b0Var.i());
            }
        }
        z3.b("Base events was exported");
        return hashMap;
    }

    protected ArrayList<b0> e() {
        return c(true);
    }

    protected ArrayList<b0> f() {
        return c(false);
    }

    protected long h() {
        return e1.a().c(a0.a.UserJourneyData);
    }

    protected JSONArray i() {
        String name;
        JSONArray jSONArray = new JSONArray();
        z3.b("getUserJourneyArray was called");
        ArrayList<? extends a0> c10 = e1.a().c(a0.a.UserJourneyData, s8.d.ALL);
        if (this.f24230b) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            Iterator<? extends a0> it = c10.iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                if (b0Var.e() != GroupType.collector) {
                    hashMap2.put(b0Var.getName(), b0Var.d());
                } else {
                    if (b0Var.getName().equals("CustomParameters")) {
                        name = b0Var.getName() + UUID.randomUUID().toString();
                    } else {
                        name = b0Var.getName();
                    }
                    hashMap.put(name, b0Var.d());
                }
            }
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                jSONArray.put(((Map.Entry) it2.next()).getValue());
            }
            Iterator it3 = hashMap2.entrySet().iterator();
            while (it3.hasNext()) {
                jSONArray.put(((Map.Entry) it3.next()).getValue());
            }
        } else {
            Iterator<? extends a0> it4 = c10.iterator();
            while (it4.hasNext()) {
                jSONArray.put(((b0) it4.next()).d());
            }
        }
        return jSONArray;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        v7.b().a().execute(new a(obj));
    }

    protected ArrayList<b0> a(String str) {
        z3.e("getAllRecordsForSession was called");
        return e1.a().c(a0.a.UserJourneyData, s8.d.SESSION, str);
    }

    protected JSONArray b(boolean z10) {
        try {
            String a10 = c7.b().a(c7.a.SESSION_ID, (String) null);
            ArrayList<b0> a11 = a(a10);
            HashMap hashMap = new HashMap();
            ArrayList<c> arrayList = new ArrayList<>();
            JSONArray jSONArray = new JSONArray();
            Iterator<b0> it = a11.iterator();
            while (it.hasNext()) {
                b0 next = it.next();
                if (next.d() != null) {
                    if (!z10 || next.e() == null || next.e() != GroupType.collector || (next.getName() != null && next.getName().equals(n0.CustomParameters.getName()))) {
                        jSONArray.put(next.d());
                    } else {
                        hashMap.put(next.getName(), next);
                    }
                }
                c a12 = c.a(next.getName());
                if (a12 != null) {
                    arrayList.add(a12);
                }
            }
            if (z10) {
                Iterator it2 = hashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    b0 b0Var = (b0) ((Map.Entry) it2.next()).getValue();
                    if (b0Var != null) {
                        jSONArray.put(b0Var.d());
                    }
                }
            }
            return a(arrayList, jSONArray, a10);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return new JSONArray();
        }
    }

    protected String[] c() {
        String a10 = c7.b().a(c7.a.SESSION_ID, (String) null);
        z3.b("getAllRecordsForSession was called");
        ArrayList<b0> a11 = a(a10);
        String[] strArr = {"", ""};
        if (a11 == null || a11.isEmpty()) {
            z3.f("User Journey failed to export : no data");
            return strArr;
        }
        Iterator<b0> it = a11.iterator();
        while (it.hasNext()) {
            b0 next = it.next();
            if (next.e() == GroupType.collector) {
                strArr[0] = strArr[0] + next.b();
            } else {
                strArr[1] = strArr[1] + next.b();
            }
        }
        z3.e("User Journey was exported");
        return strArr;
    }

    protected void d(boolean z10) {
        this.f24229a = z10;
    }

    protected JSONArray a(ArrayList<i> arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null) {
                Iterator<i> it = arrayList.iterator();
                while (it.hasNext()) {
                    i next = it.next();
                    if (next.d() != null) {
                        jSONArray.put(next.d());
                    }
                }
            }
            return jSONArray;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return new JSONArray();
        }
    }

    protected JSONObject b(ArrayList<i> arrayList) {
        z3.b("exportAnalyticsToJsonObject was called");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("events", a(arrayList));
            z3.b("Analytics Records was exported");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return jSONObject;
    }

    private JSONArray a(ArrayList<c> arrayList, JSONArray jSONArray, String str) {
        String a10;
        if (str == null) {
            return jSONArray;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            long a11 = c7.b().a(c7.a.PROPERTY_ID, 0L);
            if (a11 != 0) {
                jSONArray.put(new b0(Long.valueOf(a11), GroupType.collector, Lifetime.Application, ValueType.TypeLong, "PropertyId", System.currentTimeMillis(), str).d());
            }
            String a12 = c7.b().a(c7.a.DEVICE_ID, (String) null);
            if (a12 != null) {
                jSONArray.put(new b0(a12, GroupType.collector, Lifetime.Session, ValueType.TypeString, "DeviceId", System.currentTimeMillis(), str).d());
            }
            GroupType groupType = GroupType.collector;
            Lifetime lifetime = Lifetime.Session;
            ValueType valueType = ValueType.TypeString;
            jSONArray.put(new b0("Android", groupType, lifetime, valueType, "OsName", System.currentTimeMillis(), str).d());
            jSONArray.put(new b0(str, groupType, Lifetime.Application, valueType, "SessionId", System.currentTimeMillis(), str).d());
            return jSONArray;
        }
        Iterator<c> it = arrayList.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (it.hasNext()) {
            int i10 = b.f24233a[it.next().ordinal()];
            if (i10 == 1) {
                z13 = true;
            } else if (i10 != 2) {
                if (i10 == 3) {
                    z12 = true;
                } else if (i10 != 4) {
                }
                z10 = true;
            } else {
                z11 = true;
            }
        }
        if (!z10) {
            long a13 = c7.b().a(c7.a.PROPERTY_ID, 0L);
            if (a13 != 0) {
                jSONArray.put(new b0(Long.valueOf(a13), GroupType.collector, Lifetime.Application, ValueType.TypeLong, "PropertyId").d());
            }
        }
        if (!z11 && (a10 = c7.b().a(c7.a.DEVICE_ID, (String) null)) != null) {
            jSONArray.put(new b0(a10, GroupType.collector, Lifetime.Session, ValueType.TypeString, "DeviceId").d());
        }
        if (!z13) {
            jSONArray.put(new b0("Android", GroupType.collector, Lifetime.Session, ValueType.TypeString, "OsName").d());
        }
        if (!z12) {
            jSONArray.put(new b0(str, GroupType.collector, Lifetime.Application, ValueType.TypeString, "SessionId").d());
        }
        return jSONArray;
    }

    protected void b(boolean z10, Long l10, long j10) {
        String str;
        String str2;
        if (z10) {
            if (a(l10, j10)) {
                str2 = String.format(Locale.US, "Analytics v2: events from %d to %d was cleared", l10, Long.valueOf(j10));
                z3.b(str2);
            } else {
                str = String.format(Locale.US, "Analytics v2: failed to clear events from %d to %d was cleared", l10, Long.valueOf(j10));
                z3.f(str);
            }
        }
        if (a(Lifetime.Session)) {
            str2 = "User Journey: lifetime type session was cleared";
            z3.b(str2);
        } else {
            str = "User Journey: failed to clear lifetime type session";
            z3.f(str);
        }
    }

    protected JSONObject a(boolean z10) {
        z3.b("exportCurrentUJSessionToJson was called");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userJourney", b(z10));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return jSONObject;
    }

    protected void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) {
            return;
        }
        this.f24230b = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isDistinct();
    }

    protected void a(b0 b0Var) {
        e1.a().c(b0Var);
    }

    protected void a(boolean z10, Long l10, long j10) {
        String str;
        String str2;
        if (z10) {
            if (a(l10, j10)) {
                str2 = String.format(Locale.US, "Analytics v2: events from %d to %d was cleared", l10, Long.valueOf(j10));
                z3.b(str2);
            } else {
                str = String.format(Locale.US, "Analytics v2: failed to clear events from %d to %d was cleared", l10, Long.valueOf(j10));
                z3.f(str);
            }
        }
        if (a(Lifetime.Application)) {
            str2 = "User Journey: lifetime type application was cleared";
            z3.b(str2);
        } else {
            str = "User Journey: failed to clear lifetime type application";
            z3.f(str);
        }
    }

    protected boolean a() {
        return e1.a().a(a0.a.UserJourneyData, Lifetime.Session, GroupType.collector);
    }

    protected boolean a(Lifetime lifetime) {
        return e1.a().a(a0.a.UserJourneyData, lifetime);
    }

    protected boolean a(Long l10, long j10) {
        return e1.a().a(a0.a.AnalyticsData, Long.valueOf(j10), l10);
    }
}
