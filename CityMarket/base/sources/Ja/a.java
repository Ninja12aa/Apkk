package Ja;

import K8.d;
import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p025b9.f;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneSignalHmsEventBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.bridges.OneSignalHmsEventBridge$onMessageReceived$1", f = "OneSignalHmsEventBridge.kt", l = {73}, m = "invokeSuspend")
public final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f3851c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, d dVar, p045cd.b<? super a> bVar) {
        super(1, bVar);
        this.f3850b = context;
        this.f3851c = dVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new a(this.f3850b, this.f3851c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f3849a;
        Context context = this.f3850b;
        if (i10 == 0) {
            q.b(obj);
            this.f3849a = 1;
            obj = f.f(context, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.f31176a;
        }
        f.f16367a.getClass();
        N9.a aVar = (N9.a) f.d().g(N9.a.class);
        Ua.a aVar2 = (Ua.a) f.d().g(Ua.a.class);
        d dVar = this.f3851c;
        String data = dVar.f4240a.getString("data");
        Bundle bundle = null;
        try {
            JSONObject jSONObject = new JSONObject(dVar.f4240a.getString("data"));
            if (dVar.f4240a.getInt("ttl") == 0) {
                jSONObject.put("hms.ttl", 259200);
            } else {
                jSONObject.put("hms.ttl", dVar.f4240a.getInt("ttl"));
            }
            if (dVar.b() == 0) {
                jSONObject.put("hms.sent_time", aVar.b());
            } else {
                jSONObject.put("hms.sent_time", dVar.b());
            }
            data = jSONObject.toString();
        } catch (JSONException unused) {
            S9.a.i("OneSignalHmsEventBridge error when trying to create RemoteMessage data JSON", null);
        }
        if (data == null) {
            return Unit.f31176a;
        }
        p041c9.i.f16544a.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JSONObject jSONObject2 = new JSONObject(data);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.d(next, "null cannot be cast to non-null type kotlin.String");
                String str = next;
                bundle2.putString(str, jSONObject2.getString(str));
            }
            bundle = bundle2;
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (bundle == null) {
            return Unit.f31176a;
        }
        aVar2.a(context, bundle);
        return Unit.f31176a;
    }
}
