package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2575n4 implements Observer, InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2575n4 f25164c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25166b;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n4$a */
    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f25167a;

        public a(Object obj) {
            this.f25167a = obj;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (C2575n4.this.f25165a) {
                return;
            }
            Object obj = this.f25167a;
            if (!(obj instanceof B)) {
                if ((obj instanceof C2552k) && C2555k2.f().n()) {
                    C2552k c2552k = (C2552k) this.f25167a;
                    if (c2552k.c() == Lifetime.Forever) {
                        C2541i0.a().c(c2552k);
                        return;
                    } else {
                        if (c2552k.c() == Lifetime.Application || c2552k.c() == Lifetime.Session) {
                            C2541i0.a().b(c2552k);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            B b10 = (B) obj;
            if (!M.CustomParameters.getName().equals(b10.getName())) {
                if (b10.f() == Lifetime.Forever) {
                    C2541i0.a().c(b10);
                    return;
                } else {
                    if (b10.f() == Lifetime.Application || b10.f() == Lifetime.Session) {
                        C2541i0.a().b(b10);
                        return;
                    }
                    return;
                }
            }
            CustomParameter customParameterB = C2575n4.this.b(C2575n4.this.a(b10));
            CollectorsInfrastructure.getInstance().customParametersCollector.a(C2575n4.this.c(b10));
            if (customParameterB != null) {
                C2541i0.a().c(new C2539h4(b10, customParameterB.b(), String.valueOf(customParameterB.c())));
            } else {
                C2541i0.a().b(b10);
            }
            H3.b().a(C2630y0.b.customParameters);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n4$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25169a;

        static {
            int[] iArr = new int[ValueType.values().length];
            f25169a = iArr;
            try {
                iArr[ValueType.TypeString.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25169a[ValueType.TypeInteger.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25169a[ValueType.TypeDouble.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25169a[ValueType.TypeLong.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25169a[ValueType.TypeBoolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.n4$c */
    public enum c {
        PropertyId,
        OsName,
        SessionId,
        DeviceId;

        public static c a(String str) {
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

    public C2575n4() {
        J1.e("UserJourney was initiated");
        this.f25165a = C2638z3.b().a(C2638z3.a.SDK_STOPPED, false);
        CollectorsInfrastructure.getInstance().addObserverToCollectors(this);
        AnalyticsBridge.getInstance().addObserverToAnalyticsItems(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(B b10) {
        return (b10.i() == null || !Pattern.compile("Name:\\s(.*)\\sValue:\\s(.*)").matcher(b10.i().toString()).matches()) ? "" : b10.i().toString().replaceAll("Name:\\s", "").replaceAll("\\sValue:\\s(.*)", "");
    }

    private JSONArray a(ArrayList<c> arrayList, JSONArray jSONArray, String str) {
        String strA;
        if (str != null) {
            if (arrayList == null || arrayList.isEmpty()) {
                long jA = C2638z3.b().a(C2638z3.a.PROPERTY_ID, 0L);
                if (jA != 0) {
                    jSONArray.put(new B(Long.valueOf(jA), GroupType.collector, Lifetime.Application, ValueType.TypeLong, "PropertyId", System.currentTimeMillis(), str).d());
                }
                String strA2 = C2638z3.b().a(C2638z3.a.DEVICE_ID, (String) null);
                if (strA2 != null) {
                    jSONArray.put(new B(strA2, GroupType.collector, Lifetime.Session, ValueType.TypeString, "DeviceId", System.currentTimeMillis(), str).d());
                }
                GroupType groupType = GroupType.collector;
                Lifetime lifetime = Lifetime.Session;
                ValueType valueType = ValueType.TypeString;
                jSONArray.put(new B("Android", groupType, lifetime, valueType, "OsName", System.currentTimeMillis(), str).d());
                jSONArray.put(new B(str, groupType, Lifetime.Application, valueType, "SessionId", System.currentTimeMillis(), str).d());
                return jSONArray;
            }
            int size = arrayList.size();
            int i10 = 0;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (i10 < size) {
                c cVar = arrayList.get(i10);
                i10++;
                int iOrdinal = cVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        z13 = true;
                    } else if (iOrdinal == 2) {
                        z12 = true;
                    } else if (iOrdinal == 3) {
                        z11 = true;
                    }
                }
                z10 = true;
            }
            if (!z10) {
                long jA2 = C2638z3.b().a(C2638z3.a.PROPERTY_ID, 0L);
                if (jA2 != 0) {
                    jSONArray.put(new B(Long.valueOf(jA2), GroupType.collector, Lifetime.Application, ValueType.TypeLong, "PropertyId").d());
                }
            }
            if (!z11 && (strA = C2638z3.b().a(C2638z3.a.DEVICE_ID, (String) null)) != null) {
                jSONArray.put(new B(strA, GroupType.collector, Lifetime.Session, ValueType.TypeString, "DeviceId").d());
            }
            if (!z13) {
                jSONArray.put(new B("Android", GroupType.collector, Lifetime.Session, ValueType.TypeString, "OsName").d());
            }
            if (!z12) {
                jSONArray.put(new B(str, GroupType.collector, Lifetime.Application, ValueType.TypeString, "SessionId").d());
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CustomParameter b(String str) {
        if (CollectorsInfrastructure.getInstance() == null || !CollectorsInfrastructure.getInstance().getCustomParametersMap().containsKey(str)) {
            return null;
        }
        return CollectorsInfrastructure.getInstance().getCustomParametersMap().get(str);
    }

    public static C2575n4 g() {
        if (f25164c == null) {
            f25164c = new C2575n4();
        }
        return f25164c;
    }

    public ArrayList<C2552k> a(long j10, Long l9, int i10) {
        J1.e("getAllAnalyticsRecordsForSession was called");
        return C2541i0.a().c(A.a.AnalyticsData, Long.valueOf(j10), l9, Integer.valueOf(i10));
    }

    public ArrayList<B> a(String str) {
        J1.e("getAllRecordsForSession was called");
        return C2541i0.a().c(A.a.UserJourneyData, C2587p4.c.SESSION, str);
    }

    public JSONArray a(ArrayList<C2552k> arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    C2552k c2552k = arrayList.get(i10);
                    i10++;
                    C2552k c2552k2 = c2552k;
                    if (c2552k2.d() != null) {
                        jSONArray.put(c2552k2.d());
                    }
                }
            }
            return jSONArray;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return new JSONArray();
        }
    }

    public JSONArray a(boolean z10) {
        try {
            String strA = C2638z3.b().a(C2638z3.a.SESSION_ID, (String) null);
            ArrayList<B> arrayListA = a(strA);
            HashMap map = new HashMap();
            ArrayList<c> arrayList = new ArrayList<>();
            JSONArray jSONArray = new JSONArray();
            int size = arrayListA.size();
            int i10 = 0;
            while (i10 < size) {
                B b10 = arrayListA.get(i10);
                i10++;
                B b11 = b10;
                if (b11.d() != null) {
                    if (!z10 || b11.e() == null || b11.e() != GroupType.collector) {
                        jSONArray.put(b11.d());
                    } else if (b11.getName() == null || !b11.getName().equals(M.CustomParameters.getName())) {
                        map.put(b11.getName(), b11);
                    } else {
                        jSONArray.put(b11.d());
                    }
                }
                c cVarA = c.a(b11.getName());
                if (cVarA != null) {
                    arrayList.add(cVarA);
                }
            }
            if (z10) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    B b12 = (B) ((Map.Entry) it.next()).getValue();
                    if (b12 != null) {
                        jSONArray.put(b12.d());
                    }
                }
            }
            return a(arrayList, jSONArray, strA);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return new JSONArray();
        }
    }

    public void a(ConfigurationContract configurationContract) {
        if (configurationContract == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) {
            return;
        }
        this.f25166b = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().isDistinct();
    }

    public void a(boolean z10, Long l9, long j10) {
        if (!z10) {
            if (a(Lifetime.Application)) {
                J1.b("User Journey: lifetime type application was cleared");
                return;
            } else {
                J1.f("User Journey: failed to clear lifetime type application");
                return;
            }
        }
        if (a(l9, j10)) {
            Locale locale = Locale.US;
            J1.b("Analytics: events from " + l9 + " to " + j10 + " was cleared");
            return;
        }
        Locale locale2 = Locale.US;
        J1.f("Analytics: failed to clear events from " + l9 + " to " + j10 + " was cleared");
    }

    public boolean a() {
        return C2541i0.a().a(A.a.UserJourneyData, Lifetime.Session, GroupType.collector);
    }

    public boolean a(Lifetime lifetime) {
        return C2541i0.a().a(A.a.UserJourneyData, lifetime);
    }

    public boolean a(Long l9, long j10) {
        return C2541i0.a().a(A.a.AnalyticsData, Long.valueOf(j10), l9);
    }

    public String b() {
        try {
            return i().toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public JSONObject b(ArrayList<C2552k> arrayList) {
        J1.b("exportAnalyticsToJsonObject was called");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("events", a(arrayList));
            J1.b("Analytics Records was exported");
            return jSONObject;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return jSONObject;
        }
    }

    public void b(B b10) {
        C2541i0.a().c(b10);
    }

    public void b(boolean z10) {
        this.f25165a = z10;
    }

    public void b(boolean z10, Long l9, long j10) {
        if (!z10) {
            if (a(Lifetime.Session)) {
                J1.b("User Journey: lifetime type session was cleared");
                return;
            } else {
                J1.f("User Journey: failed to clear lifetime type session");
                return;
            }
        }
        if (a(l9, j10)) {
            Locale locale = Locale.US;
            J1.b("Analytics: events from " + l9 + " to " + j10 + " was cleared");
            return;
        }
        Locale locale2 = Locale.US;
        J1.f("Analytics: failed to clear events from " + l9 + " to " + j10 + " was cleared");
    }

    public CustomParameter c(B b10) {
        CustomParameter customParameter = new CustomParameter();
        try {
            String strA = a(b10);
            String strReplaceAll = b10.i().toString().replaceAll("Name:\\s(.*)\\sValue:\\s", "");
            int i10 = b.f25169a[b10.j().ordinal()];
            Object objValueOf = strReplaceAll;
            if (i10 != 1) {
                if (i10 == 2) {
                    objValueOf = Integer.valueOf(strReplaceAll);
                } else if (i10 == 3) {
                    objValueOf = Double.valueOf(strReplaceAll);
                } else if (i10 != 4) {
                    objValueOf = i10 != 5 ? null : Boolean.valueOf(strReplaceAll);
                } else {
                    objValueOf = Long.valueOf(strReplaceAll);
                }
            }
            boolean zA = customParameter.a(strA);
            boolean zA2 = customParameter.a(objValueOf);
            if (!zA) {
                J1.c("Set CustomParameter name to " + strA + " failed");
            }
            if (!zA2) {
                J1.c("Set CustomParameter value to " + objValueOf + " failed");
            }
            return customParameter;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return customParameter;
        }
    }

    public String[] c() {
        String strA = C2638z3.b().a(C2638z3.a.SESSION_ID, (String) null);
        J1.b("getAllRecordsForSession was called");
        ArrayList<B> arrayListA = a(strA);
        String[] strArr = {"", ""};
        if (arrayListA == null || arrayListA.isEmpty()) {
            J1.f("User Journey failed to export : no data");
            return strArr;
        }
        int size = arrayListA.size();
        int i10 = 0;
        while (i10 < size) {
            B b10 = arrayListA.get(i10);
            i10++;
            B b11 = b10;
            if (b11.e() == GroupType.collector) {
                strArr[0] = strArr[0] + b11.b();
            } else {
                strArr[1] = strArr[1] + b11.b();
            }
        }
        J1.e("User Journey was exported");
        return strArr;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a(getClass().getSimpleName());
        f25164c = null;
    }

    public HashMap<String, Object> d() {
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.UserJourneyData, C2587p4.c.ALL);
        HashMap<String, Object> map = new HashMap<>();
        int size = arrayListC.size();
        int i10 = 0;
        while (i10 < size) {
            A a10 = arrayListC.get(i10);
            i10++;
            B b10 = (B) a10;
            if (b10.e() == GroupType.collector && b10.getName() != null) {
                map.put(b10.getName().toLowerCase(), b10.i());
            }
        }
        J1.b("Base events was exported");
        return map;
    }

    public ArrayList<B> e() {
        return C2541i0.a().c(A.a.UserJourneyData, C2587p4.c.CUSTOM_PARAMS_DESC);
    }

    public ArrayList<B> f() {
        return C2541i0.a().c(A.a.UserJourneyData, C2587p4.c.DISTINCT_LATEST_NO_CP);
    }

    public long h() {
        return C2541i0.a().c(A.a.UserJourneyData);
    }

    public JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        J1.b("getUserJourneyArray was called");
        ArrayList<? extends A> arrayListC = C2541i0.a().c(A.a.UserJourneyData, C2587p4.c.ALL);
        int i10 = 0;
        if (this.f25166b) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            int size = arrayListC.size();
            while (i10 < size) {
                A a10 = arrayListC.get(i10);
                i10++;
                B b10 = (B) a10;
                if (b10.e() != GroupType.collector) {
                    map2.put(b10.getName(), b10.d());
                } else if (b10.getName().equals("CustomParameters")) {
                    map.put(b10.getName() + UUID.randomUUID().toString(), b10.d());
                } else {
                    map.put(b10.getName(), b10.d());
                }
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(((Map.Entry) it.next()).getValue());
            }
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                jSONArray.put(((Map.Entry) it2.next()).getValue());
            }
        } else {
            int size2 = arrayListC.size();
            while (i10 < size2) {
                A a11 = arrayListC.get(i10);
                i10++;
                jSONArray.put(((B) a11).d());
            }
        }
        return jSONArray;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        S3.b().a().execute(new a(obj));
    }
}
