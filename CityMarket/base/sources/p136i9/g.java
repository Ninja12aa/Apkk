package p136i9;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p104g9.b;
import p104g9.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.n;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Li9/g;", "Lg9/d;", "Li9/a;", "_parentModel", "", "_parentProperty", "<init>", "(Li9/g;Ljava/lang/String;)V", "", "", "c", "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "data", "value", "getId", "()Ljava/lang/String;", "W", "(Ljava/lang/String;)V", "id", "", "getHasSubscribers", "()Z", "hasSubscribers", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class g implements d<p136i9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public g f28809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f28810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Map<String, Object> data;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b<p136i9.a> f28812d;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li9/a;", "it", "", "invoke", "(Li9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p136i9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f28813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f28814b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, String str) {
            super(1);
            this.f28813a = hVar;
            this.f28814b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p136i9.a aVar) {
            p136i9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a(this.f28813a, this.f28814b);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public g(@Nullable g gVar, @Nullable String str) throws Exception {
        this.f28809a = gVar;
        this.f28810b = str;
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.data = mapSynchronizedMap;
        this.f28812d = new b<>();
        g gVar2 = this.f28809a;
        if (gVar2 != null && str == null) {
            throw new Exception("If parent model is set, parent property must also be set.");
        }
        if (gVar2 == null && str != null) {
            throw new Exception("If parent property is set, parent model must also be set.");
        }
    }

    public /* synthetic */ g(g gVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : gVar, (i10 & 2) != 0 ? null : str);
    }

    public static Boolean K(g gVar, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (Boolean) gVar.J(name, null);
    }

    public static Double L(Wb.a aVar, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objJ = aVar.J(name, null);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof Double) {
            return (Double) objJ;
        }
        if (objJ instanceof Float) {
            return Double.valueOf(((Number) objJ).floatValue());
        }
        if (objJ instanceof Integer) {
            return Double.valueOf(((Number) objJ).intValue());
        }
        return objJ instanceof Long ? Double.valueOf(((Number) objJ).longValue()) : (Double) objJ;
    }

    public static void T(g gVar, String name, String value, boolean z10, int i10) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        gVar.a0(name, value, "NORMAL", z10);
    }

    public static void U(g gVar, String name, BigDecimal value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        gVar.a0(name, value != null ? value.toString() : null, "NORMAL", false);
    }

    public static void V(g gVar, String name, boolean z10, String tag, boolean z11, int i10) {
        if ((i10 & 4) != 0) {
            tag = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        gVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Boolean boolValueOf = Boolean.valueOf(z10);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        gVar.a0(name, boolValueOf, tag, z11);
    }

    public static void X(g gVar, String name, int i10, String tag, int i11) {
        if ((i11 & 4) != 0) {
            tag = "NORMAL";
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Integer numValueOf = Integer.valueOf(i10);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        gVar.a0(name, numValueOf, tag, false);
    }

    public static void Y(g gVar, String name, List value, String tag, int i10) {
        if ((i10 & 4) != 0) {
            tag = "NORMAL";
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        gVar.a0(name, value, tag, false);
    }

    public static void Z(g gVar, String name, long j10) {
        gVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        Long lValueOf = Long.valueOf(j10);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        gVar.a0(name, lValueOf, "NORMAL", false);
    }

    public static /* synthetic */ void b0(g gVar, String str, Object obj, String str2, int i10) {
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        gVar.a0(str, obj, str2, false);
    }

    public static void c0(g gVar, String name, Boolean bool) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        gVar.a0(name, bool, "NORMAL", false);
    }

    public static void d0(Wb.a aVar, String name, Double d10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("NORMAL", "tag");
        aVar.a0(name, d10, "NORMAL", false);
    }

    public static void e0(g gVar, String name, String str, String tag, int i10) {
        if ((i10 & 4) != 0) {
            tag = "NORMAL";
        }
        gVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        gVar.a0(name, str, tag, false);
    }

    public static void f0(g gVar, String name, String value, String tag, int i10) {
        if ((i10 & 4) != 0) {
            tag = "NORMAL";
        }
        gVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        gVar.a0(name, value, tag, false);
    }

    public static BigDecimal v(g gVar, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(name, "name");
        BigDecimal bigDecimal = null;
        Object objJ = gVar.J(name, null);
        if (objJ != null) {
            if (objJ instanceof Integer) {
                bigDecimal = new BigDecimal(((Number) objJ).intValue());
            } else if (objJ instanceof Long) {
                bigDecimal = new BigDecimal(((Number) objJ).longValue());
            } else if (objJ instanceof Float) {
                bigDecimal = new BigDecimal(((Number) objJ).floatValue());
            } else if (objJ instanceof Double) {
                bigDecimal = new BigDecimal(((Number) objJ).doubleValue());
            } else {
                bigDecimal = objJ instanceof String ? new BigDecimal((String) objJ) : (BigDecimal) objJ;
            }
        }
        Intrinsics.d(bigDecimal, "null cannot be cast to non-null type java.math.BigDecimal");
        return bigDecimal;
    }

    public final boolean D(@NotNull String name, @Nullable Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(name, "name");
        Boolean bool = (Boolean) J(name, function0);
        Intrinsics.d(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }

    public final int H(@NotNull String name, @Nullable Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numM = M(name, function0);
        Intrinsics.d(numM, "null cannot be cast to non-null type kotlin.Int");
        return numM.intValue();
    }

    public final long I(@NotNull String name, @Nullable Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Long lN = N(name, function0);
        Intrinsics.d(lN, "null cannot be cast to non-null type kotlin.Long");
        return lN.longValue();
    }

    @Nullable
    public final Object J(@NotNull String name, @Nullable Function0<? extends Object> function0) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        synchronized (this.data) {
            try {
                if (this.data.containsKey(name) || function0 == null) {
                    objInvoke = this.data.get(name);
                } else {
                    objInvoke = function0.invoke();
                    this.data.put(name, objInvoke);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objInvoke;
    }

    @Nullable
    public final Integer M(@NotNull String name, @Nullable Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objJ = J(name, function0);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof Integer) {
            return (Integer) objJ;
        }
        if (objJ instanceof Long) {
            return Integer.valueOf((int) ((Number) objJ).longValue());
        }
        if (objJ instanceof Float) {
            return Integer.valueOf((int) ((Number) objJ).floatValue());
        }
        return objJ instanceof Double ? Integer.valueOf((int) ((Number) objJ).doubleValue()) : (Integer) objJ;
    }

    @Nullable
    public final Long N(@NotNull String name, @Nullable Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objJ = J(name, function0);
        if (objJ == null) {
            return null;
        }
        if (objJ instanceof Long) {
            return (Long) objJ;
        }
        if (objJ instanceof Integer) {
            return Long.valueOf(((Number) objJ).intValue());
        }
        if (objJ instanceof Float) {
            return Long.valueOf((long) ((Number) objJ).floatValue());
        }
        return objJ instanceof Double ? Long.valueOf((long) ((Number) objJ).doubleValue()) : (Long) objJ;
    }

    @Nullable
    public final String O(@NotNull String name, @Nullable Function0<String> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (String) J(name, function0);
    }

    @NotNull
    public final String P(@NotNull String name, @Nullable Function0<String> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strO = O(name, function0);
        Intrinsics.d(strO, "null cannot be cast to non-null type kotlin.String");
        return strO;
    }

    public final void Q(@NotNull JSONObject jsonObject) {
        Method method;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        synchronized (this.data) {
            try {
                this.data.clear();
                Iterator<String> itKeys = jsonObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jsonObject.get(next);
                    if (obj instanceof JSONObject) {
                        Intrinsics.c(next);
                        g gVarN = n(next, (JSONObject) obj);
                        if (gVarN != null) {
                            this.data.put(next, gVarN);
                        }
                    } else if (obj instanceof JSONArray) {
                        Intrinsics.c(next);
                        List<?> listL = l(next, (JSONArray) obj);
                        if (listL != null) {
                            this.data.put(next, listL);
                        }
                    } else {
                        Method[] methods = getClass().getMethods();
                        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                        int length = methods.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                method = null;
                                break;
                            }
                            method = methods[i10];
                            if (!Intrinsics.a(method.getReturnType(), Void.class)) {
                                if (n.j(method.getName(), "get" + next, true)) {
                                    break;
                                }
                            }
                            i10++;
                        }
                        Class<?> returnType = method != null ? method.getReturnType() : null;
                        if (Intrinsics.a(returnType, Double.TYPE) ? true : Intrinsics.a(returnType, Double.class)) {
                            Map<String, Object> map = this.data;
                            Intrinsics.c(next);
                            map.put(next, Double.valueOf(jsonObject.getDouble(next)));
                        } else {
                            if (Intrinsics.a(returnType, Long.TYPE) ? true : Intrinsics.a(returnType, Long.class)) {
                                Map<String, Object> map2 = this.data;
                                Intrinsics.c(next);
                                map2.put(next, Long.valueOf(jsonObject.getLong(next)));
                            } else {
                                if (Intrinsics.a(returnType, Float.TYPE) ? true : Intrinsics.a(returnType, Float.class)) {
                                    Map<String, Object> map3 = this.data;
                                    Intrinsics.c(next);
                                    map3.put(next, Float.valueOf((float) jsonObject.getDouble(next)));
                                } else {
                                    if (Intrinsics.a(returnType, Integer.TYPE) ? true : Intrinsics.a(returnType, Integer.class)) {
                                        Map<String, Object> map4 = this.data;
                                        Intrinsics.c(next);
                                        map4.put(next, Integer.valueOf(jsonObject.getInt(next)));
                                    } else {
                                        if (Intrinsics.a(returnType, Boolean.TYPE) ? true : Intrinsics.a(returnType, Boolean.class)) {
                                            Map<String, Object> map5 = this.data;
                                            Intrinsics.c(next);
                                            map5.put(next, Boolean.valueOf(jsonObject.getBoolean(next)));
                                        } else {
                                            if (Intrinsics.a(returnType, String.class) ? true : Intrinsics.a(returnType, String.class)) {
                                                Map<String, Object> map6 = this.data;
                                                Intrinsics.c(next);
                                                map6.put(next, jsonObject.getString(next));
                                            } else {
                                                Map<String, Object> map7 = this.data;
                                                Intrinsics.c(next);
                                                map7.put(next, jsonObject.get(next));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R(@NotNull g model, @Nullable String str) {
        Map mapO;
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (model.data) {
            mapO = I.o(model.data);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapO.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof g) {
                ((g) value).f28809a = this;
                linkedHashMap.put(str2, value);
            } else {
                linkedHashMap.put(str2, value);
            }
        }
        if (str != null) {
            linkedHashMap.put("id", str);
        }
        synchronized (this.data) {
            this.data.clear();
            this.data.putAll(linkedHashMap);
            Unit unit = Unit.f31176a;
        }
    }

    public final void S(String str, String str2, String str3, Object obj, Object obj2) {
        this.f28812d.a(new a(new h(this, str, str2, obj, obj2), str3));
        if (this.f28809a != null) {
            String str4 = this.f28810b + '.' + str;
            g gVar = this.f28809a;
            Intrinsics.c(gVar);
            gVar.S(str4, str2, str3, obj, obj2);
        }
    }

    public final void W(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        f0(this, "id", value, null, 12);
    }

    public final void a0(@NotNull String name, @Nullable Object obj, @NotNull String tag, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object obj2 = this.data.get(name);
        synchronized (this.data) {
            try {
                if (!Intrinsics.a(obj2, obj) || z10) {
                    if (obj != null) {
                        this.data.put(name, obj);
                    } else if (this.data.containsKey(name)) {
                        this.data.remove(name);
                    }
                    Unit unit = Unit.f31176a;
                    S(name, name, tag, obj2, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final JSONObject g0() {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.data) {
            try {
                for (Map.Entry<String, Object> entry : this.data.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof g) {
                        jSONObject.put(entry.getKey(), ((g) value).g0());
                    } else if (value instanceof List) {
                        JSONArray jSONArray = new JSONArray();
                        for (Object obj : (List) value) {
                            if (obj instanceof g) {
                                jSONArray.put(((g) obj).g0());
                            } else {
                                jSONArray.put(obj);
                            }
                        }
                        jSONObject.put(entry.getKey(), jSONArray);
                    } else {
                        jSONObject.put(entry.getKey(), value);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    @NotNull
    public final Map<String, Object> getData() {
        return this.data;
    }

    public boolean getHasSubscribers() {
        return this.f28812d.l();
    }

    @NotNull
    public final String getId() {
        return P("id", null);
    }

    @Nullable
    public List<?> l(@NotNull String property, @NotNull JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        return null;
    }

    @Nullable
    public g n(@NotNull String property, @NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return null;
    }

    @NotNull
    public final Object u(@NotNull String name, @Nullable Function0<? extends Object> function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object objJ = J(name, function0);
        Intrinsics.d(objJ, "null cannot be cast to non-null type kotlin.Any");
        return objJ;
    }
}
