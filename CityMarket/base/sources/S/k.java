package S;

import O.InterfaceC0969u;
import android.util.Log;
import androidx.camera.camera2.impl.E0;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.v;
import com.mastercard.gateway.android.sdk.AuthenticationRecommendation;
import com.mastercard.gateway.android.sdk.AuthenticationResponse;
import com.vinneren.lacomer.MainActivity;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;
import p316te.M;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6704c;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.f6702a = i10;
        this.f6703b = obj;
        this.f6704c = obj2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p304t2.c cVar;
        ArrayList arrayList = null;
        switch (this.f6702a) {
            case 0:
                UseCase it = (UseCase) obj;
                int i10 = l.f6705c;
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj2 = ((HashMap) this.f6703b).get(it);
                if (obj2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                d.b bVar = (d.b) obj2;
                v<?> vVarR = it.r((InterfaceC0969u) this.f6704c, bVar.f6691a, bVar.f6692b);
                Intrinsics.checkNotNullExpressionValue(vVarR, "mergeConfigs(...)");
                return vVarR;
            case 1:
                List list = (List) this.f6703b;
                E0 e10 = (E0) this.f6704c;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC3302s) it2.next()).S(th);
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC3302s) it3.next()).f0(Unit.f31176a);
                    }
                }
                synchronized (e10.f11742d) {
                    e10.f11744f.removeAll(list);
                }
                return Unit.f31176a;
            case 2:
                AuthenticationResponse response = (AuthenticationResponse) obj;
                int i11 = MainActivity.f26368x;
                Intrinsics.checkNotNullParameter(response, "response");
                AuthenticationRecommendation recommendation = response.getRecommendation();
                AuthenticationRecommendation authenticationRecommendation = AuthenticationRecommendation.PROCEED;
                MainActivity mainActivity = (MainActivity) this.f6703b;
                MethodChannel.Result result = (MethodChannel.Result) this.f6704c;
                if (recommendation == authenticationRecommendation) {
                    Log.d(mainActivity.f26370v, String.valueOf(response.getRecommendation()));
                    result.success("Authentication successful. Proceed with payment.");
                } else {
                    Log.d(mainActivity.f26370v, String.valueOf(response.getRecommendation()));
                    result.error("AUTH_FAILED", "Authentication failed", null);
                }
                return Unit.f31176a;
            case 3:
                Throwable cause = (Throwable) obj;
                M m10 = (M) this.f6703b;
                Intrinsics.checkNotNullParameter(m10, "<this>");
                InterfaceC3302s destination = (InterfaceC3302s) this.f6704c;
                Intrinsics.checkNotNullParameter(destination, "destination");
                if (cause != null) {
                    Intrinsics.checkNotNullParameter(destination, "<this>");
                    Intrinsics.checkNotNullParameter(cause, "cause");
                    if (cause instanceof CancellationException) {
                        destination.b((CancellationException) cause);
                    } else {
                        destination.S(cause);
                    }
                } else {
                    destination.f0(m10.e());
                }
                return Unit.f31176a;
            case 4:
                p304t2.c it4 = (p304t2.c) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                List list2 = (List) it4.f36035a;
                if (list2 != null) {
                    List list3 = list2;
                    B3.d dVar = ((p368x3.a) this.f6703b).f37325c;
                    ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list3, 10));
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        p385y4.c input = (p385y4.c) it5.next();
                        dVar.getClass();
                        Intrinsics.checkNotNullParameter(input, "input");
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(I.i(new Pair("productId", input.f37806a), new Pair("title", input.f37807b), new Pair("linkUrlString", input.f37808c), new Pair("feature", input.f37809d), new Pair("cohort", input.f37810e), new Pair("customFields", input.f37811f), new Pair("imageUrlString", String.valueOf(input.f37813h)), new Pair("zoomImageUrlString", String.valueOf(input.f37815j)), new Pair("categoryPath", input.f37816k), new Pair("available", input.f37817l), new Pair("productDescription", input.f37818m), new Pair("price", input.f37819n), new Pair("msrp", input.f37820o), new Pair("album", input.f37821p), new Pair("actor", input.f37822q), new Pair("artist", input.f37823r), new Pair("author", input.f37824s), new Pair("brand", input.f37825t), new Pair("year", input.f37826u)));
                        dVar = dVar;
                        arrayList2 = arrayList3;
                        it5 = it5;
                        it4 = it4;
                    }
                    cVar = it4;
                    arrayList = arrayList2;
                } else {
                    cVar = it4;
                }
                ((A3.b) this.f6704c).invoke(arrayList, cVar.f36036b);
                return Unit.f31176a;
            default:
                ((p380y.n) this.f6703b).f37616c.c((p380y.m) this.f6704c);
                return Unit.f31176a;
        }
    }
}
