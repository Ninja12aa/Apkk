package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.Base64;
import android.util.JsonReader;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.DataEncoder;
import com.onesignal.outcomes.data.OutcomeEventsTable;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CrashlyticsReportJsonTransform {

    /* renamed from: a */
    private static final DataEncoder f10861a = new z3.d().j(com.google.firebase.crashlytics.internal.model.a.f10564a).k(true).i();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ObjectParser<T> {
        Object a(JsonReader jsonReader);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport A(JsonReader jsonReader) {
        CrashlyticsReport.b b7 = CrashlyticsReport.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c7 = 5;
                        break;
                    }
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c7 = 6;
                        break;
                    }
                    break;
                case 1984987798:
                    if (nextName.equals(OutcomeEventsTable.COLUMN_NAME_SESSION)) {
                        c7 = 7;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    b7.f(y(jsonReader));
                    break;
                case 1:
                    b7.h(jsonReader.nextString());
                    break;
                case 2:
                    b7.b(jsonReader.nextString());
                    break;
                case 3:
                    b7.d(jsonReader.nextString());
                    break;
                case 4:
                    b7.e(jsonReader.nextString());
                    break;
                case 5:
                    b7.g(jsonReader.nextInt());
                    break;
                case 6:
                    b7.c(jsonReader.nextString());
                    break;
                case 7:
                    b7.i(B(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001a. Please report as an issue. */
    private static CrashlyticsReport.e B(JsonReader jsonReader) {
        CrashlyticsReport.e.b a7 = CrashlyticsReport.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -2128794476:
                    if (nextName.equals("startedAt")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1618432855:
                    if (nextName.equals("identifier")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -1606742899:
                    if (nextName.equals("endedAt")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case -1335157162:
                    if (nextName.equals("device")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case -1291329255:
                    if (nextName.equals("events")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 3556:
                    if (nextName.equals("os")) {
                        c7 = 5;
                        break;
                    }
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c7 = 6;
                        break;
                    }
                    break;
                case 3599307:
                    if (nextName.equals("user")) {
                        c7 = 7;
                        break;
                    }
                    break;
                case 286956243:
                    if (nextName.equals("generator")) {
                        c7 = '\b';
                        break;
                    }
                    break;
                case 1025385094:
                    if (nextName.equals("crashed")) {
                        c7 = '\t';
                        break;
                    }
                    break;
                case 2047016109:
                    if (nextName.equals("generatorType")) {
                        c7 = '\n';
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.l(jsonReader.nextLong());
                    break;
                case 1:
                    a7.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case 2:
                    a7.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case 3:
                    a7.d(m(jsonReader));
                    break;
                case 4:
                    a7.f(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.b
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        public final Object a(JsonReader jsonReader2) {
                            CrashlyticsReport.e.d n6;
                            n6 = CrashlyticsReportJsonTransform.n(jsonReader2);
                            return n6;
                        }
                    }));
                    break;
                case 5:
                    a7.k(z(jsonReader));
                    break;
                case 6:
                    a7.b(i(jsonReader));
                    break;
                case 7:
                    a7.m(C(jsonReader));
                    break;
                case '\b':
                    a7.g(jsonReader.nextString());
                    break;
                case '\t':
                    a7.c(jsonReader.nextBoolean());
                    break;
                case '\n':
                    a7.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    private static CrashlyticsReport.e.f C(JsonReader jsonReader) {
        CrashlyticsReport.e.f.a a7 = CrashlyticsReport.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("identifier")) {
                jsonReader.skipValue();
            } else {
                a7.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.a i(JsonReader jsonReader) {
        CrashlyticsReport.e.a.AbstractC0104a a7 = CrashlyticsReport.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1618432855:
                    if (nextName.equals("identifier")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -519438642:
                    if (nextName.equals("developmentPlatform")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 213652010:
                    if (nextName.equals("developmentPlatformVersion")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 351608024:
                    if (nextName.equals("version")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c7 = 5;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.e(jsonReader.nextString());
                    break;
                case 1:
                    a7.b(jsonReader.nextString());
                    break;
                case 2:
                    a7.c(jsonReader.nextString());
                    break;
                case 3:
                    a7.g(jsonReader.nextString());
                    break;
                case 4:
                    a7.f(jsonReader.nextString());
                    break;
                case 5:
                    a7.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.a j(JsonReader jsonReader) {
        CrashlyticsReport.a.AbstractC0103a a7 = CrashlyticsReport.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case 110987:
                    if (nextName.equals("pid")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case 111312:
                    if (nextName.equals("pss")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 113234:
                    if (nextName.equals("rss")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 202325402:
                    if (nextName.equals("processName")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 722137681:
                    if (nextName.equals("reasonCode")) {
                        c7 = 5;
                        break;
                    }
                    break;
                case 723857505:
                    if (nextName.equals("traceFile")) {
                        c7 = 6;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c7 = 7;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.c(jsonReader.nextInt());
                    break;
                case 1:
                    a7.e(jsonReader.nextLong());
                    break;
                case 2:
                    a7.g(jsonReader.nextLong());
                    break;
                case 3:
                    a7.h(jsonReader.nextLong());
                    break;
                case 4:
                    a7.d(jsonReader.nextString());
                    break;
                case 5:
                    a7.f(jsonReader.nextInt());
                    break;
                case 6:
                    a7.i(jsonReader.nextString());
                    break;
                case 7:
                    a7.b(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    private static q3.e k(JsonReader jsonReader, ObjectParser objectParser) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(objectParser.a(jsonReader));
        }
        jsonReader.endArray();
        return q3.e.a(arrayList);
    }

    public static CrashlyticsReport.c l(JsonReader jsonReader) {
        CrashlyticsReport.c.a a7 = CrashlyticsReport.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("key")) {
                if (!nextName.equals("value")) {
                    jsonReader.skipValue();
                } else {
                    a7.c(jsonReader.nextString());
                }
            } else {
                a7.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.c m(JsonReader jsonReader) {
        CrashlyticsReport.e.c.a a7 = CrashlyticsReport.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1981332476:
                    if (nextName.equals("simulator")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1969347631:
                    if (nextName.equals("manufacturer")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 112670:
                    if (nextName.equals("ram")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 3002454:
                    if (nextName.equals("arch")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 81784169:
                    if (nextName.equals("diskSpace")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 94848180:
                    if (nextName.equals("cores")) {
                        c7 = 5;
                        break;
                    }
                    break;
                case 104069929:
                    if (nextName.equals("model")) {
                        c7 = 6;
                        break;
                    }
                    break;
                case 109757585:
                    if (nextName.equals("state")) {
                        c7 = 7;
                        break;
                    }
                    break;
                case 2078953423:
                    if (nextName.equals("modelClass")) {
                        c7 = '\b';
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.i(jsonReader.nextBoolean());
                    break;
                case 1:
                    a7.e(jsonReader.nextString());
                    break;
                case 2:
                    a7.h(jsonReader.nextLong());
                    break;
                case 3:
                    a7.b(jsonReader.nextInt());
                    break;
                case 4:
                    a7.d(jsonReader.nextLong());
                    break;
                case 5:
                    a7.c(jsonReader.nextInt());
                    break;
                case 6:
                    a7.f(jsonReader.nextString());
                    break;
                case 7:
                    a7.j(jsonReader.nextInt());
                    break;
                case '\b':
                    a7.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    public static CrashlyticsReport.e.d n(JsonReader jsonReader) {
        CrashlyticsReport.e.d.b a7 = CrashlyticsReport.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c7 = 4;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.c(q(jsonReader));
                    break;
                case 1:
                    a7.b(o(jsonReader));
                    break;
                case 2:
                    a7.d(u(jsonReader));
                    break;
                case 3:
                    a7.f(jsonReader.nextString());
                    break;
                case 4:
                    a7.e(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.d.a o(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.AbstractC0105a a7 = CrashlyticsReport.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1332194002:
                    if (nextName.equals("background")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1090974952:
                    if (nextName.equals("execution")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -80231855:
                    if (nextName.equals("internalKeys")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 555169704:
                    if (nextName.equals("customAttributes")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 928737948:
                    if (nextName.equals("uiOrientation")) {
                        c7 = 4;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case 1:
                    a7.d(r(jsonReader));
                    break;
                case 2:
                    a7.e(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.a
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        public final Object a(JsonReader jsonReader2) {
                            CrashlyticsReport.c l6;
                            l6 = CrashlyticsReportJsonTransform.l(jsonReader2);
                            return l6;
                        }
                    }));
                    break;
                case 3:
                    a7.c(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.a
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        public final Object a(JsonReader jsonReader2) {
                            CrashlyticsReport.c l6;
                            l6 = CrashlyticsReportJsonTransform.l(jsonReader2);
                            return l6;
                        }
                    }));
                    break;
                case 4:
                    a7.f(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001a. Please report as an issue. */
    public static CrashlyticsReport.e.d.a.b.AbstractC0106a p(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.AbstractC0106a.AbstractC0107a a7 = CrashlyticsReport.e.d.a.b.AbstractC0106a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case 3373707:
                    if (nextName.equals("name")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case 3530753:
                    if (nextName.equals("size")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 3601339:
                    if (nextName.equals("uuid")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 1153765347:
                    if (nextName.equals("baseAddress")) {
                        c7 = 3;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.c(jsonReader.nextString());
                    break;
                case 1:
                    a7.d(jsonReader.nextLong());
                    break;
                case 2:
                    a7.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case 3:
                    a7.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.d.c q(JsonReader jsonReader) {
        CrashlyticsReport.e.d.c.a a7 = CrashlyticsReport.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1708606089:
                    if (nextName.equals("batteryLevel")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1455558134:
                    if (nextName.equals("batteryVelocity")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -1439500848:
                    if (nextName.equals("orientation")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 279795450:
                    if (nextName.equals("diskUsed")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 976541947:
                    if (nextName.equals("ramUsed")) {
                        c7 = 4;
                        break;
                    }
                    break;
                case 1516795582:
                    if (nextName.equals("proximityOn")) {
                        c7 = 5;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case 1:
                    a7.c(jsonReader.nextInt());
                    break;
                case 2:
                    a7.e(jsonReader.nextInt());
                    break;
                case 3:
                    a7.d(jsonReader.nextLong());
                    break;
                case 4:
                    a7.g(jsonReader.nextLong());
                    break;
                case 5:
                    a7.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.d.a.b r(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.AbstractC0108b a7 = CrashlyticsReport.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1375141843:
                    if (nextName.equals("appExitInfo")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -1337936983:
                    if (nextName.equals("threads")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case -902467928:
                    if (nextName.equals("signal")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 937615455:
                    if (nextName.equals("binaries")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 1481625679:
                    if (nextName.equals("exception")) {
                        c7 = 4;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(j(jsonReader));
                    break;
                case 1:
                    a7.f(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.d
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        public final Object a(JsonReader jsonReader2) {
                            CrashlyticsReport.e.d.a.b.AbstractC0112e w6;
                            w6 = CrashlyticsReportJsonTransform.w(jsonReader2);
                            return w6;
                        }
                    }));
                    break;
                case 2:
                    a7.e(v(jsonReader));
                    break;
                case 3:
                    a7.c(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.e
                        @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                        public final Object a(JsonReader jsonReader2) {
                            CrashlyticsReport.e.d.a.b.AbstractC0106a p6;
                            p6 = CrashlyticsReportJsonTransform.p(jsonReader2);
                            return p6;
                        }
                    }));
                    break;
                case 4:
                    a7.d(s(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.d.a.b.c s(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.c.AbstractC0109a a7 = CrashlyticsReport.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -934964668:
                    if (nextName.equals("reason")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 91997906:
                    if (nextName.equals("causedBy")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 581754413:
                    if (nextName.equals("overflowCount")) {
                        c7 = 4;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.c(k(jsonReader, new f()));
                    break;
                case 1:
                    a7.e(jsonReader.nextString());
                    break;
                case 2:
                    a7.f(jsonReader.nextString());
                    break;
                case 3:
                    a7.b(s(jsonReader));
                    break;
                case 4:
                    a7.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    public static CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b t(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.AbstractC0115a a7 = CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0114b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1019779949:
                    if (nextName.equals("offset")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -887523944:
                    if (nextName.equals("symbol")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 3571:
                    if (nextName.equals("pc")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 3143036:
                    if (nextName.equals("file")) {
                        c7 = 3;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c7 = 4;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.d(jsonReader.nextLong());
                    break;
                case 1:
                    a7.f(jsonReader.nextString());
                    break;
                case 2:
                    a7.e(jsonReader.nextLong());
                    break;
                case 3:
                    a7.b(jsonReader.nextString());
                    break;
                case 4:
                    a7.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    private static CrashlyticsReport.e.d.AbstractC0116d u(JsonReader jsonReader) {
        CrashlyticsReport.e.d.AbstractC0116d.a a7 = CrashlyticsReport.e.d.AbstractC0116d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("content")) {
                jsonReader.skipValue();
            } else {
                a7.b(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.d.a.b.AbstractC0110d v(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.AbstractC0110d.AbstractC0111a a7 = CrashlyticsReport.e.d.a.b.AbstractC0110d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1147692044:
                    if (nextName.equals("address")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case 3059181:
                    if (nextName.equals("code")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 3373707:
                    if (nextName.equals("name")) {
                        c7 = 2;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(jsonReader.nextLong());
                    break;
                case 1:
                    a7.c(jsonReader.nextString());
                    break;
                case 2:
                    a7.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    public static CrashlyticsReport.e.d.a.b.AbstractC0112e w(JsonReader jsonReader) {
        CrashlyticsReport.e.d.a.b.AbstractC0112e.AbstractC0113a a7 = CrashlyticsReport.e.d.a.b.AbstractC0112e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -1266514778:
                    if (nextName.equals("frames")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case 3373707:
                    if (nextName.equals("name")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 2125650548:
                    if (nextName.equals("importance")) {
                        c7 = 2;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(k(jsonReader, new f()));
                    break;
                case 1:
                    a7.d(jsonReader.nextString());
                    break;
                case 2:
                    a7.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    public static CrashlyticsReport.d.b x(JsonReader jsonReader) {
        CrashlyticsReport.d.b.a a7 = CrashlyticsReport.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("filename")) {
                if (!nextName.equals("contents")) {
                    jsonReader.skipValue();
                } else {
                    a7.b(Base64.decode(jsonReader.nextString(), 2));
                }
            } else {
                a7.c(jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    private static CrashlyticsReport.d y(JsonReader jsonReader) {
        CrashlyticsReport.d.a a7 = CrashlyticsReport.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("files")) {
                if (!nextName.equals("orgId")) {
                    jsonReader.skipValue();
                } else {
                    a7.c(jsonReader.nextString());
                }
            } else {
                a7.b(k(jsonReader, new ObjectParser() { // from class: com.google.firebase.crashlytics.internal.model.serialization.c
                    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
                    public final Object a(JsonReader jsonReader2) {
                        CrashlyticsReport.d.b x6;
                        x6 = CrashlyticsReportJsonTransform.x(jsonReader2);
                        return x6;
                    }
                }));
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0019. Please report as an issue. */
    private static CrashlyticsReport.e.AbstractC0117e z(JsonReader jsonReader) {
        CrashlyticsReport.e.AbstractC0117e.a a7 = CrashlyticsReport.e.AbstractC0117e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c7 = 65535;
            switch (nextName.hashCode()) {
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c7 = 0;
                        break;
                    }
                    break;
                case -293026577:
                    if (nextName.equals("jailbroken")) {
                        c7 = 1;
                        break;
                    }
                    break;
                case 351608024:
                    if (nextName.equals("version")) {
                        c7 = 2;
                        break;
                    }
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c7 = 3;
                        break;
                    }
                    break;
            }
            switch (c7) {
                case 0:
                    a7.b(jsonReader.nextString());
                    break;
                case 1:
                    a7.c(jsonReader.nextBoolean());
                    break;
                case 2:
                    a7.e(jsonReader.nextString());
                    break;
                case 3:
                    a7.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a7.a();
    }

    public CrashlyticsReport D(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport A = A(jsonReader);
                jsonReader.close();
                return A;
            } finally {
            }
        } catch (IllegalStateException e6) {
            throw new IOException(e6);
        }
    }

    public String E(CrashlyticsReport crashlyticsReport) {
        return f10861a.b(crashlyticsReport);
    }

    public CrashlyticsReport.e.d g(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport.e.d n6 = n(jsonReader);
                jsonReader.close();
                return n6;
            } finally {
            }
        } catch (IllegalStateException e6) {
            throw new IOException(e6);
        }
    }

    public String h(CrashlyticsReport.e.d dVar) {
        return f10861a.b(dVar);
    }
}
