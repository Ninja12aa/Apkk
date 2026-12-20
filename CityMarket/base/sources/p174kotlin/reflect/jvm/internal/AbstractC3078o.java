package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import Qd.e;
import Rd.h;
import com.google.android.gms.internal.mlkit_common.z8;
import com.huawei.hms.framework.common.BundleUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.F;
import p078ee.n;
import p078ee.u;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.E;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.s;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p394yd.C;
import p394yd.C3376n;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lkotlin/reflect/jvm/internal/o;", "", "<init>", "()V", "c", "b", "a", "d", "Lkotlin/reflect/jvm/internal/o$a;", "Lkotlin/reflect/jvm/internal/o$b;", "Lkotlin/reflect/jvm/internal/o$c;", "Lkotlin/reflect/jvm/internal/o$d;", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3078o {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o$a */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/o$a;", "Lkotlin/reflect/jvm/internal/o;", "Ljava/lang/reflect/Field;", "field", "<init>", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3078o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Field f32879a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Field field) {
            super(null);
            Intrinsics.checkNotNullParameter(field, "field");
            this.f32879a = field;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3078o
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32887f() {
            StringBuilder sb2 = new StringBuilder();
            Field field = this.f32879a;
            String name = field.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb2.append(E.a(name));
            sb2.append("()");
            Class<?> type = field.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(C0610f.b(type));
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o$b */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/o$b;", "Lkotlin/reflect/jvm/internal/o;", "Ljava/lang/reflect/Method;", "getterMethod", "setterMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC3078o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Method f32880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Method f32881b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Method getterMethod, @Nullable Method method) {
            super(null);
            Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
            this.f32880a = getterMethod;
            this.f32881b = method;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3078o
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32887f() {
            return z8.f(this.f32880a);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o$c */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/jvm/internal/o$c;", "Lkotlin/reflect/jvm/internal/o;", "Lyd/M;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/metadata/g;", "proto", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$d;", "signature", "LQd/c;", "nameResolver", "LQd/g;", "typeTable", "<init>", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC3078o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final M f32882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final g f32883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final JvmProtoBuf.d f32884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Qd.c f32885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Qd.g f32886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f32887f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Code duplicated, block: B:26:0x0107  */
        public c(@NotNull M descriptor, @NotNull g proto, @NotNull JvmProtoBuf.d signature, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable) {
            String string;
            String string2;
            super(null);
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(proto, "proto");
            Intrinsics.checkNotNullParameter(signature, "signature");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f32882a = descriptor;
            this.f32883b = proto;
            this.f32884c = signature;
            this.f32885d = nameResolver;
            this.f32886e = typeTable;
            if ((signature.f32340b & 4) == 4) {
                string2 = nameResolver.getString(signature.f32343e.f32330c) + nameResolver.getString(signature.f32343e.f32331d);
            } else {
                h.f6633a.getClass();
                Rd.d.a aVarB = h.b(proto, nameResolver, typeTable, true);
                if (aVarB == null) {
                    throw new W0("No field signature for property: " + descriptor);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(E.a(aVarB.f6621a));
                InterfaceC3369g interfaceC3369gE = descriptor.e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
                if (Intrinsics.a(descriptor.getVisibility(), C3376n.f38045d) && (interfaceC3369gE instanceof n)) {
                    ProtoBuf$Class protoBuf$Class = ((n) interfaceC3369gE).f27059f;
                    kotlin.reflect.jvm.internal.impl.protobuf.h.f<ProtoBuf$Class, Integer> classModuleName = JvmProtoBuf.f32277i;
                    Intrinsics.checkNotNullExpressionValue(classModuleName, "classModuleName");
                    Integer num = (Integer) e.a(protoBuf$Class, classModuleName);
                    String name = (num == null || (name = nameResolver.getString(num.intValue())) == null) ? "main" : name;
                    StringBuilder sb3 = new StringBuilder("$");
                    Regex regex = p174kotlin.reflect.jvm.internal.impl.name.g.f32401a;
                    Intrinsics.checkNotNullParameter(name, "name");
                    sb3.append(p174kotlin.reflect.jvm.internal.impl.name.g.f32401a.replace(name, BundleUtil.UNDERLINE_TAG));
                    string = sb3.toString();
                } else if (Intrinsics.a(descriptor.getVisibility(), C3376n.f38042a) && (interfaceC3369gE instanceof C)) {
                    u uVar = ((F) descriptor).f27022F;
                    if (uVar instanceof s) {
                        s sVar = (s) uVar;
                        if (sVar.f31816c != null) {
                            StringBuilder sb4 = new StringBuilder("$");
                            String strE = sVar.f31815b.e();
                            Intrinsics.checkNotNullExpressionValue(strE, "getInternalName(...)");
                            f fVarJ = f.j(StringsKt.S('/', strE, strE));
                            Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                            sb4.append(fVarJ.c());
                            string = sb4.toString();
                        } else {
                            string = "";
                        }
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
                sb2.append(string);
                sb2.append("()");
                sb2.append(aVarB.f6622b);
                string2 = sb2.toString();
            }
            this.f32887f = string2;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3078o
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF32887f() {
            return this.f32887f;
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.o$d */
    /* JADX INFO: compiled from: RuntimeTypeMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/jvm/internal/o$d;", "Lkotlin/reflect/jvm/internal/o;", "Lkotlin/reflect/jvm/internal/m$e;", "getterSignature", "setterSignature", "<init>", "(Lkotlin/reflect/jvm/internal/m$e;Lkotlin/reflect/jvm/internal/m$e;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC3078o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AbstractC3074m.e f32888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final AbstractC3074m.e f32889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull AbstractC3074m.e getterSignature, @Nullable AbstractC3074m.e eVar) {
            super(null);
            Intrinsics.checkNotNullParameter(getterSignature, "getterSignature");
            this.f32888a = getterSignature;
            this.f32889b = eVar;
        }

        @Override // p174kotlin.reflect.jvm.internal.AbstractC3078o
        @NotNull
        /* JADX INFO: renamed from: a */
        public final String getF32887f() {
            return this.f32888a.f32873b;
        }
    }

    private AbstractC3078o() {
    }

    public /* synthetic */ AbstractC3078o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract String getF32887f();
}
