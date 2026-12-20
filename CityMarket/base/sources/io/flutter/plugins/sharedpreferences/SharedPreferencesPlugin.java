package io.flutter.plugins.sharedpreferences;

import B.l;
import P0.InterfaceC0992l;
import T0.h;
import android.content.Context;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p316te.C3279g;
import p316te.G;
import p363we.C3327g;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J \u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J \u0010 \u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J \u0010\"\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u0010#\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0017J \u0010%\u001a\u00020\r2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J,\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020)0(2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001f\u0010*\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010+J\u001f\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010-J\u001f\u0010.\u001a\u0004\u0018\u00010!2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010/J\u001a\u00100\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u00101\u001a\u0004\u0018\u0001022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J \u00103\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010$2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160$2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010$2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J*\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020)0(2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010$H\u0082@¢\u0006\u0002\u00106J\u001a\u00107\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u000309\u0018\u000108H\u0082@¢\u0006\u0002\u0010:J\u001c\u0010;\u001a\u0004\u0018\u00010)2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u000309H\u0082@¢\u0006\u0002\u0010<R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lio/flutter/plugins/sharedpreferences/SharedPreferencesPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugins/sharedpreferences/SharedPreferencesAsyncApi;", "<init>", "()V", "listEncoder", "Lio/flutter/plugins/sharedpreferences/SharedPreferencesListEncoder;", "(Lio/flutter/plugins/sharedpreferences/SharedPreferencesListEncoder;)V", "context", "Landroid/content/Context;", "backend", "Lio/flutter/plugins/sharedpreferences/SharedPreferencesBackend;", "setUp", "", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "onAttachedToEngine", "binding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "setBool", Constants.KEY, "", "value", "", "options", "Lio/flutter/plugins/sharedpreferences/SharedPreferencesPigeonOptions;", "setString", "dataStoreSetString", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInt", "", "setDouble", "", "setEncodedStringList", "setDeprecatedStringList", "", "clear", "allowList", "getAll", "", "", "getInt", "(Ljava/lang/String;Lio/flutter/plugins/sharedpreferences/SharedPreferencesPigeonOptions;)Ljava/lang/Long;", "getBool", "(Ljava/lang/String;Lio/flutter/plugins/sharedpreferences/SharedPreferencesPigeonOptions;)Ljava/lang/Boolean;", "getDouble", "(Ljava/lang/String;Lio/flutter/plugins/sharedpreferences/SharedPreferencesPigeonOptions;)Ljava/lang/Double;", "getString", "getStringList", "Lio/flutter/plugins/sharedpreferences/StringListResult;", "getPlatformEncodedStringList", "getKeys", "getPrefs", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readAllKeys", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValueByKey", "(Landroidx/datastore/preferences/core/Preferences$Key;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared_preferences_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedPreferencesPlugin implements FlutterPlugin, SharedPreferencesAsyncApi {

    @Nullable
    private SharedPreferencesBackend backend;
    private Context context;

    @NotNull
    private SharedPreferencesListEncoder listEncoder;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1", f = "SharedPreferencesPlugin.kt", l = {134}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass1 extends i implements Function2<G, p045cd.b<? super T0.f>, Object> {
        final /* synthetic */ List<String> $allowList;
        int label;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C03471 extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {
            final /* synthetic */ List<String> $allowList;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03471(List<String> list, p045cd.b<? super C03471> bVar) {
                super(2, bVar);
                this.$allowList = list;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                C03471 c03471 = new C03471(this.$allowList, bVar);
                c03471.L$0 = obj;
                return c03471;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
                return ((C03471) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                T0.b bVar = (T0.b) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                List<String> list = this.$allowList;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        bVar.d(h.a((String) it.next()));
                    }
                } else {
                    bVar.c();
                    bVar.f7906a.clear();
                }
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<String> list, p045cd.b<? super AnonymousClass1> bVar) {
            super(2, bVar);
            this.$allowList = list;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedPreferencesPlugin.this.new AnonymousClass1(this.$allowList, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super T0.f> bVar) {
            return ((AnonymousClass1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                Context context = SharedPreferencesPlugin.this.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                InterfaceC0992l<T0.f> sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
                C03471 c03471 = new C03471(this.$allowList, null);
                this.label = 1;
                obj = T0.i.a(sharedPreferencesDataStore, c03471, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass2 extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ T0.f.a<String> $stringKey;
        final /* synthetic */ String $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(T0.f.a<String> aVar, String str, p045cd.b<? super AnonymousClass2> bVar) {
            super(2, bVar);
            this.$stringKey = aVar;
            this.$value = str;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$stringKey, this.$value, bVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
            return ((AnonymousClass2) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            T0.b bVar = (T0.b) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            bVar.e(this.$stringKey, this.$value);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getAll$1", f = "SharedPreferencesPlugin.kt", l = {150}, m = "invokeSuspend", v = 2)
    public static final class C28661 extends i implements Function2<G, p045cd.b<? super Map<String, ? extends Object>>, Object> {
        final /* synthetic */ List<String> $allowList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28661(List<String> list, p045cd.b<? super C28661> bVar) {
            super(2, bVar);
            this.$allowList = list;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedPreferencesPlugin.this.new C28661(this.$allowList, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Map<String, ? extends Object>> bVar) {
            return ((C28661) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                List<String> list = this.$allowList;
                this.label = 1;
                obj = sharedPreferencesPlugin.getPrefs(list, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1", f = "SharedPreferencesPlugin.kt", l = {174}, m = "invokeSuspend", v = 2)
    public static final class C28671 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ I<Boolean> $value;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28671(String str, SharedPreferencesPlugin sharedPreferencesPlugin, I<Boolean> i10, p045cd.b<? super C28671> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28671(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28671) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            I<Boolean> i10;
            T t10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                q.b(obj);
                final T0.f.a<Boolean> aVarA = h.a(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
                InterfaceC3325e<Boolean> interfaceC3325e = new InterfaceC3325e<Boolean>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements InterfaceC3326f {
                        final /* synthetic */ T0.f.a $preferencesKey$inlined;
                        final /* synthetic */ InterfaceC3326f $this_unsafeFlow;

                        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                        public static final class AnonymousClass1 extends p077ed.c {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(p045cd.b bVar) {
                                super(bVar);
                            }

                            @Override // p077ed.a
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC3326f interfaceC3326f, T0.f.a aVar) {
                            this.$this_unsafeFlow = interfaceC3326f;
                            this.$preferencesKey$inlined = aVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p363we.InterfaceC3326f
                        @Nullable
                        public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                            AnonymousClass1 anonymousClass1;
                            if (bVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) bVar;
                                int i10 = anonymousClass1.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(bVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                q.b(obj2);
                                InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                                Object objB = ((T0.f) obj).b(this.$preferencesKey$inlined);
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (interfaceC3326f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                q.b(obj2);
                            }
                            return Unit.f31176a;
                        }
                    }

                    @Override // p363we.InterfaceC3325e
                    @Nullable
                    public Object collect(@NotNull InterfaceC3326f<? super Boolean> interfaceC3326f, @NotNull p045cd.b bVar) {
                        Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f, aVarA), bVar);
                        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                    }
                };
                I<Boolean> i12 = this.$value;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = i12;
                this.label = 1;
                Object objF = C3327g.f(interfaceC3325e, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
                t10 = objF;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = (I) this.L$2;
                q.b(obj);
                t10 = obj;
            }
            i10.f31220a = t10;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1", f = "SharedPreferencesPlugin.kt", l = {188}, m = "invokeSuspend", v = 2)
    public static final class C28681 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ I<Double> $value;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28681(String str, SharedPreferencesPlugin sharedPreferencesPlugin, I<Double> i10, p045cd.b<? super C28681> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28681(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28681) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            I<Double> i10;
            T t10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                q.b(obj);
                final T0.f.a<String> aVarC = h.c(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
                final SharedPreferencesPlugin sharedPreferencesPlugin = this.this$0;
                InterfaceC3325e<Double> interfaceC3325e = new InterfaceC3325e<Double>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements InterfaceC3326f {
                        final /* synthetic */ T0.f.a $preferencesKey$inlined;
                        final /* synthetic */ InterfaceC3326f $this_unsafeFlow;
                        final /* synthetic */ SharedPreferencesPlugin this$0;

                        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                        public static final class AnonymousClass1 extends p077ed.c {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(p045cd.b bVar) {
                                super(bVar);
                            }

                            @Override // p077ed.a
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC3326f interfaceC3326f, T0.f.a aVar, SharedPreferencesPlugin sharedPreferencesPlugin) {
                            this.$this_unsafeFlow = interfaceC3326f;
                            this.$preferencesKey$inlined = aVar;
                            this.this$0 = sharedPreferencesPlugin;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // p363we.InterfaceC3326f
                        @Nullable
                        public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                            AnonymousClass1 anonymousClass1;
                            if (bVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) bVar;
                                int i10 = anonymousClass1.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(bVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                q.b(obj2);
                                InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                                Double d10 = (Double) SharedPreferencesPluginKt.transformPref(((T0.f) obj).b(this.$preferencesKey$inlined), this.this$0.listEncoder);
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (interfaceC3326f.emit(d10, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                q.b(obj2);
                            }
                            return Unit.f31176a;
                        }
                    }

                    @Override // p363we.InterfaceC3325e
                    @Nullable
                    public Object collect(@NotNull InterfaceC3326f<? super Double> interfaceC3326f, @NotNull p045cd.b bVar) {
                        Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f, aVarC, sharedPreferencesPlugin), bVar);
                        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                    }
                };
                I<Double> i12 = this.$value;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = i12;
                this.label = 1;
                Object objF = C3327g.f(interfaceC3325e, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
                t10 = objF;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = (I) this.L$2;
                q.b(obj);
                t10 = obj;
            }
            i10.f31220a = t10;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1", f = "SharedPreferencesPlugin.kt", l = {160}, m = "invokeSuspend", v = 2)
    public static final class C28691 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ I<Long> $value;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28691(String str, SharedPreferencesPlugin sharedPreferencesPlugin, I<Long> i10, p045cd.b<? super C28691> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28691(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28691) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            I<Long> i10;
            T t10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                q.b(obj);
                final T0.f.a<Long> aVarB = h.b(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
                InterfaceC3325e<Long> interfaceC3325e = new InterfaceC3325e<Long>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements InterfaceC3326f {
                        final /* synthetic */ T0.f.a $preferencesKey$inlined;
                        final /* synthetic */ InterfaceC3326f $this_unsafeFlow;

                        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                        public static final class AnonymousClass1 extends p077ed.c {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(p045cd.b bVar) {
                                super(bVar);
                            }

                            @Override // p077ed.a
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC3326f interfaceC3326f, T0.f.a aVar) {
                            this.$this_unsafeFlow = interfaceC3326f;
                            this.$preferencesKey$inlined = aVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p363we.InterfaceC3326f
                        @Nullable
                        public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                            AnonymousClass1 anonymousClass1;
                            if (bVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) bVar;
                                int i10 = anonymousClass1.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(bVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                q.b(obj2);
                                InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                                Object objB = ((T0.f) obj).b(this.$preferencesKey$inlined);
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (interfaceC3326f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                q.b(obj2);
                            }
                            return Unit.f31176a;
                        }
                    }

                    @Override // p363we.InterfaceC3325e
                    @Nullable
                    public Object collect(@NotNull InterfaceC3326f<? super Long> interfaceC3326f, @NotNull p045cd.b bVar) {
                        Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f, aVarB), bVar);
                        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                    }
                };
                I<Long> i12 = this.$value;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = i12;
                this.label = 1;
                Object objF = C3327g.f(interfaceC3325e, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
                t10 = objF;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = (I) this.L$2;
                q.b(obj);
                t10 = obj;
            }
            i10.f31220a = t10;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", f = "SharedPreferencesPlugin.kt", l = {256, 258}, m = "getPrefs", v = 2)
    public static final class C28701 extends p077ed.c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C28701(p045cd.b<? super C28701> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.getPrefs(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1", f = "SharedPreferencesPlugin.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "invokeSuspend", v = 2)
    public static final class C28711 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ I<String> $value;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28711(String str, SharedPreferencesPlugin sharedPreferencesPlugin, I<String> i10, p045cd.b<? super C28711> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28711(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28711) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            I<String> i10;
            T t10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                q.b(obj);
                final T0.f.a<String> aVarC = h.c(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
                InterfaceC3325e<String> interfaceC3325e = new InterfaceC3325e<String>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements InterfaceC3326f {
                        final /* synthetic */ T0.f.a $preferencesKey$inlined;
                        final /* synthetic */ InterfaceC3326f $this_unsafeFlow;

                        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                        public static final class AnonymousClass1 extends p077ed.c {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(p045cd.b bVar) {
                                super(bVar);
                            }

                            @Override // p077ed.a
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC3326f interfaceC3326f, T0.f.a aVar) {
                            this.$this_unsafeFlow = interfaceC3326f;
                            this.$preferencesKey$inlined = aVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p363we.InterfaceC3326f
                        @Nullable
                        public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                            AnonymousClass1 anonymousClass1;
                            if (bVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) bVar;
                                int i10 = anonymousClass1.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(bVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                q.b(obj2);
                                InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                                Object objB = ((T0.f) obj).b(this.$preferencesKey$inlined);
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (interfaceC3326f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                q.b(obj2);
                            }
                            return Unit.f31176a;
                        }
                    }

                    @Override // p363we.InterfaceC3325e
                    @Nullable
                    public Object collect(@NotNull InterfaceC3326f<? super String> interfaceC3326f, @NotNull p045cd.b bVar) {
                        Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f, aVarC), bVar);
                        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                    }
                };
                I<String> i12 = this.$value;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = i12;
                this.label = 1;
                Object objF = C3327g.f(interfaceC3325e, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
                t10 = objF;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = (I) this.L$2;
                q.b(obj);
                t10 = obj;
            }
            i10.f31220a = t10;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1", f = "SharedPreferencesPlugin.kt", l = {81}, m = "invokeSuspend", v = 2)
    public static final class C28721 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C03481 extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {
            final /* synthetic */ T0.f.a<Boolean> $boolKey;
            final /* synthetic */ boolean $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03481(T0.f.a<Boolean> aVar, boolean z10, p045cd.b<? super C03481> bVar) {
                super(2, bVar);
                this.$boolKey = aVar;
                this.$value = z10;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                C03481 c03481 = new C03481(this.$boolKey, this.$value, bVar);
                c03481.L$0 = obj;
                return c03481;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
                return ((C03481) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                T0.b bVar = (T0.b) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                bVar.e(this.$boolKey, Boolean.valueOf(this.$value));
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28721(String str, SharedPreferencesPlugin sharedPreferencesPlugin, boolean z10, p045cd.b<? super C28721> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = z10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28721(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28721) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                T0.f.a<Boolean> aVarA = h.a(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                InterfaceC0992l<T0.f> sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
                C03481 c03481 = new C03481(aVarA, this.$value, null);
                this.L$0 = null;
                this.label = 1;
                if (T0.i.a(sharedPreferencesDataStore, c03481, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDeprecatedStringList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDeprecatedStringList$1", f = "SharedPreferencesPlugin.kt", l = {128}, m = "invokeSuspend", v = 2)
    public static final class C28731 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $valueString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28731(String str, String str2, p045cd.b<? super C28731> bVar) {
            super(2, bVar);
            this.$key = str;
            this.$valueString = str2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedPreferencesPlugin.this.new C28731(this.$key, this.$valueString, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28731) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                String str2 = this.$valueString;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1", f = "SharedPreferencesPlugin.kt", l = {107}, m = "invokeSuspend", v = 2)
    public static final class C28741 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ double $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C03491 extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {
            final /* synthetic */ T0.f.a<Double> $doubleKey;
            final /* synthetic */ double $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03491(T0.f.a<Double> aVar, double d10, p045cd.b<? super C03491> bVar) {
                super(2, bVar);
                this.$doubleKey = aVar;
                this.$value = d10;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                C03491 c03491 = new C03491(this.$doubleKey, this.$value, bVar);
                c03491.L$0 = obj;
                return c03491;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
                return ((C03491) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                T0.b bVar = (T0.b) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                bVar.e(this.$doubleKey, new Double(this.$value));
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28741(String str, SharedPreferencesPlugin sharedPreferencesPlugin, double d10, p045cd.b<? super C28741> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = d10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28741(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28741) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                String name = this.$key;
                Intrinsics.checkNotNullParameter(name, "name");
                T0.f.a aVar = new T0.f.a(name);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                InterfaceC0992l<T0.f> sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
                C03491 c03491 = new C03491(aVar, this.$value, null);
                this.L$0 = null;
                this.label = 1;
                if (T0.i.a(sharedPreferencesDataStore, c03491, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setEncodedStringList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setEncodedStringList$1", f = "SharedPreferencesPlugin.kt", l = {117}, m = "invokeSuspend", v = 2)
    public static final class C28751 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28751(String str, String str2, p045cd.b<? super C28751> bVar) {
            super(2, bVar);
            this.$key = str;
            this.$value = str2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedPreferencesPlugin.this.new C28751(this.$key, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28751) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                String str2 = this.$value;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1", f = "SharedPreferencesPlugin.kt", l = {99}, m = "invokeSuspend", v = 2)
    public static final class C28761 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ long $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend", v = 2)
        public static final class C03501 extends i implements Function2<T0.b, p045cd.b<? super Unit>, Object> {
            final /* synthetic */ T0.f.a<Long> $intKey;
            final /* synthetic */ long $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03501(T0.f.a<Long> aVar, long j10, p045cd.b<? super C03501> bVar) {
                super(2, bVar);
                this.$intKey = aVar;
                this.$value = j10;
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                C03501 c03501 = new C03501(this.$intKey, this.$value, bVar);
                c03501.L$0 = obj;
                return c03501;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(T0.b bVar, p045cd.b<? super Unit> bVar2) {
                return ((C03501) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                T0.b bVar = (T0.b) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                bVar.e(this.$intKey, new Long(this.$value));
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28761(String str, SharedPreferencesPlugin sharedPreferencesPlugin, long j10, p045cd.b<? super C28761> bVar) {
            super(2, bVar);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = j10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C28761(this.$key, this.this$0, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28761) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                T0.f.a<Long> aVarB = h.b(this.$key);
                Context context = this.this$0.context;
                if (context == null) {
                    Intrinsics.l("context");
                    throw null;
                }
                InterfaceC0992l<T0.f> sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
                C03501 c03501 = new C03501(aVarB, this.$value, null);
                this.L$0 = null;
                this.label = 1;
                if (T0.i.a(sharedPreferencesDataStore, c03501, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setString$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesPlugin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setString$1", f = "SharedPreferencesPlugin.kt", l = {87}, m = "invokeSuspend", v = 2)
    public static final class C28771 extends i implements Function2<G, p045cd.b<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28771(String str, String str2, p045cd.b<? super C28771> bVar) {
            super(2, bVar);
            this.$key = str;
            this.$value = str2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return SharedPreferencesPlugin.this.new C28771(this.$key, this.$value, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C28771) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                String str2 = this.$value;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    public SharedPreferencesPlugin() {
        this.listEncoder = new ListEncoder();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin(@NotNull SharedPreferencesListEncoder listEncoder) {
        this();
        Intrinsics.checkNotNullParameter(listEncoder, "listEncoder");
        this.listEncoder = listEncoder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dataStoreSetString(String str, String str2, p045cd.b<? super Unit> bVar) {
        T0.f.a<String> aVarC = h.c(str);
        Context context = this.context;
        if (context != null) {
            Object objA = T0.i.a(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context), new AnonymousClass2(aVarC, str2, null), bVar);
            return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
        }
        Intrinsics.l("context");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b8 -> B:31:0x00bb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getPrefs(java.util.List<java.lang.String> r11, p045cd.b<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r12) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.getPrefs(java.util.List, cd.b):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getValueByKey(final T0.f.a<?> aVar, p045cd.b<Object> bVar) {
        Context context = this.context;
        if (context != null) {
            final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
            return C3327g.f(new InterfaceC3325e<Object>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getValueByKey$$inlined$map$1

                /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getValueByKey$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC3326f {
                    final /* synthetic */ T0.f.a $key$inlined;
                    final /* synthetic */ InterfaceC3326f $this_unsafeFlow;

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getValueByKey$$inlined$map$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getValueByKey$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                    public static final class AnonymousClass1 extends p077ed.c {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(p045cd.b bVar) {
                            super(bVar);
                        }

                        @Override // p077ed.a
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC3326f interfaceC3326f, T0.f.a aVar) {
                        this.$this_unsafeFlow = interfaceC3326f;
                        this.$key$inlined = aVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p363we.InterfaceC3326f
                    @Nullable
                    public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                        AnonymousClass1 anonymousClass1;
                        if (bVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) bVar;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(bVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            q.b(obj2);
                            InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                            Object objB = ((T0.f) obj).b(this.$key$inlined);
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (interfaceC3326f.emit(objB, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            q.b(obj2);
                        }
                        return Unit.f31176a;
                    }
                }

                @Override // p363we.InterfaceC3325e
                @Nullable
                public Object collect(@NotNull InterfaceC3326f<? super Object> interfaceC3326f, @NotNull p045cd.b bVar2) {
                    Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f, aVar), bVar2);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                }
            }, bVar);
        }
        Intrinsics.l("context");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readAllKeys(p045cd.b<? super Set<? extends T0.f.a<?>>> bVar) {
        Context context = this.context;
        if (context != null) {
            final InterfaceC3325e<T0.f> data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
            return C3327g.f(new InterfaceC3325e<Set<? extends T0.f.a<?>>>() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$readAllKeys$$inlined$map$1

                /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$readAllKeys$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC3326f {
                    final /* synthetic */ InterfaceC3326f $this_unsafeFlow;

                    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$readAllKeys$$inlined$map$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @p077ed.e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$readAllKeys$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit", v = 2)
                    public static final class AnonymousClass1 extends p077ed.c {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(p045cd.b bVar) {
                            super(bVar);
                        }

                        @Override // p077ed.a
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC3326f interfaceC3326f) {
                        this.$this_unsafeFlow = interfaceC3326f;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p363we.InterfaceC3326f
                    @Nullable
                    public final Object emit(Object obj, @NotNull p045cd.b bVar) {
                        AnonymousClass1 anonymousClass1;
                        if (bVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) bVar;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(bVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(bVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            q.b(obj2);
                            InterfaceC3326f interfaceC3326f = this.$this_unsafeFlow;
                            Set<T0.f.a<?>> setKeySet = ((T0.f) obj).a().keySet();
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (interfaceC3326f.emit(setKeySet, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            q.b(obj2);
                        }
                        return Unit.f31176a;
                    }
                }

                @Override // p363we.InterfaceC3325e
                @Nullable
                public Object collect(@NotNull InterfaceC3326f<? super Set<? extends T0.f.a<?>>> interfaceC3326f, @NotNull p045cd.b bVar2) {
                    Object objCollect = data.collect(new AnonymousClass2(interfaceC3326f), bVar2);
                    return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
                }
            }, bVar);
        }
        Intrinsics.l("context");
        throw null;
    }

    private final void setUp(BinaryMessenger messenger, Context context) {
        this.context = context;
        try {
            SharedPreferencesAsyncApi.INSTANCE.setUp(messenger, this, "data_store");
            this.backend = new SharedPreferencesBackend(messenger, context, this.listEncoder);
        } catch (Exception e10) {
            Log.e(SharedPreferencesPluginKt.TAG, "Received exception while setting up SharedPreferencesPlugin", e10);
        }
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void clear(@Nullable List<String> allowList, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new AnonymousClass1(allowList, null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @NotNull
    public Map<String, Object> getAll(@Nullable List<String> allowList, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return (Map) C3279g.g(EmptyCoroutineContext.f31215a, new C28661(allowList, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public Boolean getBool(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        I i10 = new I();
        C3279g.f(new C28671(key, this, i10, null));
        return (Boolean) i10.f31220a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public Double getDouble(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        I i10 = new I();
        C3279g.f(new C28681(key, this, i10, null));
        return (Double) i10.f31220a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public Long getInt(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        I i10 = new I();
        C3279g.f(new C28691(key, this, i10, null));
        return (Long) i10.f31220a;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @NotNull
    public List<String> getKeys(@Nullable List<String> allowList, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return CollectionsKt.i0(((Map) C3279g.g(EmptyCoroutineContext.f31215a, new SharedPreferencesPlugin$getKeys$prefs$1(this, allowList, null))).keySet());
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public List<String> getPlatformEncodedStringList(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        List list;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        String string = getString(key, options);
        ArrayList arrayList = null;
        if (string != null && !n.q(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) && n.q(string, SharedPreferencesPluginKt.LIST_PREFIX, false) && (list = (List) SharedPreferencesPluginKt.transformPref(string, this.listEncoder)) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public String getString(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        I i10 = new I();
        C3279g.f(new C28711(key, this, i10, null));
        return (String) i10.f31220a;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    @Nullable
    public StringListResult getStringList(@NotNull String key, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        String string = getString(key, options);
        if (string == null) {
            return null;
        }
        if (n.q(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false)) {
            return new StringListResult(string, StringListLookupResultType.JSON_ENCODED);
        }
        return n.q(string, SharedPreferencesPluginKt.LIST_PREFIX, false) ? new StringListResult(null, StringListLookupResultType.PLATFORM_ENCODED) : new StringListResult(null, StringListLookupResultType.UNEXPECTED_STRING);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        setUp(binaryMessenger, applicationContext);
        new LegacySharedPreferencesPlugin().onAttachedToEngine(binding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        SharedPreferencesAsyncApi.Companion companion = SharedPreferencesAsyncApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        companion.setUp(binaryMessenger, null, "data_store");
        SharedPreferencesBackend sharedPreferencesBackend = this.backend;
        if (sharedPreferencesBackend != null) {
            sharedPreferencesBackend.tearDown();
        }
        this.backend = null;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setBool(@NotNull String key, boolean value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28721(key, this, value, null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setDeprecatedStringList(@NotNull String key, @NotNull List<String> value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28731(key, l.k(SharedPreferencesPluginKt.LIST_PREFIX, this.listEncoder.encode(value)), null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setDouble(@NotNull String key, double value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28741(key, this, value, null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setEncodedStringList(@NotNull String key, @NotNull String value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28751(key, value, null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setInt(@NotNull String key, long value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28761(key, this, value, null));
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public void setString(@NotNull String key, @NotNull String value, @NotNull SharedPreferencesPigeonOptions options) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(options, "options");
        C3279g.f(new C28771(key, value, null));
    }
}
