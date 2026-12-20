package R0;

import P0.C0990j;
import P0.InterfaceC0987g;
import android.content.Context;
import android.content.SharedPreferences;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p203md.n;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0019B\u0089\u0001\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015Bw\b\u0017\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0016By\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0018¨\u0006\u001a"}, d2 = {"LR0/a;", "T", "LP0/g;", "Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", "", "", "keysToMigrate", "Lkotlin/Function2;", "Lcd/b;", "", "", "shouldRunMigration", "Lkotlin/Function3;", "LR0/d;", "migrate", "Landroid/content/Context;", "context", Constants.NAME, "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lmd/n;Landroid/content/Context;Ljava/lang/String;)V", "(Lkotlin/jvm/functions/Function0;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lmd/n;)V", "sharedPreferencesName", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lmd/n;)V", "e", "datastore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a<T> implements InterfaceC0987g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function2<T, p045cd.b<? super Boolean>, Object> f6444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final n<R0.d, T, p045cd.b<? super T>, Object> f6445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Context f6446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f6447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f6448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final LinkedHashSet f6449f;

    /* JADX INFO: renamed from: R0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @p077ed.e(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class C0102a extends i implements Function2<T, p045cd.b<? super Boolean>, Object> {
        public C0102a(p045cd.b<? super C0102a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new C0102a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Boolean> bVar) {
            new C0102a(bVar).invokeSuspend(Unit.f31176a);
            return Boolean.TRUE;
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @p077ed.e(c = "androidx.datastore.migrations.SharedPreferencesMigration$2", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements Function2<T, p045cd.b<? super Boolean>, Object> {
        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Boolean> bVar) {
            new b(bVar).invokeSuspend(Unit.f31176a);
            return Boolean.TRUE;
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @p077ed.e(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements Function2<T, p045cd.b<? super Boolean>, Object> {
        public c(p045cd.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new c(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Boolean> bVar) {
            new c(bVar).invokeSuspend(Unit.f31176a);
            return Boolean.TRUE;
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", "T", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class d extends Lambda implements Function0<SharedPreferences> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f6450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f6451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String str) {
            super(0);
            this.f6450a = context;
            this.f6451b = str;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f6450a.getSharedPreferences(this.f6451b, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LR0/a$e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", Constants.NAME, "", "a", "(Landroid/content/Context;Ljava/lang/String;)Z", "datastore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e {
        static {
            new e();
        }

        private e() {
        }

        public static final boolean a(@NotNull Context context, @NotNull String name) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull Set<String> keysToMigrate, @NotNull Function2<? super T, ? super p045cd.b<? super Boolean>, ? extends Object> shouldRunMigration, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(new d(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(shouldRunMigration, "shouldRunMigration");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    public a(Context context, String str, Set set, Function2 function2, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? R0.c.f6456a : set, (i10 & 8) != 0 ? new c(null) : function2, nVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull Set<String> keysToMigrate, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(context, sharedPreferencesName, keysToMigrate, null, migrate, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(context, sharedPreferencesName, null, null, migrate, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Function0<? extends SharedPreferences> produceSharedPreferences, @NotNull Set<String> keysToMigrate, @NotNull Function2<? super T, ? super p045cd.b<? super Boolean>, ? extends Object> shouldRunMigration, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, keysToMigrate, shouldRunMigration, migrate, (Context) null, (String) null);
        Intrinsics.checkNotNullParameter(produceSharedPreferences, "produceSharedPreferences");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(shouldRunMigration, "shouldRunMigration");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    public a(Function0 function0, Set set, Function2 function2, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function0<? extends SharedPreferences>) function0, (Set<String>) ((i10 & 2) != 0 ? R0.c.f6456a : set), (i10 & 4) != 0 ? new b(null) : function2, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a(Function0<? extends SharedPreferences> function0, Set<String> set, Function2<? super T, ? super p045cd.b<? super Boolean>, ? extends Object> function2, n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> nVar, Context context, String str) {
        this.f6444a = function2;
        this.f6445b = nVar;
        this.f6446c = context;
        this.f6447d = str;
        this.f6448e = m.b(function0);
        this.f6449f = set == R0.c.f6456a ? null : CollectionsKt.k0(set);
    }

    public /* synthetic */ a(Function0 function0, Set set, Function2 function2, n nVar, Context context, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function0<? extends SharedPreferences>) function0, (Set<String>) set, (i10 & 4) != 0 ? new C0102a(null) : function2, nVar, context, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Function0<? extends SharedPreferences> produceSharedPreferences, @NotNull Set<String> keysToMigrate, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, keysToMigrate, (Function2) null, migrate, 4, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(produceSharedPreferences, "produceSharedPreferences");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Function0<? extends SharedPreferences> produceSharedPreferences, @NotNull n<? super R0.d, ? super T, ? super p045cd.b<? super T>, ? extends Object> migrate) {
        this(produceSharedPreferences, (Set) null, (Function2) null, migrate, 6, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(produceSharedPreferences, "produceSharedPreferences");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }

    @Override // P0.InterfaceC0987g
    @Nullable
    public final Unit h() throws IOException {
        Context context;
        String str;
        SynchronizedLazyImpl synchronizedLazyImpl = this.f6448e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) synchronizedLazyImpl.getValue()).edit();
        LinkedHashSet linkedHashSet = this.f6449f;
        if (linkedHashSet == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (((SharedPreferences) synchronizedLazyImpl.getValue()).getAll().isEmpty() && (context = this.f6446c) != null && (str = this.f6447d) != null) {
            e.a(context, str);
        }
        if (linkedHashSet != null) {
            linkedHashSet.clear();
        }
        return Unit.f31176a;
    }

    @Override // P0.InterfaceC0987g
    @Nullable
    public final Object i(Object obj, @NotNull C0990j c0990j) {
        return this.f6445b.a(new R0.d((SharedPreferences) this.f6448e.getValue(), this.f6449f), obj, c0990j);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // P0.InterfaceC0987g
    @Nullable
    public final Object j(Object obj, @NotNull p077ed.c cVar) {
        R0.b bVar;
        a<T> aVar;
        if (cVar instanceof R0.b) {
            bVar = (R0.b) cVar;
            int i10 = bVar.f6455d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f6455d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new R0.b(this, cVar);
            }
        } else {
            bVar = new R0.b(this, cVar);
        }
        Object objInvoke = bVar.f6453b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f6455d;
        boolean z10 = true;
        if (i11 == 0) {
            q.b(objInvoke);
            bVar.f6452a = this;
            bVar.f6455d = 1;
            objInvoke = this.f6444a.invoke(obj, bVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = bVar.f6452a;
            q.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        LinkedHashSet linkedHashSet = aVar.f6449f;
        SynchronizedLazyImpl synchronizedLazyImpl = aVar.f6448e;
        if (linkedHashSet == null) {
            Map<String, ?> all = ((SharedPreferences) synchronizedLazyImpl.getValue()).getAll();
            Intrinsics.checkNotNullExpressionValue(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            SharedPreferences sharedPreferences = (SharedPreferences) synchronizedLazyImpl.getValue();
            if (linkedHashSet.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
