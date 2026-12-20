package p155jc;

import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.W0;
import io.constructor.data.model.browse.BrowseResponse;
import io.flutter.plugin.common.MethodChannel;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.q;
import okhttp3.Request;
import okhttp3.ResponseBody;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p174kotlin.text.s;
import p316te.C0;
import p316te.C3279g;
import p316te.G;
import p316te.X;
import retrofit2.Response;

/* JADX INFO: compiled from: ConstructorChannelHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.vinneren.lacomer.ConstructorChannelHandler$browse$1", f = "ConstructorChannelHandler.kt", l = {540, 555, 567}, m = "invokeSuspend", v = 2)
public final class c extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p155jc.a f30667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f30669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f30670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<String> f30671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f30672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, List<String>>> f30673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f30674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f30675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f30676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f30677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30678m;

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$browse$1$1", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BrowseResponse f30681c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MethodChannel.Result result, p155jc.a aVar, BrowseResponse browseResponse, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f30679a = result;
            this.f30680b = aVar;
            this.f30681c = browseResponse;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f30679a, this.f30680b, this.f30681c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            this.f30679a.success(p155jc.a.a(this.f30680b, this.f30681c));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$browse$1$2", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map<String, Object> f30684c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MethodChannel.Result result, Exception exc, Map<String, ? extends Object> map, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f30682a = result;
            this.f30683b = exc;
            this.f30684c = map;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f30682a, this.f30683b, this.f30684c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Exception exc = this.f30683b;
            String localizedMessage = exc.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = exc.getMessage();
            }
            this.f30682a.error("BROWSE_ERROR", localizedMessage, this.f30684c);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: jc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/constructor/data/model/browse/BrowseResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$browse$1$response$1", f = "ConstructorChannelHandler.kt", l = {541}, m = "invokeSuspend", v = 2)
    public static final class C0378c extends i implements Function1<p045cd.b<? super BrowseResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f30686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f30687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f30689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<String> f30690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f30691g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ List<Pair<String, List<String>>> f30692h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ int f30693i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f30694j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f30695k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ String f30696l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0378c(String str, List<String> list, p155jc.a aVar, String str2, List<String> list2, String str3, List<? extends Pair<String, ? extends List<String>>> list3, int i10, int i11, String str4, String str5, p045cd.b<? super C0378c> bVar) {
            super(1, bVar);
            this.f30686b = str;
            this.f30687c = list;
            this.f30688d = aVar;
            this.f30689e = str2;
            this.f30690f = list2;
            this.f30691g = str3;
            this.f30692h = list3;
            this.f30693i = i10;
            this.f30694j = i11;
            this.f30695k = str4;
            this.f30696l = str5;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new C0378c(this.f30686b, this.f30687c, this.f30688d, this.f30689e, this.f30690f, this.f30691g, this.f30692h, this.f30693i, this.f30694j, this.f30695k, this.f30696l, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super BrowseResponse> bVar) {
            return ((C0378c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            List<String> listD;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f30685a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            p282rc.b bVar = p282rc.b.f35679a;
            String str = this.f30689e;
            p155jc.a aVar = this.f30688d;
            List<String> listB = this.f30687c;
            if (listB == null) {
                listB = p155jc.a.b(aVar, str);
            }
            List<String> list = listB;
            List<String> list2 = this.f30690f;
            if (list2 == null) {
                Regex regex = p155jc.a.f30653b;
                aVar.getClass();
                listD = p155jc.a.d(str);
            } else {
                listD = list2;
            }
            Map<String, Object> map = p155jc.a.f30654c;
            Integer num = new Integer(this.f30693i);
            Integer num2 = new Integer(this.f30694j);
            this.f30685a = 1;
            bVar.getClass();
            ArrayList arrayListB = p282rc.b.b(bVar, null, null, null, num, num2, this.f30695k, this.f30696l, null, list, null, null, this.f30692h, listD, null, null, null, null, null, null, null, null, map, null, null, 905936918);
            p298sc.a aVar2 = p282rc.b.f35680b;
            if (aVar2 == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            Object[] array = arrayListB.toArray(new Pair[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            Object objL = aVar2.f35955a.l(android.support.v4.media.session.c.k(W0.f24417c, C1443e.m(2, "browse/%s/%s", "format(this, *args)", new Object[]{this.f30691g, this.f30686b}), p298sc.a.a((Pair[]) array)), this);
            return objL == coroutineSingletons ? coroutineSingletons : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(p155jc.a aVar, String str, List<String> list, String str2, List<String> list2, String str3, List<? extends Pair<String, ? extends List<String>>> list3, int i10, int i11, String str4, String str5, MethodChannel.Result result, p045cd.b<? super c> bVar) {
        super(2, bVar);
        this.f30667b = aVar;
        this.f30668c = str;
        this.f30669d = list;
        this.f30670e = str2;
        this.f30671f = list2;
        this.f30672g = str3;
        this.f30673h = list3;
        this.f30674i = i10;
        this.f30675j = i11;
        this.f30676k = str4;
        this.f30677l = str5;
        this.f30678m = result;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new c(this.f30667b, this.f30668c, this.f30669d, this.f30670e, this.f30671f, this.f30672g, this.f30673h, this.f30674i, this.f30675j, this.f30676k, this.f30677l, this.f30678m, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014c A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0152 A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0180 A[Catch: all -> 0x010d, TryCatch #8 {all -> 0x010d, blocks: (B:58:0x00fb, B:60:0x010a, B:64:0x0111, B:66:0x012b, B:68:0x013a, B:70:0x014c, B:73:0x0152, B:75:0x015a, B:76:0x015d, B:78:0x0180, B:80:0x0186, B:82:0x0195), top: B:114:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01be  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:96:0x020e A[RETURN] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        p155jc.a aVar;
        MethodChannel.Result result;
        String str;
        Exception exc;
        Class<?> superclass;
        Object objInvoke;
        Integer num;
        Object objInvoke2;
        LinkedHashMap linkedHashMapI;
        Object objInvoke3;
        Object objInvoke4;
        String strReplace;
        String string;
        Object objInvoke5;
        String str2;
        String strA;
        Object obj2;
        Object obj3;
        Object obj4;
        C0 c10;
        b bVar;
        p155jc.a aVar2;
        MethodChannel.Result result2;
        String str3;
        Object objC;
        BrowseResponse browseResponse;
        C0 c11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30666a;
        p155jc.a aVar3 = this.f30667b;
        MethodChannel.Result result3 = this.f30678m;
        try {
            try {
                try {
                    try {
                        try {
                            if (i10 != 0) {
                                if (i10 == 1) {
                                    q.b(obj);
                                    objC = obj;
                                    aVar2 = aVar3;
                                    result2 = result3;
                                    str3 = "ConstructorIO";
                                } else {
                                    if (i10 != 2 && i10 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    q.b(obj);
                                }
                                return Unit.f31176a;
                            }
                            q.b(obj);
                            p155jc.a aVar4 = this.f30667b;
                            aVar2 = aVar3;
                            try {
                                result2 = result3;
                                try {
                                    str3 = "ConstructorIO";
                                    try {
                                        C0378c c0378c = new C0378c(this.f30668c, this.f30669d, aVar4, this.f30670e, this.f30671f, this.f30672g, this.f30673h, this.f30674i, this.f30675j, this.f30676k, this.f30677l, null);
                                        this.f30666a = 1;
                                        objC = p155jc.a.c(aVar4, "browse", c0378c, this);
                                        coroutineSingletons = coroutineSingletons;
                                        if (objC == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        aVar = aVar2;
                                        result = result2;
                                        str = str3;
                                        coroutineSingletons = coroutineSingletons;
                                        exc = e;
                                        Regex regex = p155jc.a.f30653b;
                                        aVar.getClass();
                                        superclass = exc.getClass();
                                        while (superclass != null && !superclass.getName().equals("retrofit2.HttpException")) {
                                            superclass = superclass.getSuperclass();
                                        }
                                        if (superclass == null) {
                                            linkedHashMapI = null;
                                        } else {
                                            try {
                                                objInvoke = superclass.getMethod("code", null).invoke(exc, null);
                                                if (objInvoke instanceof Integer) {
                                                    num = (Integer) objInvoke;
                                                } else {
                                                    num = null;
                                                }
                                                objInvoke2 = superclass.getMethod("response", null).invoke(exc, null);
                                                linkedHashMapI = I.i(new Pair(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, num));
                                                if (objInvoke2 != null) {
                                                    objInvoke3 = Response.class.getMethod("errorBody", null).invoke(objInvoke2, null);
                                                    if (objInvoke3 != null) {
                                                        ResponseBody.Companion companion = ResponseBody.INSTANCE;
                                                        objInvoke5 = ResponseBody.class.getMethod("string", null).invoke(objInvoke3, null);
                                                        if (objInvoke5 instanceof String) {
                                                            str2 = (String) objInvoke5;
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (str2 != null) {
                                                            strA = s.A(2000, str2);
                                                        } else {
                                                            strA = null;
                                                        }
                                                        linkedHashMapI.put("body", strA);
                                                    }
                                                    objInvoke4 = Request.class.getMethod("url", null).invoke(okhttp3.Response.class.getMethod("request", null).invoke(Response.class.getMethod("raw", null).invoke(objInvoke2, null), null), null);
                                                    if (objInvoke4 != null || (string = objInvoke4.toString()) == null) {
                                                        strReplace = null;
                                                    } else {
                                                        strReplace = new Regex("([?&]key=)[^&]*").replace(string, "$1<redacted>");
                                                    }
                                                    linkedHashMapI.put("url", strReplace);
                                                }
                                            } catch (Throwable th) {
                                                Log.w(str, "No se pudo extraer detalle HTTP: ".concat(th.getClass().getSimpleName()));
                                                linkedHashMapI = null;
                                                if (linkedHashMapI != null) {
                                                    obj2 = linkedHashMapI.get(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
                                                } else {
                                                    obj2 = null;
                                                }
                                                if (linkedHashMapI != null) {
                                                    obj3 = linkedHashMapI.get("url");
                                                } else {
                                                    obj3 = null;
                                                }
                                                if (linkedHashMapI != null) {
                                                    obj4 = linkedHashMapI.get("body");
                                                } else {
                                                    obj4 = null;
                                                }
                                                Log.e(str, "BROWSE_ERROR → filterValue='" + this.f30668c + "' status=" + obj2 + " url=" + obj3 + " body=" + obj4 + ": " + exc.getMessage());
                                                Ae.b bVar2 = X.f36277a;
                                                c10 = p395ye.s.f38119a;
                                                bVar = new b(result, exc, linkedHashMapI, null);
                                                this.f30666a = 3;
                                                if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                return Unit.f31176a;
                                            }
                                        }
                                        if (linkedHashMapI != null) {
                                            obj2 = linkedHashMapI.get(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
                                        } else {
                                            obj2 = null;
                                        }
                                        if (linkedHashMapI != null) {
                                            obj3 = linkedHashMapI.get("url");
                                        } else {
                                            obj3 = null;
                                        }
                                        if (linkedHashMapI != null) {
                                            obj4 = linkedHashMapI.get("body");
                                        } else {
                                            obj4 = null;
                                        }
                                        Log.e(str, "BROWSE_ERROR → filterValue='" + this.f30668c + "' status=" + obj2 + " url=" + obj3 + " body=" + obj4 + ": " + exc.getMessage());
                                        Ae.b bVar3 = X.f36277a;
                                        c10 = p395ye.s.f38119a;
                                        bVar = new b(result, exc, linkedHashMapI, null);
                                        this.f30666a = 3;
                                        if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        return Unit.f31176a;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    str = "ConstructorIO";
                                    aVar = aVar2;
                                    result = result2;
                                    exc = e;
                                    Regex regex2 = p155jc.a.f30653b;
                                    aVar.getClass();
                                    superclass = exc.getClass();
                                    while (superclass != null) {
                                        superclass = superclass.getSuperclass();
                                    }
                                    if (superclass == null) {
                                        linkedHashMapI = null;
                                    } else {
                                        objInvoke = superclass.getMethod("code", null).invoke(exc, null);
                                        if (objInvoke instanceof Integer) {
                                            num = (Integer) objInvoke;
                                        } else {
                                            num = null;
                                        }
                                        objInvoke2 = superclass.getMethod("response", null).invoke(exc, null);
                                        linkedHashMapI = I.i(new Pair(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, num));
                                        if (objInvoke2 != null) {
                                            objInvoke3 = Response.class.getMethod("errorBody", null).invoke(objInvoke2, null);
                                            if (objInvoke3 != null) {
                                                ResponseBody.Companion companion2 = ResponseBody.INSTANCE;
                                                objInvoke5 = ResponseBody.class.getMethod("string", null).invoke(objInvoke3, null);
                                                if (objInvoke5 instanceof String) {
                                                    str2 = (String) objInvoke5;
                                                } else {
                                                    str2 = null;
                                                }
                                                if (str2 != null) {
                                                    strA = s.A(2000, str2);
                                                } else {
                                                    strA = null;
                                                }
                                                linkedHashMapI.put("body", strA);
                                            }
                                            objInvoke4 = Request.class.getMethod("url", null).invoke(okhttp3.Response.class.getMethod("request", null).invoke(Response.class.getMethod("raw", null).invoke(objInvoke2, null), null), null);
                                            if (objInvoke4 != null) {
                                                strReplace = null;
                                            } else {
                                                strReplace = null;
                                            }
                                            linkedHashMapI.put("url", strReplace);
                                        }
                                    }
                                    if (linkedHashMapI != null) {
                                        obj2 = linkedHashMapI.get(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
                                    } else {
                                        obj2 = null;
                                    }
                                    if (linkedHashMapI != null) {
                                        obj3 = linkedHashMapI.get("url");
                                    } else {
                                        obj3 = null;
                                    }
                                    if (linkedHashMapI != null) {
                                        obj4 = linkedHashMapI.get("body");
                                    } else {
                                        obj4 = null;
                                    }
                                    Log.e(str, "BROWSE_ERROR → filterValue='" + this.f30668c + "' status=" + obj2 + " url=" + obj3 + " body=" + obj4 + ": " + exc.getMessage());
                                    Ae.b bVar4 = X.f36277a;
                                    c10 = p395ye.s.f38119a;
                                    bVar = new b(result, exc, linkedHashMapI, null);
                                    this.f30666a = 3;
                                    if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    return Unit.f31176a;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                result = result3;
                                str = "ConstructorIO";
                                aVar = aVar2;
                            }
                            a aVar5 = new a(result, aVar, browseResponse, null);
                            this.f30666a = 2;
                            if (C3279g.h(c11, aVar5, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            exc = e;
                            Regex regex3 = p155jc.a.f30653b;
                            aVar.getClass();
                            superclass = exc.getClass();
                            while (superclass != null) {
                                superclass = superclass.getSuperclass();
                            }
                            if (superclass == null) {
                                linkedHashMapI = null;
                            } else {
                                objInvoke = superclass.getMethod("code", null).invoke(exc, null);
                                if (objInvoke instanceof Integer) {
                                    num = (Integer) objInvoke;
                                } else {
                                    num = null;
                                }
                                objInvoke2 = superclass.getMethod("response", null).invoke(exc, null);
                                linkedHashMapI = I.i(new Pair(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, num));
                                if (objInvoke2 != null) {
                                    objInvoke3 = Response.class.getMethod("errorBody", null).invoke(objInvoke2, null);
                                    if (objInvoke3 != null) {
                                        ResponseBody.Companion companion3 = ResponseBody.INSTANCE;
                                        objInvoke5 = ResponseBody.class.getMethod("string", null).invoke(objInvoke3, null);
                                        if (objInvoke5 instanceof String) {
                                            str2 = (String) objInvoke5;
                                        } else {
                                            str2 = null;
                                        }
                                        if (str2 != null) {
                                            strA = s.A(2000, str2);
                                        } else {
                                            strA = null;
                                        }
                                        linkedHashMapI.put("body", strA);
                                    }
                                    objInvoke4 = Request.class.getMethod("url", null).invoke(okhttp3.Response.class.getMethod("request", null).invoke(Response.class.getMethod("raw", null).invoke(objInvoke2, null), null), null);
                                    if (objInvoke4 != null) {
                                        strReplace = null;
                                    } else {
                                        strReplace = null;
                                    }
                                    linkedHashMapI.put("url", strReplace);
                                }
                            }
                            if (linkedHashMapI != null) {
                                obj2 = linkedHashMapI.get(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
                            } else {
                                obj2 = null;
                            }
                            if (linkedHashMapI != null) {
                                obj3 = linkedHashMapI.get("url");
                            } else {
                                obj3 = null;
                            }
                            if (linkedHashMapI != null) {
                                obj4 = linkedHashMapI.get("body");
                            } else {
                                obj4 = null;
                            }
                            Log.e(str, "BROWSE_ERROR → filterValue='" + this.f30668c + "' status=" + obj2 + " url=" + obj3 + " body=" + obj4 + ": " + exc.getMessage());
                            Ae.b bVar5 = X.f36277a;
                            c10 = p395ye.s.f38119a;
                            bVar = new b(result, exc, linkedHashMapI, null);
                            this.f30666a = 3;
                            if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        Ae.b bVar6 = X.f36277a;
                        c11 = p395ye.s.f38119a;
                        aVar = aVar2;
                        result = result2;
                    } catch (Exception e14) {
                        e = e14;
                        aVar = aVar2;
                        result = result2;
                        exc = e;
                        Regex regex4 = p155jc.a.f30653b;
                        aVar.getClass();
                        superclass = exc.getClass();
                        while (superclass != null) {
                            superclass = superclass.getSuperclass();
                        }
                        if (superclass == null) {
                            linkedHashMapI = null;
                        } else {
                            objInvoke = superclass.getMethod("code", null).invoke(exc, null);
                            if (objInvoke instanceof Integer) {
                                num = (Integer) objInvoke;
                            } else {
                                num = null;
                            }
                            objInvoke2 = superclass.getMethod("response", null).invoke(exc, null);
                            linkedHashMapI = I.i(new Pair(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, num));
                            if (objInvoke2 != null) {
                                objInvoke3 = Response.class.getMethod("errorBody", null).invoke(objInvoke2, null);
                                if (objInvoke3 != null) {
                                    ResponseBody.Companion companion4 = ResponseBody.INSTANCE;
                                    objInvoke5 = ResponseBody.class.getMethod("string", null).invoke(objInvoke3, null);
                                    if (objInvoke5 instanceof String) {
                                        str2 = (String) objInvoke5;
                                    } else {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                        strA = s.A(2000, str2);
                                    } else {
                                        strA = null;
                                    }
                                    linkedHashMapI.put("body", strA);
                                }
                                objInvoke4 = Request.class.getMethod("url", null).invoke(okhttp3.Response.class.getMethod("request", null).invoke(Response.class.getMethod("raw", null).invoke(objInvoke2, null), null), null);
                                if (objInvoke4 != null) {
                                    strReplace = null;
                                } else {
                                    strReplace = null;
                                }
                                linkedHashMapI.put("url", strReplace);
                            }
                        }
                        if (linkedHashMapI != null) {
                            obj2 = linkedHashMapI.get(HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
                        } else {
                            obj2 = null;
                        }
                        if (linkedHashMapI != null) {
                            obj3 = linkedHashMapI.get("url");
                        } else {
                            obj3 = null;
                        }
                        if (linkedHashMapI != null) {
                            obj4 = linkedHashMapI.get("body");
                        } else {
                            obj4 = null;
                        }
                        Log.e(str, "BROWSE_ERROR → filterValue='" + this.f30668c + "' status=" + obj2 + " url=" + obj3 + " body=" + obj4 + ": " + exc.getMessage());
                        Ae.b bVar7 = X.f36277a;
                        c10 = p395ye.s.f38119a;
                        bVar = new b(result, exc, linkedHashMapI, null);
                        this.f30666a = 3;
                        if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    Log.d(str, "browse OK");
                } catch (Exception e15) {
                    e = e15;
                }
                browseResponse = (BrowseResponse) objC;
                str = str3;
            } catch (Exception e16) {
                e = e16;
                aVar = aVar2;
                result = result2;
                str = str3;
            }
        } catch (Exception e17) {
            e = e17;
            aVar = aVar3;
            result = result3;
            str = "ConstructorIO";
        }
        return Unit.f31176a;
    }
}
