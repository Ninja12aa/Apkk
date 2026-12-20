package p025b9;

import Je.A;
import Je.C0875b;
import Je.C0877d;
import Je.D;
import Je.h;
import Je.r;
import Je.s;
import Je.x;
import com.onesignal.ErrorCode;
import com.onesignal.ErrorSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;
import p174kotlin.text.m;
import p174kotlin.text.n;

/* JADX INFO: compiled from: OneSignalError.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\t\nB!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lb9/g;", "", "", "Lb9/g$c;", "details", "", "cause", "<init>", "(Ljava/util/List;Ljava/lang/Throwable;)V", "b", "c", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f16370b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final r f16371c = s.a(a.f16373a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f16372a;

    /* JADX INFO: compiled from: OneSignalError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LJe/d;", "", "invoke", "(LJe/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<C0877d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16373a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C0877d c0877d) {
            C0877d Json = c0877d;
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.f4055c = true;
            Json.f4056d = false;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OneSignalError.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lb9/g$b;", "", "<init>", "()V", "LJe/a;", "json", "LJe/a;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static String a(A a10, String str) {
            String f4095c;
            Object obj = a10.get(str);
            D d10 = obj instanceof D ? (D) obj : null;
            if (d10 == null) {
                return null;
            }
            if (d10 instanceof x) {
                d10 = null;
            }
            if (d10 == null || (f4095c = d10.getF4095c()) == null || f4095c.length() <= 0) {
                return null;
            }
            return f4095c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Long] */
        /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Double] */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r3v0, types: [Je.h] */
        /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
        public static Object b(h hVar) {
            ?? arrayList;
            if (hVar instanceof x) {
                return null;
            }
            if (hVar instanceof D) {
                D d10 = (D) hVar;
                if (d10.getF4093a()) {
                    return d10.getF4095c();
                }
                if (n.j(d10.getF4095c(), "true", true)) {
                    return Boolean.TRUE;
                }
                if (n.j(d10.getF4095c(), "false", true)) {
                    return Boolean.FALSE;
                }
                arrayList = StringsKt.W(d10.getF4095c());
                if (arrayList == 0 && (arrayList = m.e(d10.getF4095c())) == 0) {
                    return d10.getF4095c();
                }
            } else {
                if (hVar instanceof A) {
                    return c((A) hVar);
                }
                if (!(hVar instanceof C0875b)) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterable<h> iterable = (Iterable) hVar;
                arrayList = new ArrayList(q.m(iterable, 10));
                for (h hVar2 : iterable) {
                    g.f16370b.getClass();
                    arrayList.add(b(hVar2));
                }
            }
            return arrayList;
        }

        public static LinkedHashMap c(A a10) {
            Set<Map.Entry<String, h>> setEntrySet = a10.f4034a.entrySet();
            int iC = H.c(q.m(setEntrySet, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                b bVar = g.f16370b;
                h hVar = (h) entry.getValue();
                bVar.getClass();
                Pair pair = new Pair(key, b(hVar));
                linkedHashMap.put(pair.f31174a, pair.f31175b);
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: compiled from: OneSignalError.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fBO\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lb9/g$c;", "", "Lcom/onesignal/ErrorCode;", "code", "", "backendCode", "", "httpStatus", "message", "Lcom/onesignal/ErrorSource;", "source", "", "meta", "<init>", "(Lcom/onesignal/ErrorCode;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/onesignal/ErrorSource;Ljava/util/Map;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final a f16374g = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ErrorCode f16375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f16376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Integer f16377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f16378d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final ErrorSource f16379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final Map<String, Object> f16380f;

        /* JADX INFO: compiled from: OneSignalError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lb9/g$c$a;", "", "<init>", "()V", "", "KEY_BACKEND_CODE", "Ljava/lang/String;", "KEY_CODE", "KEY_HTTP_STATUS", "KEY_MESSAGE", "KEY_META", "KEY_SOURCE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static c a(a aVar, ErrorCode code, String str, Integer num, String str2, Map map) {
                ErrorSource source = code.getSource();
                aVar.getClass();
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(source, "source");
                return new c(code, str, num, str2, source, map != null ? Collections.unmodifiableMap(new LinkedHashMap(map)) : null, null);
            }
        }

        private c(ErrorCode errorCode, String str, Integer num, String str2, ErrorSource errorSource, Map<String, ? extends Object> map) {
            this.f16375a = errorCode;
            this.f16376b = str;
            this.f16377c = num;
            this.f16378d = str2;
            this.f16379e = errorSource;
            this.f16380f = map;
        }

        public /* synthetic */ c(ErrorCode errorCode, String str, Integer num, String str2, ErrorSource errorSource, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(errorCode, str, num, str2, errorSource, map);
        }

        @NotNull
        public final String toString() {
            return "Detail(code=" + this.f16375a + ", source=" + this.f16379e + ", backendCode=" + this.f16376b + ", httpStatus=" + this.f16377c + ", message=" + this.f16378d + ", meta=" + this.f16380f + ')';
        }
    }

    private g(List<c> list, Throwable th) {
        List<c> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.i0(list));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        this.f16372a = listUnmodifiableList;
        if (listUnmodifiableList.isEmpty()) {
            throw new IllegalArgumentException("OneSignalError requires at least one Detail.");
        }
    }

    public /* synthetic */ g(List list, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, th);
    }

    @NotNull
    public final String toString() {
        return "OneSignalError(details=" + this.f16372a + ')';
    }
}
