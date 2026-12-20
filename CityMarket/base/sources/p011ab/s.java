package p011ab;

import android.content.ContentValues;
import androidx.camera.camera2.pipe.internal.j;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$markAsConsumed$2", f = "NotificationRepository.kt", l = {335}, m = "invokeSuspend")
public final class s extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f10739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f10740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f10741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10742h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, boolean z10, boolean z11, b bVar, int i10, b<? super s> bVar2) {
        super(2, bVar2);
        this.f10738d = str;
        this.f10739e = z10;
        this.f10740f = z11;
        this.f10741g = bVar;
        this.f10742h = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new s(this.f10738d, this.f10739e, this.f10740f, this.f10741g, this.f10742h, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((s) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String[] strArr;
        String strL;
        boolean z10;
        String str;
        ContentValues contentValues;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f10737c;
        boolean z11 = this.f10739e;
        b bVar = this.f10741g;
        String str2 = this.f10738d;
        if (i10 == 0) {
            q.b(obj);
            strArr = null;
            if (str2 != null) {
                boolean zEquals = str2.equals("os_group_undefined");
                if (zEquals) {
                    strL = "group_id IS NULL";
                } else {
                    strArr = new String[]{str2};
                    strL = "group_id = ?";
                }
                if (!z11 && !this.f10740f) {
                    this.f10735a = strL;
                    this.f10736b = zEquals;
                    this.f10737c = 1;
                    obj = bVar.b(str2, false, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    z10 = zEquals;
                    str = strL;
                }
            } else {
                strL = "android_notification_id = " + this.f10742h;
            }
            contentValues = new ContentValues();
            if (z11) {
                contentValues.put("dismissed", new Integer(1));
            } else {
                contentValues.put("opened", new Integer(1));
            }
            bVar.f10660c.a().n("notification", contentValues, strL, strArr);
            bVar.f10662e.b();
            return Unit.f31176a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z10 = this.f10736b;
        str = this.f10735a;
        q.b(obj);
        String strValueOf = String.valueOf(obj);
        strL = j.l(str, " AND android_notification_id = ?");
        strArr = z10 ? new String[]{strValueOf} : new String[]{str2, strValueOf};
        contentValues = new ContentValues();
        if (z11) {
            contentValues.put("dismissed", new Integer(1));
        } else {
            contentValues.put("opened", new Integer(1));
        }
        bVar.f10660c.a().n("notification", contentValues, strL, strArr);
        bVar.f10662e.b();
        return Unit.f31176a;
    }
}
