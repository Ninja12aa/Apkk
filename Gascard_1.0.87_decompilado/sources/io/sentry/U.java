package io.sentry;

import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.Breadcrumb;
import io.sentry.ReplayRecording;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryPackage;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEventType;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U implements ISerializer {

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f8760c = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f8761a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8762b;

    public U(SentryOptions sentryOptions) {
        this.f8761a = sentryOptions;
        HashMap hashMap = new HashMap();
        this.f8762b = hashMap;
        hashMap.put(io.sentry.protocol.a.class, new io.sentry.clientreport.a(4));
        hashMap.put(Breadcrumb.class, new Breadcrumb.Deserializer());
        hashMap.put(io.sentry.protocol.d.class, new io.sentry.clientreport.a(5));
        hashMap.put(Contexts.class, new io.sentry.clientreport.a(6));
        hashMap.put(DebugImage.class, new io.sentry.clientreport.a(7));
        hashMap.put(DebugMeta.class, new io.sentry.clientreport.a(8));
        hashMap.put(io.sentry.protocol.f.class, new io.sentry.clientreport.a(9));
        hashMap.put(io.sentry.protocol.e.class, new io.sentry.clientreport.a(10));
        hashMap.put(Feedback.class, new Object());
        hashMap.put(io.sentry.protocol.i.class, new io.sentry.clientreport.a(13));
        hashMap.put(io.sentry.protocol.s.class, new io.sentry.clientreport.a(24));
        hashMap.put(io.sentry.protocol.j.class, new io.sentry.clientreport.a(14));
        hashMap.put(io.sentry.protocol.k.class, new io.sentry.clientreport.a(15));
        hashMap.put(Message.class, new io.sentry.clientreport.a(16));
        hashMap.put(io.sentry.protocol.l.class, new io.sentry.clientreport.a(17));
        hashMap.put(ProfileChunk.class, new Object());
        hashMap.put(B0.class, new Object());
        hashMap.put(ProfilingTraceData.class, new C0(0));
        hashMap.put(D0.class, new C0(1));
        hashMap.put(io.sentry.profilemeasurements.a.class, new io.sentry.clientreport.a(2));
        hashMap.put(io.sentry.profilemeasurements.b.class, new io.sentry.clientreport.a(3));
        hashMap.put(Request.class, new io.sentry.clientreport.a(18));
        hashMap.put(ReplayRecording.class, new ReplayRecording.Deserializer());
        hashMap.put(io.sentry.rrweb.b.class, new Object());
        hashMap.put(RRWebEventType.class, new io.sentry.protocol.profiling.b(2));
        hashMap.put(io.sentry.rrweb.g.class, new Object());
        hashMap.put(io.sentry.rrweb.j.class, new Object());
        hashMap.put(io.sentry.rrweb.l.class, new Object());
        hashMap.put(io.sentry.rrweb.n.class, new Object());
        hashMap.put(io.sentry.rrweb.p.class, new Object());
        hashMap.put(io.sentry.protocol.n.class, new io.sentry.clientreport.a(19));
        hashMap.put(SdkVersion.class, new SdkVersion.Deserializer());
        hashMap.put(R0.class, new Object());
        hashMap.put(X0.class, new C0(3));
        hashMap.put(SentryEvent.class, new SentryEvent.Deserializer());
        hashMap.put(SentryException.class, new io.sentry.clientreport.a(20));
        hashMap.put(e1.class, new C0(4));
        hashMap.put(SentryLevel.class, new SentryLevel.Deserializer());
        hashMap.put(f1.class, new C0(5));
        hashMap.put(h1.class, new C0(7));
        hashMap.put(m1.class, new C0(9));
        hashMap.put(SentryPackage.class, new SentryPackage.Deserializer());
        hashMap.put(io.sentry.protocol.o.class, new io.sentry.clientreport.a(21));
        hashMap.put(SentryReplayEvent.class, new SentryReplayEvent.Deserializer());
        hashMap.put(io.sentry.protocol.q.class, new Object());
        hashMap.put(io.sentry.protocol.r.class, new io.sentry.clientreport.a(22));
        hashMap.put(io.sentry.protocol.t.class, new io.sentry.clientreport.a(23));
        hashMap.put(K0.class, new C0(2));
        hashMap.put(io.sentry.protocol.u.class, new io.sentry.clientreport.a(25));
        hashMap.put(SentryTransaction.class, new Object());
        hashMap.put(Session.class, new Object());
        hashMap.put(w1.class, new Object());
        hashMap.put(SpanId.class, new C0(10));
        hashMap.put(y1.class, new C0(11));
        hashMap.put(User.class, new User.Deserializer());
        hashMap.put(Geo.class, new io.sentry.clientreport.a(12));
        hashMap.put(UserFeedback.class, new Object());
        hashMap.put(io.sentry.clientreport.b.class, new io.sentry.clientreport.a(0));
        hashMap.put(io.sentry.protocol.z.class, new io.sentry.clientreport.a(27));
        hashMap.put(io.sentry.protocol.y.class, new io.sentry.clientreport.a(26));
    }

    @Override // io.sentry.ISerializer
    public final Object a(Reader reader, Class cls) {
        Object y2;
        SentryOptions sentryOptions = this.f8761a;
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                I i6 = (I) this.f8762b.get(cls);
                if (i6 != null) {
                    y2 = cls.cast(i6.deserialize(jsonObjectReader, sentryOptions.getLogger()));
                } else {
                    if (!cls.isArray() && !Collection.class.isAssignableFrom(cls) && !String.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
                        jsonObjectReader.close();
                        return null;
                    }
                    y2 = jsonObjectReader.y();
                }
                jsonObjectReader.close();
                return y2;
            } catch (Throwable th) {
                try {
                    jsonObjectReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e5) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error when deserializing", e5);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    public final void b(Object obj, Writer writer) {
        io.sentry.util.a.s("The entity is required.", obj);
        SentryOptions sentryOptions = this.f8761a;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (logger.x(sentryLevel)) {
            sentryOptions.getLogger().r(sentryLevel, "Serializing object: %s", f(obj, sentryOptions.isEnablePrettySerializationOutput()));
        }
        V0.a aVar = new V0.a(writer, sentryOptions.getMaxDepth());
        ((D3.b) aVar.f4559M).e(aVar, sentryOptions.getLogger(), obj);
        writer.flush();
    }

    @Override // io.sentry.ISerializer
    public final void c(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
        SentryOptions sentryOptions = this.f8761a;
        io.sentry.util.a.s("The SentryEnvelope object is required.", sentryEnvelope);
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f8760c), RecognitionOptions.UPC_A);
        try {
            sentryEnvelope.f8665a.serialize(new V0.a(bufferedWriter, sentryOptions.getMaxDepth()), sentryOptions.getLogger());
            bufferedWriter.write("\n");
            for (W0 w02 : sentryEnvelope.f8666b) {
                try {
                    byte[] g6 = w02.g();
                    w02.f8789a.serialize(new V0.a(bufferedWriter, sentryOptions.getMaxDepth()), sentryOptions.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(g6);
                    bufferedWriter.write("\n");
                } catch (Exception e5) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", e5);
                }
            }
        } finally {
            bufferedWriter.flush();
        }
    }

    @Override // io.sentry.ISerializer
    public final SentryEnvelope d(BufferedInputStream bufferedInputStream) {
        SentryOptions sentryOptions = this.f8761a;
        try {
            return sentryOptions.getEnvelopeReader().a(bufferedInputStream);
        } catch (IOException e5) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error deserializing envelope.", e5);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    public final String e(Map map) {
        return f(map, false);
    }

    public final String f(Object obj, boolean z3) {
        StringWriter stringWriter = new StringWriter();
        SentryOptions sentryOptions = this.f8761a;
        V0.a aVar = new V0.a(stringWriter, sentryOptions.getMaxDepth());
        if (z3) {
            aVar.O("\t");
        }
        ((D3.b) aVar.f4559M).e(aVar, sentryOptions.getLogger(), obj);
        return stringWriter.toString();
    }
}
