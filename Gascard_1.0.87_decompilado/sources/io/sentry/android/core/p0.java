package io.sentry.android.core;

import B.AbstractC0025m0;
import android.view.WindowInsets;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import e3.AbstractC0924c;
import io.sentry.C1174q;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.flutter.SentryFlutterPlugin;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import j3.C1362b;
import j3.C1363c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import q3.C1575c;
import q3.C1596m0;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Sentry.OptionsConfiguration, ScopeCallback, io.sentry.util.f, SentryOptions.BeforeSendCallback, l3.b {

    /* renamed from: H */
    public final /* synthetic */ int f9353H;

    public /* synthetic */ p0(int i6) {
        this.f9353H = i6;
    }

    public static /* bridge */ /* synthetic */ WindowInsets b() {
        return WindowInsets.CONSUMED;
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object, O3.y] */
    @Override // l3.b
    public AbstractC0924c c(l3.q qVar) {
        switch (this.f9353H) {
            case 10:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    try {
                        q3.W B6 = q3.W.B((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (B6.z() == 0) {
                            int size = B6.y().size();
                            if (size != 32 && size != 48 && size != 64) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(size)));
                            }
                            X0 x02 = (X0) qVar.f11528X;
                            Map map = j3.d.f11369e;
                            if (map.containsKey(x02)) {
                                C1362b c1362b = (C1362b) map.get(x02);
                                if (c1362b != null) {
                                    C1363c c1363c = new C1363c(size, c1362b);
                                    e3.m mVar = new e3.m(16);
                                    mVar.f7338Q = null;
                                    mVar.f7336L = null;
                                    mVar.f7337M = c1363c;
                                    mVar.f7338Q = new C1174q(C1668a.a(B6.y().h()));
                                    mVar.f7336L = (Integer) qVar.f11529Y;
                                    return mVar.y();
                                }
                                throw new GeneralSecurityException("Variant is not set");
                            }
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused) {
                        throw new GeneralSecurityException("Parsing AesSivKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
            case 11:
            default:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    try {
                        C1596m0 E6 = C1596m0.E((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (E6.C() == 0) {
                            ?? obj = new Object();
                            obj.f3284H = null;
                            obj.f3285L = null;
                            obj.f3286M = null;
                            obj.f3287Q = m3.c.f11724o;
                            obj.f3284H = Integer.valueOf(E6.A().size());
                            obj.f3285L = Integer.valueOf(E6.B().A());
                            obj.f3286M = m3.n.a(E6.B().z());
                            obj.f3287Q = m3.n.b((X0) qVar.f11528X);
                            m3.l n6 = obj.n();
                            e3.m mVar2 = new e3.m(20);
                            mVar2.f7338Q = null;
                            mVar2.f7336L = null;
                            mVar2.f7337M = n6;
                            mVar2.f7338Q = new C1174q(C1668a.a(E6.A().h()));
                            mVar2.f7336L = (Integer) qVar.f11529Y;
                            return mVar2.B();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G | IllegalArgumentException unused2) {
                        throw new GeneralSecurityException("Parsing HmacKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
            case 12:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    try {
                        C1575c D4 = C1575c.D((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (D4.B() == 0) {
                            e3.m mVar3 = new e3.m(19);
                            mVar3.f7337M = null;
                            mVar3.f7338Q = null;
                            mVar3.f7336L = m3.c.f11716f;
                            mVar3.T(D4.z().size());
                            int y2 = D4.A().y();
                            if (y2 >= 10 && 16 >= y2) {
                                mVar3.f7338Q = Integer.valueOf(y2);
                                mVar3.f7336L = m3.f.a((X0) qVar.f11528X);
                                m3.d A6 = mVar3.A();
                                e3.m mVar4 = new e3.m(18);
                                mVar4.f7338Q = null;
                                mVar4.f7336L = null;
                                mVar4.f7337M = A6;
                                mVar4.f7338Q = new C1174q(C1668a.a(D4.z().h()));
                                mVar4.f7336L = (Integer) qVar.f11529Y;
                                return mVar4.z();
                            }
                            throw new GeneralSecurityException(AbstractC0025m0.i(y2, "Invalid tag size for AesCmacParameters: "));
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G | IllegalArgumentException unused3) {
                        throw new GeneralSecurityException("Parsing AesCmacKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        SentryAndroid.lambda$init$0((SentryAndroidOptions) sentryOptions);
    }

    @Override // io.sentry.SentryOptions.BeforeSendCallback
    public SentryEvent execute(SentryEvent sentryEvent, Hint hint) {
        SentryEvent sentryEvent2;
        sentryEvent2 = SentryFlutterPlugin.Companion.setupBeforeSend$lambda$0(sentryEvent, hint);
        return sentryEvent2;
    }

    @Override // io.sentry.util.f
    public Object f() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (DiscardReason discardReason : DiscardReason.values()) {
            for (DataCategory dataCategory : DataCategory.values()) {
                concurrentHashMap.put(new io.sentry.clientreport.c(discardReason.getReason(), dataCategory.getCategory()), new AtomicLong(0L));
            }
        }
        return Collections.unmodifiableMap(concurrentHashMap);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f9353H) {
            case 5:
                G5.i.f("it", iScope);
                iScope.setReplayId(SentryId.EMPTY_ID);
                return;
            default:
                iScope.withPropagationContext(new Z(15, iScope));
                return;
        }
    }
}
