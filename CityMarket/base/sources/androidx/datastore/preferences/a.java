package androidx.datastore.preferences;

import S0.e;
import androidx.datastore.preferences.protobuf.AbstractC1447i;
import androidx.datastore.preferences.protobuf.C1463z;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.d0;
import androidx.datastore.preferences.protobuf.e0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends GeneratedMessageLite<a, C0186a> implements S {
    private static final a DEFAULT_INSTANCE;
    private static volatile a0<a> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C1463z.d<String> strings_ = d0.f14701d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class C0186a extends GeneratedMessageLite.a<a, C0186a> implements S {
        private C0186a() {
            super(a.DEFAULT_INSTANCE);
        }

        public /* synthetic */ C0186a(e eVar) {
            this();
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        GeneratedMessageLite.v(a.class, aVar);
    }

    private a() {
    }

    public static C0186a A() {
        a aVar = DEFAULT_INSTANCE;
        aVar.getClass();
        return (C0186a) ((GeneratedMessageLite.a) aVar.n(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void x(a aVar, Set set) {
        C1463z.d<String> dVar = aVar.strings_;
        if (!dVar.r()) {
            int size = dVar.size();
            aVar.strings_ = dVar.m(size == 0 ? 10 : size * 2);
        }
        List list = aVar.strings_;
        Charset charset = C1463z.f14837a;
        set.getClass();
        if (!(set instanceof D)) {
            if (set instanceof b0) {
                list.addAll(set);
                return;
            }
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(set.size() + list.size());
            }
            int size2 = list.size();
            for (Object obj : set) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size2) + " is null.";
                    for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                        list.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
            return;
        }
        List<?> listO = ((D) set).o();
        D d10 = (D) list;
        int size4 = list.size();
        for (Object obj2 : listO) {
            if (obj2 == null) {
                String str2 = "Element at index " + (d10.size() - size4) + " is null.";
                for (int size5 = d10.size() - 1; size5 >= size4; size5--) {
                    d10.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            if (obj2 instanceof AbstractC1447i) {
                d10.n();
            } else if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                AbstractC1447i.d(0, bArr.length, bArr);
                d10.n();
            } else {
                d10.add((String) obj2);
            }
        }
    }

    public static a y() {
        return DEFAULT_INSTANCE;
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    public final Object n(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        e eVar = null;
        switch (e.f6728a[methodToInvoke.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new C0186a(eVar);
            case 3:
                return new e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<a> bVar = PARSER;
                if (bVar == null) {
                    synchronized (a.class) {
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

    public final C1463z.d z() {
        return this.strings_;
    }
}
