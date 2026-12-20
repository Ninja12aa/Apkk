package S0;

import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC1448j;
import androidx.datastore.preferences.protobuf.C1455q;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.J;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.e0;
import androidx.datastore.preferences.protobuf.l0;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends GeneratedMessageLite<f, a> implements S {
    private static final f DEFAULT_INSTANCE;
    private static volatile a0<f> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private K<String, PreferencesProto$Value> preferences_ = K.f14662b;

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends GeneratedMessageLite.a<f, a> implements S {
        private a() {
            super(f.DEFAULT_INSTANCE);
        }

        public /* synthetic */ a(e eVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final J<String, PreferencesProto$Value> f6729a = J.b(WireFormat$FieldType.STRING, WireFormat$FieldType.MESSAGE, PreferencesProto$Value.H());

        private b() {
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        GeneratedMessageLite.v(f.class, fVar);
    }

    private f() {
    }

    public static f A(FileInputStream fileInputStream) throws A {
        GeneratedMessageLite generatedMessageLiteU = GeneratedMessageLite.u(DEFAULT_INSTANCE, new AbstractC1448j.c(fileInputStream, 4096), C1455q.a());
        if (GeneratedMessageLite.q(generatedMessageLiteU, true)) {
            return (f) generatedMessageLiteU;
        }
        throw new A(new l0(generatedMessageLiteU).getMessage());
    }

    public static K x(f fVar) {
        K<String, PreferencesProto$Value> k10 = fVar.preferences_;
        if (!k10.f14663a) {
            fVar.preferences_ = k10.d();
        }
        return fVar.preferences_;
    }

    public static a z() {
        f fVar = DEFAULT_INSTANCE;
        fVar.getClass();
        return (a) ((GeneratedMessageLite.a) fVar.n(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    public final Object n(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        e eVar = null;
        switch (e.f6728a[methodToInvoke.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a(eVar);
            case 3:
                return new e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f6729a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<f> bVar = PARSER;
                if (bVar == null) {
                    synchronized (f.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b<>(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map<String, PreferencesProto$Value> y() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
