package p388y7;

import I7.d;
import I7.e;
import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.A;
import com.google.firebase.crashlytics.internal.model.B;
import com.google.firebase.crashlytics.internal.model.C;
import com.google.firebase.crashlytics.internal.model.C2458a;
import com.google.firebase.crashlytics.internal.model.C2460b;
import com.google.firebase.crashlytics.internal.model.C2461c;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.f;
import com.google.firebase.crashlytics.internal.model.j;
import com.google.firebase.crashlytics.internal.model.k;
import com.google.firebase.crashlytics.internal.model.m;
import com.google.firebase.crashlytics.internal.model.n;
import com.google.firebase.crashlytics.internal.model.o;
import com.google.firebase.crashlytics.internal.model.p;
import com.google.firebase.crashlytics.internal.model.r;
import com.google.firebase.crashlytics.internal.model.s;
import com.google.firebase.crashlytics.internal.model.u;
import com.google.firebase.crashlytics.internal.model.v;
import com.google.firebase.crashlytics.internal.model.w;
import com.google.firebase.crashlytics.internal.model.x;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p183l7.h;
import p183l7.i;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f37852a;

    /* JADX INFO: renamed from: y7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
    public interface InterfaceC0503a<T> {
        T b(@NonNull JsonReader jsonReader);
    }

    static {
        e eVar = new e();
        C2458a.f21656a.configure(eVar);
        eVar.f2936d = true;
        f37852a = new d(eVar);
    }

    public static u a(JsonReader jsonReader) throws IOException {
        u.b bVar = new u.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    bVar.f22022d = jsonReader.nextLong();
                    bVar.f22024f = (byte) (bVar.f22024f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null symbol");
                    }
                    bVar.f22020b = strNextString;
                    break;
                    break;
                case "pc":
                    bVar.f22019a = jsonReader.nextLong();
                    bVar.f22024f = (byte) (bVar.f22024f | 1);
                    break;
                case "file":
                    bVar.f22021c = jsonReader.nextString();
                    break;
                case "importance":
                    bVar.f22023e = jsonReader.nextInt();
                    bVar.f22024f = (byte) (bVar.f22024f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    public static com.google.firebase.crashlytics.internal.model.e b(JsonReader jsonReader) throws IOException {
        com.google.firebase.crashlytics.internal.model.e.b bVar = new com.google.firebase.crashlytics.internal.model.e.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(Constants.KEY)) {
                String strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    throw new NullPointerException("Null key");
                }
                bVar.f21862a = strNextString;
            } else if (strNextName.equals("value")) {
                String strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    throw new NullPointerException("Null value");
                }
                bVar.f21863b = strNextString2;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    @NonNull
    public static CrashlyticsReport.a c(@NonNull JsonReader jsonReader) throws IOException {
        C2461c.b bVar = new C2461c.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVar.f21852i = d(jsonReader, new p246p8.a(15));
                    break;
                case "pid":
                    bVar.f21844a = jsonReader.nextInt();
                    bVar.f21853j = (byte) (bVar.f21853j | 1);
                    break;
                case "pss":
                    bVar.f21848e = jsonReader.nextLong();
                    bVar.f21853j = (byte) (bVar.f21853j | 8);
                    break;
                case "rss":
                    bVar.f21849f = jsonReader.nextLong();
                    bVar.f21853j = (byte) (bVar.f21853j | 16);
                    break;
                case "timestamp":
                    bVar.f21850g = jsonReader.nextLong();
                    bVar.f21853j = (byte) (bVar.f21853j | 32);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    bVar.f21845b = strNextString;
                    break;
                    break;
                case "reasonCode":
                    bVar.f21846c = jsonReader.nextInt();
                    bVar.f21853j = (byte) (bVar.f21853j | 2);
                    break;
                case "traceFile":
                    bVar.f21851h = jsonReader.nextString();
                    break;
                case "importance":
                    bVar.f21847d = jsonReader.nextInt();
                    bVar.f21853j = (byte) (bVar.f21853j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    @NonNull
    public static <T> List<T> d(@NonNull JsonReader jsonReader, @NonNull InterfaceC0503a<T> interfaceC0503a) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(interfaceC0503a.b(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static CrashlyticsReport.f.d e(@NonNull JsonReader jsonReader) throws IOException {
        int i10 = 16;
        n.b bVar = new n.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            x.a aVar = null;
            Object[] objArr = 0;
            switch (strNextName) {
                case "device":
                    w.b bVar2 = new w.b();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                bVar2.f22040a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                bVar2.f22041b = jsonReader.nextInt();
                                bVar2.f22046g = (byte) (bVar2.f22046g | 1);
                                break;
                            case "orientation":
                                bVar2.f22043d = jsonReader.nextInt();
                                bVar2.f22046g = (byte) (bVar2.f22046g | 4);
                                break;
                            case "diskUsed":
                                bVar2.f22045f = jsonReader.nextLong();
                                bVar2.f22046g = (byte) (bVar2.f22046g | 16);
                                break;
                            case "ramUsed":
                                bVar2.f22044e = jsonReader.nextLong();
                                bVar2.f22046g = (byte) (bVar2.f22046g | 8);
                                break;
                            case "proximityOn":
                                bVar2.f22042c = jsonReader.nextBoolean();
                                bVar2.f22046g = (byte) (bVar2.f22046g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    bVar.f21949d = bVar2.a();
                    break;
                case "rollouts":
                    A.b bVar3 = new A.b();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            List<CrashlyticsReport.f.d.e> listD = d(jsonReader, new h(i10));
                            if (listD == null) {
                                throw new NullPointerException("Null rolloutAssignments");
                            }
                            bVar3.f21643a = listD;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    List<CrashlyticsReport.f.d.e> list = bVar3.f21643a;
                    if (list == null) {
                        throw new IllegalStateException("Missing required properties: rolloutAssignments");
                    }
                    bVar.f21951f = new A(list);
                    break;
                    break;
                case "app":
                    o.b bVar4 = new o.b();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                bVar4.f21965f = Collections.unmodifiableList(arrayList);
                                break;
                            case "background":
                                bVar4.f21963d = Boolean.valueOf(jsonReader.nextBoolean());
                                break;
                            case "execution":
                                p.b bVar5 = new p.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            bVar5.f21976c = c(jsonReader);
                                            break;
                                        case "threads":
                                            bVar5.f21974a = d(jsonReader, new p246p8.a(i10));
                                            break;
                                        case "signal":
                                            s.b bVar6 = new s.b();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                switch (strNextName6) {
                                                    case "address":
                                                        bVar6.f22005c = jsonReader.nextLong();
                                                        bVar6.f22006d = (byte) (bVar6.f22006d | 1);
                                                        break;
                                                    case "code":
                                                        String strNextString = jsonReader.nextString();
                                                        if (strNextString == null) {
                                                            throw new NullPointerException("Null code");
                                                        }
                                                        bVar6.f22004b = strNextString;
                                                        break;
                                                        break;
                                                    case "name":
                                                        String strNextString2 = jsonReader.nextString();
                                                        if (strNextString2 == null) {
                                                            throw new NullPointerException("Null name");
                                                        }
                                                        bVar6.f22003a = strNextString2;
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            bVar5.f21978e = bVar6.a();
                                            break;
                                        case "binaries":
                                            List<CrashlyticsReport.f.d.a.b.AbstractC0255a> listD2 = d(jsonReader, new i(19));
                                            if (listD2 == null) {
                                                throw new NullPointerException("Null binaries");
                                            }
                                            bVar5.f21979f = listD2;
                                            break;
                                            break;
                                        case "profilingManagerInfo":
                                            bVar5.f21977d = h(jsonReader);
                                            break;
                                        case "exception":
                                            bVar5.f21975b = f(jsonReader);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar4.f21960a = bVar5.a();
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                bVar4.f21962c = Collections.unmodifiableList(arrayList2);
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                bVar4.f21961b = Collections.unmodifiableList(arrayList3);
                                break;
                            case "uiOrientation":
                                bVar4.f21966g = jsonReader.nextInt();
                                bVar4.f21967h = (byte) (bVar4.f21967h | 1);
                                break;
                            case "currentProcessDetails":
                                bVar4.f21964e = g(jsonReader);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    bVar.f21948c = bVar4.a();
                    break;
                case "log":
                    x.b bVar7 = new x.b();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            String strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null content");
                            }
                            bVar7.f22048a = strNextString3;
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    String str = bVar7.f22048a;
                    if (str == null) {
                        throw new IllegalStateException("Missing required properties: content");
                    }
                    bVar.f21950e = new x(str);
                    break;
                    break;
                case "type":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null type");
                    }
                    bVar.f21947b = strNextString4;
                    break;
                    break;
                case "timestamp":
                    bVar.f21946a = jsonReader.nextLong();
                    bVar.f21952g = (byte) (bVar.f21952g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    @NonNull
    public static CrashlyticsReport.f.d.a.b.c f(@NonNull JsonReader jsonReader) throws IOException {
        r.b bVar = new r.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> listD = d(jsonReader, new h(17));
                    if (listD == null) {
                        throw new NullPointerException("Null frames");
                    }
                    bVar.f21996c = listD;
                    break;
                    break;
                case "reason":
                    bVar.f21995b = jsonReader.nextString();
                    break;
                case "type":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null type");
                    }
                    bVar.f21994a = strNextString;
                    break;
                    break;
                case "causedBy":
                    bVar.f21997d = f(jsonReader);
                    break;
                case "overflowCount":
                    bVar.f21998e = jsonReader.nextInt();
                    bVar.f21999f = (byte) (bVar.f21999f | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    @NonNull
    public static CrashlyticsReport.f.d.a.c g(@NonNull JsonReader jsonReader) throws IOException {
        v.b bVar = new v.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    bVar.f22030b = jsonReader.nextInt();
                    bVar.f22033e = (byte) (bVar.f22033e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    bVar.f22029a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    bVar.f22032d = jsonReader.nextBoolean();
                    bVar.f22033e = (byte) (bVar.f22033e | 4);
                    break;
                case "importance":
                    bVar.f22031c = jsonReader.nextInt();
                    bVar.f22033e = (byte) (bVar.f22033e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVar.a();
    }

    @NonNull
    public static CrashlyticsReport.e h(@NonNull JsonReader jsonReader) throws IOException {
        com.google.firebase.crashlytics.internal.model.h.b bVar = new com.google.firebase.crashlytics.internal.model.h.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("profilingTrigger")) {
                com.google.firebase.crashlytics.internal.model.i.b bVar2 = new com.google.firebase.crashlytics.internal.model.i.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "trigger":
                            bVar2.f21877a = jsonReader.nextInt();
                            bVar2.f21880d = (byte) (bVar2.f21880d | 1);
                            break;
                        case "wasHeapDumpGenerated":
                            bVar2.f21879c = jsonReader.nextBoolean();
                            bVar2.f21880d = (byte) (bVar2.f21880d | 4);
                            break;
                        case "isHeapDumpCollectionEnabled":
                            bVar2.f21878b = jsonReader.nextBoolean();
                            bVar2.f21880d = (byte) (bVar2.f21880d | 2);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                bVar.f21873a = bVar2.a();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        CrashlyticsReport.e.b bVar3 = bVar.f21873a;
        if (bVar3 != null) {
            return new com.google.firebase.crashlytics.internal.model.h(bVar3);
        }
        throw new IllegalStateException("Missing required properties: profilingTrigger");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @NonNull
    public static CrashlyticsReport i(@NonNull JsonReader jsonReader) throws IOException {
        ?? r10;
        boolean z10 = false;
        Charset charset = CrashlyticsReport.f21655a;
        C2460b.C0269b c0269b = new C2460b.C0269b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            C.a aVar = null;
            switch (strNextName.hashCode()) {
                case -2118372775:
                    r10 = !strNextName.equals("ndkPayload") ? -1 : z10;
                    break;
                case -1962630338:
                    r10 = !strNextName.equals("sdkVersion") ? -1 : 1;
                    break;
                case -1907185581:
                    r10 = !strNextName.equals("appQualitySessionId") ? -1 : 2;
                    break;
                case -1375141843:
                    r10 = !strNextName.equals("appExitInfo") ? -1 : 3;
                    break;
                case -911706486:
                    r10 = !strNextName.equals("buildVersion") ? -1 : 4;
                    break;
                case -401988390:
                    r10 = !strNextName.equals("firebaseAuthenticationToken") ? -1 : 5;
                    break;
                case 344431858:
                    r10 = !strNextName.equals("gmpAppId") ? -1 : 6;
                    break;
                case 719853845:
                    r10 = !strNextName.equals("installationUuid") ? -1 : 7;
                    break;
                case 1047652060:
                    r10 = !strNextName.equals("firebaseInstallationId") ? -1 : 8;
                    break;
                case 1874684019:
                    r10 = !strNextName.equals("platform") ? -1 : 9;
                    break;
                case 1975623094:
                    r10 = !strNextName.equals("displayVersion") ? -1 : 10;
                    break;
                case 1984987798:
                    r10 = !strNextName.equals("session") ? -1 : 11;
                    break;
                default:
                    r10 = -1;
                    break;
            }
            switch (r10) {
                case 0:
                    f.b bVar = new f.b();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            List<CrashlyticsReport.d.b> listD = d(jsonReader, new i(18));
                            if (listD == null) {
                                throw new NullPointerException("Null files");
                            }
                            bVar.f21866a = listD;
                        } else if (strNextName2.equals("orgId")) {
                            bVar.f21867b = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    List<CrashlyticsReport.d.b> list = bVar.f21866a;
                    if (list == null) {
                        throw new IllegalStateException("Missing required properties: files");
                    }
                    c0269b.f21832k = new f(list, bVar.f21867b);
                    continue;
                    z10 = false;
                    break;
                    break;
                case 1:
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null sdkVersion");
                    }
                    c0269b.f21822a = strNextString;
                    break;
                    break;
                case 2:
                    c0269b.f21828g = jsonReader.nextString();
                    break;
                case 3:
                    c0269b.f21833l = c(jsonReader);
                    break;
                case 4:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        throw new NullPointerException("Null buildVersion");
                    }
                    c0269b.f21829h = strNextString2;
                    break;
                    break;
                case 5:
                    c0269b.f21827f = jsonReader.nextString();
                    break;
                case 6:
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        throw new NullPointerException("Null gmpAppId");
                    }
                    c0269b.f21823b = strNextString3;
                    break;
                    break;
                case 7:
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        throw new NullPointerException("Null installationUuid");
                    }
                    c0269b.f21825d = strNextString4;
                    break;
                    break;
                case 8:
                    c0269b.f21826e = jsonReader.nextString();
                    break;
                case 9:
                    c0269b.f21824c = jsonReader.nextInt();
                    c0269b.f21834m = (byte) (c0269b.f21834m | 1);
                    break;
                case 10:
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        throw new NullPointerException("Null displayVersion");
                    }
                    c0269b.f21830i = strNextString5;
                    break;
                    break;
                case 11:
                    j.b bVar2 = new j.b();
                    bVar2.b(z10);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                bVar2.f21896d = jsonReader.nextLong();
                                bVar2.f21905m = (byte) (bVar2.f21905m | 1);
                                aVar = null;
                                break;
                            case "appQualitySessionId":
                                bVar2.f21895c = jsonReader.nextString();
                                aVar = null;
                                break;
                            case "identifier":
                                bVar2.f21894b = new String(Base64.decode(jsonReader.nextString(), 2), CrashlyticsReport.f21655a);
                                aVar = null;
                                break;
                            case "endedAt":
                                bVar2.f21897e = Long.valueOf(jsonReader.nextLong());
                                aVar = null;
                                break;
                            case "device":
                                m.b bVar3 = new m.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            bVar3.f21935f = jsonReader.nextBoolean();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString6 = jsonReader.nextString();
                                            if (strNextString6 == null) {
                                                throw new NullPointerException("Null manufacturer");
                                            }
                                            bVar3.f21937h = strNextString6;
                                            break;
                                            break;
                                        case "ram":
                                            bVar3.f21933d = jsonReader.nextLong();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 4);
                                            break;
                                        case "arch":
                                            bVar3.f21930a = jsonReader.nextInt();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 1);
                                            break;
                                        case "diskSpace":
                                            bVar3.f21934e = jsonReader.nextLong();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 8);
                                            break;
                                        case "cores":
                                            bVar3.f21932c = jsonReader.nextInt();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 2);
                                            break;
                                        case "model":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                throw new NullPointerException("Null model");
                                            }
                                            bVar3.f21931b = strNextString7;
                                            break;
                                            break;
                                        case "state":
                                            bVar3.f21936g = jsonReader.nextInt();
                                            bVar3.f21939j = (byte) (bVar3.f21939j | 32);
                                            break;
                                        case "modelClass":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                throw new NullPointerException("Null modelClass");
                                            }
                                            bVar3.f21938i = strNextString8;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar2.f21902j = bVar3.a();
                                aVar = null;
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(e(jsonReader));
                                }
                                jsonReader.endArray();
                                bVar2.f21903k = Collections.unmodifiableList(arrayList);
                                aVar = null;
                                break;
                            case "os":
                                B.b bVar4 = new B.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                throw new NullPointerException("Null buildVersion");
                                            }
                                            bVar4.f21650c = strNextString9;
                                            break;
                                            break;
                                        case "jailbroken":
                                            bVar4.f21651d = jsonReader.nextBoolean();
                                            bVar4.f21652e = (byte) (bVar4.f21652e | 2);
                                            break;
                                        case "version":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            bVar4.f21649b = strNextString10;
                                            break;
                                            break;
                                        case "platform":
                                            bVar4.f21648a = jsonReader.nextInt();
                                            bVar4.f21652e = (byte) (bVar4.f21652e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar2.f21901i = bVar4.a();
                                aVar = null;
                                break;
                            case "app":
                                k.b bVar5 = new k.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6) {
                                        case "identifier":
                                            String strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                throw new NullPointerException("Null identifier");
                                            }
                                            bVar5.f21913a = strNextString11;
                                            break;
                                            break;
                                        case "developmentPlatform":
                                            bVar5.f21918f = jsonReader.nextString();
                                            break;
                                        case "developmentPlatformVersion":
                                            bVar5.f21919g = jsonReader.nextString();
                                            break;
                                        case "version":
                                            String strNextString12 = jsonReader.nextString();
                                            if (strNextString12 == null) {
                                                throw new NullPointerException("Null version");
                                            }
                                            bVar5.f21914b = strNextString12;
                                            break;
                                            break;
                                        case "installationUuid":
                                            bVar5.f21917e = jsonReader.nextString();
                                            break;
                                        case "displayVersion":
                                            bVar5.f21915c = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                bVar2.f21899g = bVar5.a();
                                aVar = null;
                                break;
                            case "user":
                                C.b bVar6 = new C.b();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals(Constants.IDENTIFIER)) {
                                        String strNextString13 = jsonReader.nextString();
                                        if (strNextString13 == null) {
                                            throw new NullPointerException("Null identifier");
                                        }
                                        bVar6.f21654a = strNextString13;
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                String str = bVar6.f21654a;
                                if (str == null) {
                                    throw new IllegalStateException("Missing required properties: identifier");
                                }
                                bVar2.f21900h = new C(str);
                                aVar = null;
                                break;
                                break;
                            case "generator":
                                String strNextString14 = jsonReader.nextString();
                                if (strNextString14 == null) {
                                    throw new NullPointerException("Null generator");
                                }
                                bVar2.f21893a = strNextString14;
                                aVar = null;
                                break;
                                break;
                            case "crashed":
                                bVar2.b(jsonReader.nextBoolean());
                                aVar = null;
                                break;
                            case "generatorType":
                                bVar2.f21904l = jsonReader.nextInt();
                                bVar2.f21905m = (byte) (bVar2.f21905m | 4);
                                aVar = null;
                                break;
                            default:
                                jsonReader.skipValue();
                                aVar = null;
                                break;
                        }
                    }
                    jsonReader.endObject();
                    c0269b.f21831j = bVar2.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            z10 = false;
        }
        jsonReader.endObject();
        return c0269b.a();
    }

    @NonNull
    public static CrashlyticsReport j(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport crashlyticsReportI = i(jsonReader);
                jsonReader.close();
                return crashlyticsReportI;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }
}
