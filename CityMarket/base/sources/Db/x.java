package Db;

import android.content.ContentValues;
import com.onesignal.session.internal.influence.InfluenceType;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: OutcomeEventsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroid/content/ContentValues;", "<anonymous>", "(Lte/G;)Landroid/content/ContentValues;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsRepository$saveOutcomeEvent$2", f = "OutcomeEventsRepository.kt", l = {}, m = "invokeSuspend")
public final class x extends p077ed.i implements Function2<G, p045cd.b<? super ContentValues>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1291b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f fVar, q qVar, p045cd.b<? super x> bVar) {
        super(2, bVar);
        this.f1290a = fVar;
        this.f1291b = qVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new x(this.f1290a, this.f1291b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super ContentValues> bVar) {
        return ((x) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.onesignal.session.internal.influence.InfluenceType] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, com.onesignal.session.internal.influence.InfluenceType] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, com.onesignal.session.internal.influence.InfluenceType] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.onesignal.session.internal.influence.InfluenceType] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, com.onesignal.session.internal.influence.InfluenceType] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        A a10;
        A a11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        I i10 = new I();
        i10.f31220a = new JSONArray();
        I i11 = new I();
        i11.f31220a = new JSONArray();
        I i12 = new I();
        ?? r10 = InfluenceType.UNATTRIBUTED;
        i12.f31220a = r10;
        I i13 = new I();
        i13.f31220a = r10;
        f fVar = this.f1290a;
        z zVar = fVar.f1212b;
        if (zVar != null && (a11 = zVar.f1294a) != null) {
            ?? r11 = a11.f1200a;
            if (r11 != 0 && r11.length() > 0) {
                i12.f31220a = InfluenceType.DIRECT;
                i10.f31220a = r11;
            }
            ?? r12 = a11.f1201b;
            if (r12 != 0 && r12.length() > 0) {
                i13.f31220a = InfluenceType.DIRECT;
                i11.f31220a = r12;
            }
        }
        z zVar2 = fVar.f1212b;
        if (zVar2 != null && (a10 = zVar2.f1295b) != null) {
            ?? r13 = a10.f1200a;
            if (r13 != 0 && r13.length() > 0) {
                i12.f31220a = InfluenceType.INDIRECT;
                i10.f31220a = r13;
            }
            ?? r14 = a10.f1201b;
            if (r14 != 0 && r14.length() > 0) {
                i13.f31220a = InfluenceType.INDIRECT;
                i11.f31220a = r14;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("notification_ids", ((JSONArray) i10.f31220a).toString());
        contentValues.put("iam_ids", ((JSONArray) i11.f31220a).toString());
        String string = ((InfluenceType) i12.f31220a).toString();
        Locale ROOT = Locale.ROOT;
        contentValues.put("notification_influence_type", p246p8.a.i(ROOT, "ROOT", string, ROOT, "toLowerCase(...)"));
        String string2 = ((InfluenceType) i13.f31220a).toString();
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        contentValues.put("iam_influence_type", lowerCase);
        contentValues.put(Constants.NAME, fVar.f1211a);
        contentValues.put("weight", new Float(fVar.f1213c));
        contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, new Long(fVar.f1215e));
        contentValues.put("session_time", new Long(fVar.f1214d));
        this.f1291b.f1265a.a().j("outcome", contentValues);
        return contentValues;
    }
}
