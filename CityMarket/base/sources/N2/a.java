package N2;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrentActivityProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "Lcom/emarsys/core/provider/Property;", "Landroid/app/Activity;", "activityWeakReference", "Ljava/lang/ref/WeakReference;", "fallbackActivityProvider", "Lcom/emarsys/core/provider/activity/FallbackActivityProvider;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/emarsys/core/provider/activity/FallbackActivityProvider;)V", "getFallbackActivityProvider", "()Lcom/emarsys/core/provider/activity/FallbackActivityProvider;", "get", "set", "", "value", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements M2.a<Activity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public WeakReference<Activity> f4976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f4977b;

    public a(@NotNull WeakReference<Activity> activityWeakReference, @NotNull b fallbackActivityProvider) {
        Intrinsics.checkNotNullParameter(activityWeakReference, "activityWeakReference");
        Intrinsics.checkNotNullParameter(fallbackActivityProvider, "fallbackActivityProvider");
        this.f4976a = activityWeakReference;
        this.f4977b = fallbackActivityProvider;
    }

    public /* synthetic */ a(WeakReference weakReference, b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new WeakReference(null) : weakReference, bVar);
    }

    @Nullable
    public final Activity a() {
        if (this.f4976a.get() == null) {
            this.f4977b.getClass();
            Activity activity = null;
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mActivities");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Map mapF = (Map) declaredField.get(objInvoke);
                if (mapF == null) {
                    mapF = I.f();
                }
                for (Object obj : mapF.values()) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        Intrinsics.checkNotNullExpressionValue(declaredField3, "getDeclaredField(...)");
                        declaredField3.setAccessible(true);
                        activity = (Activity) declaredField3.get(obj);
                    }
                }
            } catch (Exception unused) {
            }
            this.f4976a = new WeakReference<>(activity);
        }
        return this.f4976a.get();
    }

    @Override // M2.a
    public final void set(Object obj) {
        this.f4976a = new WeakReference<>((Activity) obj);
    }
}
