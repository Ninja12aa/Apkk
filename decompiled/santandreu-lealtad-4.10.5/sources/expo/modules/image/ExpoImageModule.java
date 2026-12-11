package expo.modules.image;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.core.graphics.drawable.DrawableKt;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.request.FutureTarget;
import com.facebook.react.uimanager.ViewProps;
import com.github.penfeizhou.animation.apng.APNGDrawable;
import com.github.penfeizhou.animation.gif.GifDrawable;
import com.github.penfeizhou.animation.webp.WebPDrawable;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.DecodedSource;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.ImageTransition;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionBuilder;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.Queues;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SuspendFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilder;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.JSTypeConverter;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeKt;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import expo.modules.kotlin.views.ConcreteViewProp;
import expo.modules.kotlin.views.ViewDefinitionBuilder;
import expo.modules.kotlin.views.decorators.CSSPropsKt;
import io.github.lukmccall.pika.PTypeDescriptorRegistry;
import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: ExpoImageModule.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lexpo/modules/image/ExpoImageModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "hasImageLoadedListener", "", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "emitImageLoaded", "", "url", "", "width", "", "height", "expo-image_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExpoImageModule extends Module {
    private volatile boolean hasImageLoadedListener;

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        Object m1873constructorimpl;
        Object m1873constructorimpl2;
        Object m1873constructorimpl3;
        Object m1873constructorimpl4;
        Object m1873constructorimpl5;
        Object m1873constructorimpl6;
        Object m1873constructorimpl7;
        Object m1873constructorimpl8;
        Object m1873constructorimpl9;
        Object m1873constructorimpl10;
        Object m1873constructorimpl11;
        AnyType anyType;
        Object m1873constructorimpl12;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent;
        Object m1873constructorimpl13;
        Object m1873constructorimpl14;
        Object m1873constructorimpl15;
        Object m1873constructorimpl16;
        Object m1873constructorimpl17;
        Object m1873constructorimpl18;
        Object m1873constructorimpl19;
        Object m1873constructorimpl20;
        Object m1873constructorimpl21;
        Object m1873constructorimpl22;
        Object m1873constructorimpl23;
        Object m1873constructorimpl24;
        Object m1873constructorimpl25;
        Object m1873constructorimpl26;
        Object m1873constructorimpl27;
        Object m1873constructorimpl28;
        Object m1873constructorimpl29;
        Object m1873constructorimpl30;
        Object m1873constructorimpl31;
        Object m1873constructorimpl32;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent;
        Object m1873constructorimpl33;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent2;
        Object m1873constructorimpl34;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent3;
        Object m1873constructorimpl35;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent4;
        Object m1873constructorimpl36;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent5;
        ExpoImageModule expoImageModule = this;
        androidx.tracing.Trace.beginSection("[ExpoModulesCore] " + (expoImageModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(expoImageModule);
            moduleDefinitionBuilder.Name("ExpoImage");
            moduleDefinitionBuilder.Events("imageLoaded");
            moduleDefinitionBuilder.OnStartObserving("imageLoaded", new Function0<Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ExpoImageModule.this.hasImageLoadedListener = true;
                }
            });
            moduleDefinitionBuilder.OnStopObserving("imageLoaded", new Function0<Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ExpoImageModule.this.hasImageLoadedListener = false;
                }
            });
            moduleDefinitionBuilder.getEventListeners().put(EventName.MODULE_CREATE, new BasicEventListener(EventName.MODULE_CREATE, new Function0<Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$OnCreate$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                    if (reactContext != null) {
                        reactContext.registerComponentCallbacks(ExpoImageComponentCallbacks.INSTANCE);
                    }
                }
            }));
            moduleDefinitionBuilder.getEventListeners().put(EventName.MODULE_DESTROY, new BasicEventListener(EventName.MODULE_DESTROY, new Function0<Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$OnDestroy$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                    if (reactContext != null) {
                        reactContext.unregisterComponentCallbacks(ExpoImageComponentCallbacks.INSTANCE);
                    }
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder2 = moduleDefinitionBuilder;
            TypeConverterProvider converters = moduleDefinitionBuilder2.getConverters();
            AnyType[] anyTypeArr = new AnyType[3];
            AnyType anyType2 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(List.class), false));
            if (anyType2 == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m1873constructorimpl = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(List.class, false, Arrays.asList(PTypeDescriptorRegistry.STRING), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithPromise$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                        }
                    }));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m1873constructorimpl = Result.m1873constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl)) {
                    m1873constructorimpl = null;
                }
                TypeDescriptor typeDescriptor = (TypeDescriptor) m1873constructorimpl;
                if (typeDescriptor == null) {
                    typeDescriptor = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class))));
                }
                anyType2 = new AnyType(typeDescriptor, converters);
            }
            anyTypeArr[0] = anyType2;
            AnyType anyType3 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(CachePolicy.class), false));
            if (anyType3 == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    m1873constructorimpl2 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(CachePolicy.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithPromise$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(CachePolicy.class);
                        }
                    }));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    m1873constructorimpl2 = Result.m1873constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl2)) {
                    m1873constructorimpl2 = null;
                }
                TypeDescriptor typeDescriptor2 = (TypeDescriptor) m1873constructorimpl2;
                if (typeDescriptor2 == null) {
                    typeDescriptor2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(CachePolicy.class));
                }
                anyType3 = new AnyType(typeDescriptor2, converters);
            }
            anyTypeArr[1] = anyType3;
            AnyType anyType4 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Map.class), true));
            if (anyType4 == null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    m1873constructorimpl3 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Map.class, true, Arrays.asList(PTypeDescriptorRegistry.STRING, PTypeDescriptorRegistry.STRING), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithPromise$3
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                        }
                    }));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    m1873constructorimpl3 = Result.m1873constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl3)) {
                    m1873constructorimpl3 = null;
                }
                TypeDescriptor typeDescriptor3 = (TypeDescriptor) m1873constructorimpl3;
                if (typeDescriptor3 == null) {
                    typeDescriptor3 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class))));
                }
                anyType4 = new AnyType(typeDescriptor3, converters);
            }
            anyTypeArr[2] = anyType4;
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("prefetch", anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithPromise$4
                /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void invoke2(java.lang.Object[] r12, final expo.modules.kotlin.Promise r13) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "<destruct>"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r0 = "promise"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                        r0 = 0
                        r1 = r12[r0]
                        r2 = 1
                        r3 = r12[r2]
                        r4 = 2
                        r12 = r12[r4]
                        java.util.Map r12 = (java.util.Map) r12
                        expo.modules.image.records.CachePolicy r3 = (expo.modules.image.records.CachePolicy) r3
                        java.util.List r1 = (java.util.List) r1
                        expo.modules.image.ExpoImageModule r4 = expo.modules.image.ExpoImageModule.this
                        expo.modules.kotlin.AppContext r4 = r4.getAppContext()
                        android.content.Context r4 = r4.getReactContext()
                        if (r4 != 0) goto L26
                        return
                    L26:
                        kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
                        r5.<init>()
                        kotlin.jvm.internal.Ref$BooleanRef r6 = new kotlin.jvm.internal.Ref$BooleanRef
                        r6.<init>()
                        if (r12 == 0) goto L64
                        com.bumptech.glide.load.model.LazyHeaders$Builder r7 = new com.bumptech.glide.load.model.LazyHeaders$Builder
                        r7.<init>()
                        java.util.Set r12 = r12.entrySet()
                        java.util.Iterator r12 = r12.iterator()
                    L3f:
                        boolean r8 = r12.hasNext()
                        if (r8 == 0) goto L5b
                        java.lang.Object r8 = r12.next()
                        java.util.Map$Entry r8 = (java.util.Map.Entry) r8
                        java.lang.Object r9 = r8.getKey()
                        java.lang.String r9 = (java.lang.String) r9
                        java.lang.Object r8 = r8.getValue()
                        java.lang.String r8 = (java.lang.String) r8
                        r7.addHeader(r9, r8)
                        goto L3f
                    L5b:
                        com.bumptech.glide.load.model.LazyHeaders r12 = r7.build()
                        if (r12 == 0) goto L64
                        com.bumptech.glide.load.model.Headers r12 = (com.bumptech.glide.load.model.Headers) r12
                        goto L66
                    L64:
                        com.bumptech.glide.load.model.Headers r12 = com.bumptech.glide.load.model.Headers.DEFAULT
                    L66:
                        r7 = r1
                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                        java.util.Iterator r7 = r7.iterator()
                    L6d:
                        boolean r8 = r7.hasNext()
                        if (r8 == 0) goto Lbb
                        java.lang.Object r8 = r7.next()
                        java.lang.String r8 = (java.lang.String) r8
                        com.bumptech.glide.RequestManager r9 = com.bumptech.glide.Glide.with(r4)
                        com.bumptech.glide.load.model.GlideUrl r10 = new com.bumptech.glide.load.model.GlideUrl
                        r10.<init>(r8, r12)
                        com.bumptech.glide.RequestBuilder r8 = r9.load(r10)
                        r9 = 100
                        com.bumptech.glide.request.BaseRequestOptions r8 = r8.encodeQuality(r9)
                        com.bumptech.glide.RequestBuilder r8 = (com.bumptech.glide.RequestBuilder) r8
                        expo.modules.image.NoopDownsampleStrategy r9 = expo.modules.image.NoopDownsampleStrategy.INSTANCE
                        com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r9 = (com.bumptech.glide.load.resource.bitmap.DownsampleStrategy) r9
                        com.bumptech.glide.request.BaseRequestOptions r8 = r8.downsample(r9)
                        java.lang.String r9 = "downsample(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
                        com.bumptech.glide.RequestBuilder r8 = (com.bumptech.glide.RequestBuilder) r8
                        expo.modules.image.records.CachePolicy r9 = expo.modules.image.records.CachePolicy.MEMORY
                        if (r3 != r9) goto La3
                        r9 = r2
                        goto La4
                    La3:
                        r9 = r0
                    La4:
                        expo.modules.image.ExpoImageModule$definition$1$5$1$1 r10 = new kotlin.jvm.functions.Function1<com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable>, com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable>>() { // from class: expo.modules.image.ExpoImageModule$definition$1$5$1$1
                            static {
                                /*
                                    expo.modules.image.ExpoImageModule$definition$1$5$1$1 r0 = new expo.modules.image.ExpoImageModule$definition$1$5$1$1
                                    r0.<init>()
                                    
                                    // error: 0x0005: SPUT (r0 I:expo.modules.image.ExpoImageModule$definition$1$5$1$1) expo.modules.image.ExpoImageModule$definition$1$5$1$1.INSTANCE expo.modules.image.ExpoImageModule$definition$1$5$1$1
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$1$5$1$1.<clinit>():void");
                            }

                            {
                                /*
                                    r0 = this;
                                    r0.<init>()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$1$5$1$1.<init>():void");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable> invoke(com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable> r1) {
                                /*
                                    r0 = this;
                                    com.bumptech.glide.RequestBuilder r1 = (com.bumptech.glide.RequestBuilder) r1
                                    com.bumptech.glide.RequestBuilder r1 = r0.invoke(r1)
                                    return r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$1$5$1$1.invoke(java.lang.Object):java.lang.Object");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable> invoke(com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable> r2) {
                                /*
                                    r1 = this;
                                    java.lang.String r0 = "$this$customize"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                                    com.bumptech.glide.load.engine.DiskCacheStrategy r0 = com.bumptech.glide.load.engine.DiskCacheStrategy.NONE
                                    com.bumptech.glide.request.BaseRequestOptions r2 = r2.diskCacheStrategy(r0)
                                    java.lang.String r0 = "diskCacheStrategy(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                    com.bumptech.glide.RequestBuilder r2 = (com.bumptech.glide.RequestBuilder) r2
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$1$5$1$1.invoke(com.bumptech.glide.RequestBuilder):com.bumptech.glide.RequestBuilder");
                            }
                        }
                        kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
                        com.bumptech.glide.RequestBuilder r8 = expo.modules.image.GlideExtensionsKt.customize(r8, r9, r10)
                        expo.modules.image.ExpoImageModule$definition$1$5$1$2 r9 = new expo.modules.image.ExpoImageModule$definition$1$5$1$2
                        r9.<init>()
                        com.bumptech.glide.request.RequestListener r9 = (com.bumptech.glide.request.RequestListener) r9
                        com.bumptech.glide.RequestBuilder r8 = r8.listener(r9)
                        r8.submit()
                        goto L6d
                    Lbb:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithPromise$4.invoke2(java.lang.Object[], expo.modules.kotlin.Promise):void");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
            moduleDefinitionBuilder2.getAsyncFunctions().put("prefetch", asyncFunctionWithPromiseComponent);
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = asyncFunctionWithPromiseComponent;
            AsyncFunctionBuilder AsyncFunction = moduleDefinitionBuilder.AsyncFunction("writeToCacheAsync");
            String name = AsyncFunction.getName();
            TypeConverterProvider converters2 = AsyncFunction.getConverters();
            AnyType[] anyTypeArr2 = new AnyType[2];
            AnyType anyType5 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Either.class), false));
            if (anyType5 == null) {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    m1873constructorimpl4 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Either.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(URL.class, false, null), PTypeDescriptorRegistry.getOrCreateConcrete(Image.class, false, null)), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class)));
                        }
                    }));
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    m1873constructorimpl4 = Result.m1873constructorimpl(ResultKt.createFailure(th4));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl4)) {
                    m1873constructorimpl4 = null;
                }
                TypeDescriptor typeDescriptor4 = (TypeDescriptor) m1873constructorimpl4;
                if (typeDescriptor4 == null) {
                    typeDescriptor4 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class))));
                }
                anyType5 = new AnyType(typeDescriptor4, converters2);
            }
            anyTypeArr2[0] = anyType5;
            AnyType anyType6 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType6 == null) {
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    m1873constructorimpl5 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }));
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.INSTANCE;
                    m1873constructorimpl5 = Result.m1873constructorimpl(ResultKt.createFailure(th5));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl5)) {
                    m1873constructorimpl5 = null;
                }
                TypeDescriptor typeDescriptor5 = (TypeDescriptor) m1873constructorimpl5;
                if (typeDescriptor5 == null) {
                    typeDescriptor5 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                }
                anyType6 = new AnyType(typeDescriptor5, converters2);
            }
            anyTypeArr2[1] = anyType6;
            AsyncFunction.setAsyncFunctionComponent(new SuspendFunctionComponent(name, anyTypeArr2, new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3(null, this)));
            AsyncFunctionBuilder AsyncFunction2 = moduleDefinitionBuilder.AsyncFunction("loadAsync");
            String name2 = AsyncFunction2.getName();
            TypeConverterProvider converters3 = AsyncFunction2.getConverters();
            AnyType[] anyTypeArr3 = new AnyType[2];
            AnyType anyType7 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(SourceMap.class), false));
            if (anyType7 == null) {
                try {
                    Result.Companion companion11 = Result.INSTANCE;
                    m1873constructorimpl6 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(SourceMap.class, false, SourceMap.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$4
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(SourceMap.class);
                        }
                    }));
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.INSTANCE;
                    m1873constructorimpl6 = Result.m1873constructorimpl(ResultKt.createFailure(th6));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl6)) {
                    m1873constructorimpl6 = null;
                }
                TypeDescriptor typeDescriptor6 = (TypeDescriptor) m1873constructorimpl6;
                if (typeDescriptor6 == null) {
                    typeDescriptor6 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(SourceMap.class));
                }
                anyType7 = new AnyType(typeDescriptor6, converters3);
            }
            anyTypeArr3[0] = anyType7;
            AnyType anyType8 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ImageLoadOptions.class), true));
            if (anyType8 == null) {
                try {
                    Result.Companion companion13 = Result.INSTANCE;
                    m1873constructorimpl7 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ImageLoadOptions.class, true, ImageLoadOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(ImageLoadOptions.class);
                        }
                    }));
                } catch (Throwable th7) {
                    Result.Companion companion14 = Result.INSTANCE;
                    m1873constructorimpl7 = Result.m1873constructorimpl(ResultKt.createFailure(th7));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl7)) {
                    m1873constructorimpl7 = null;
                }
                TypeDescriptor typeDescriptor7 = (TypeDescriptor) m1873constructorimpl7;
                if (typeDescriptor7 == null) {
                    typeDescriptor7 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ImageLoadOptions.class));
                }
                anyType8 = new AnyType(typeDescriptor7, converters3);
            }
            anyTypeArr3[1] = anyType8;
            AsyncFunction2.setAsyncFunctionComponent(new SuspendFunctionComponent(name2, anyTypeArr3, new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$6(null, this)));
            AsyncFunctionBuilder AsyncFunction3 = moduleDefinitionBuilder.AsyncFunction("generateBlurhashAsync");
            String name3 = AsyncFunction3.getName();
            TypeConverterProvider converters4 = AsyncFunction3.getConverters();
            AnyType[] anyTypeArr4 = new AnyType[2];
            AnyType anyType9 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Either.class), false));
            if (anyType9 == null) {
                try {
                    Result.Companion companion15 = Result.INSTANCE;
                    m1873constructorimpl8 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Either.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(URL.class, false, null), PTypeDescriptorRegistry.getOrCreateConcrete(Image.class, false, null)), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$7
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class)));
                        }
                    }));
                } catch (Throwable th8) {
                    Result.Companion companion16 = Result.INSTANCE;
                    m1873constructorimpl8 = Result.m1873constructorimpl(ResultKt.createFailure(th8));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl8)) {
                    m1873constructorimpl8 = null;
                }
                TypeDescriptor typeDescriptor8 = (TypeDescriptor) m1873constructorimpl8;
                if (typeDescriptor8 == null) {
                    typeDescriptor8 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class))));
                }
                anyType9 = new AnyType(typeDescriptor8, converters4);
            }
            anyTypeArr4[0] = anyType9;
            AnyType anyType10 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Pair.class), false));
            if (anyType10 == null) {
                try {
                    Result.Companion companion17 = Result.INSTANCE;
                    m1873constructorimpl9 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Pair.class, false, Arrays.asList(PTypeDescriptorRegistry.INT, PTypeDescriptorRegistry.INT), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Pair.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Integer.TYPE)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Integer.TYPE)));
                        }
                    }));
                } catch (Throwable th9) {
                    Result.Companion companion18 = Result.INSTANCE;
                    m1873constructorimpl9 = Result.m1873constructorimpl(ResultKt.createFailure(th9));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl9)) {
                    m1873constructorimpl9 = null;
                }
                TypeDescriptor typeDescriptor9 = (TypeDescriptor) m1873constructorimpl9;
                if (typeDescriptor9 == null) {
                    typeDescriptor9 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Pair.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Integer.TYPE)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Integer.TYPE))));
                }
                anyType10 = new AnyType(typeDescriptor9, converters4);
            }
            anyTypeArr4[1] = anyType10;
            AsyncFunction3.setAsyncFunctionComponent(new SuspendFunctionComponent(name3, anyTypeArr4, new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$9(null, this)));
            AsyncFunctionBuilder AsyncFunction4 = moduleDefinitionBuilder.AsyncFunction("generateThumbhashAsync");
            String name4 = AsyncFunction4.getName();
            TypeConverterProvider converters5 = AsyncFunction4.getConverters();
            AnyType[] anyTypeArr5 = new AnyType[1];
            AnyType anyType11 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Either.class), false));
            if (anyType11 == null) {
                try {
                    Result.Companion companion19 = Result.INSTANCE;
                    m1873constructorimpl10 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Either.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(URL.class, false, null), PTypeDescriptorRegistry.getOrCreateConcrete(Image.class, false, null)), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$10
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class)));
                        }
                    }));
                } catch (Throwable th10) {
                    Result.Companion companion20 = Result.INSTANCE;
                    m1873constructorimpl10 = Result.m1873constructorimpl(ResultKt.createFailure(th10));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl10)) {
                    m1873constructorimpl10 = null;
                }
                TypeDescriptor typeDescriptor10 = (TypeDescriptor) m1873constructorimpl10;
                if (typeDescriptor10 == null) {
                    typeDescriptor10 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(URL.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Image.class))));
                }
                anyType11 = new AnyType(typeDescriptor10, converters5);
            }
            anyTypeArr5[0] = anyType11;
            AsyncFunction4.setAsyncFunctionComponent(new SuspendFunctionComponent(name4, anyTypeArr5, new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$11(null, this)));
            ModuleDefinitionBuilder moduleDefinitionBuilder3 = moduleDefinitionBuilder;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Image.class);
            Module module = moduleDefinitionBuilder3.getModule();
            if (module == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            AppContext appContext = module.getAppContext();
            String simpleName = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            AnyType anyType12 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Image.class), false));
            if (anyType12 != null) {
                anyType = anyType12;
            } else {
                try {
                    Result.Companion companion21 = Result.INSTANCE;
                    m1873constructorimpl11 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Image.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Class$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(Image.class);
                        }
                    }));
                } catch (Throwable th11) {
                    Result.Companion companion22 = Result.INSTANCE;
                    m1873constructorimpl11 = Result.m1873constructorimpl(ResultKt.createFailure(th11));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl11)) {
                    m1873constructorimpl11 = null;
                }
                TypeDescriptor typeDescriptor11 = (TypeDescriptor) m1873constructorimpl11;
                if (typeDescriptor11 == null) {
                    typeDescriptor11 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Image.class));
                }
                anyType = new AnyType(typeDescriptor11, null);
            }
            ClassComponentBuilder classComponentBuilder = new ClassComponentBuilder(appContext, simpleName, orCreateKotlinClass, anyType, moduleDefinitionBuilder3.getConverters());
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "width");
            AnyType[] anyTypeArr6 = {new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, null)};
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Integer.class);
            if (returnType == null) {
                JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Integer.class);
                if (directConverter == null) {
                    directConverter = ReturnTypeKt.getIndirectConverter(Integer.class, null);
                }
                ReturnType returnType2 = new ReturnType(directConverter);
                returnTypeProvider.getTypes().put(Integer.class, returnType2);
                returnType = returnType2;
            }
            SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr6, returnType, new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$17$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Integer.valueOf(((Image) it[0]).getRef().getIntrinsicWidth());
                }
            });
            syncFunctionComponent.setOwnerType(propertyComponentBuilderWithThis.getThisType());
            syncFunctionComponent.setCanTakeOwner(true);
            propertyComponentBuilderWithThis.setGetter(syncFunctionComponent);
            classComponentBuilder.getProperties().put("width", propertyComponentBuilderWithThis);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis2 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "height");
            AnyType[] anyTypeArr7 = {new AnyType(propertyComponentBuilderWithThis2.getThisType(), null, 2, null)};
            ReturnTypeProvider returnTypeProvider2 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType3 = returnTypeProvider2.getTypes().get(Integer.class);
            if (returnType3 == null) {
                JSTypeConverter<?> directConverter2 = ReturnTypeKt.getDirectConverter(Integer.class);
                if (directConverter2 == null) {
                    directConverter2 = ReturnTypeKt.getIndirectConverter(Integer.class, null);
                }
                ReturnType returnType4 = new ReturnType(directConverter2);
                returnTypeProvider2.getTypes().put(Integer.class, returnType4);
                returnType3 = returnType4;
            }
            SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent("get", anyTypeArr7, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$17$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Integer.valueOf(((Image) it[0]).getRef().getIntrinsicHeight());
                }
            });
            syncFunctionComponent2.setOwnerType(propertyComponentBuilderWithThis2.getThisType());
            syncFunctionComponent2.setCanTakeOwner(true);
            propertyComponentBuilderWithThis2.setGetter(syncFunctionComponent2);
            classComponentBuilder.getProperties().put("height", propertyComponentBuilderWithThis2);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis3 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "scale");
            AnyType[] anyTypeArr8 = {new AnyType(propertyComponentBuilderWithThis3.getThisType(), null, 2, null)};
            ReturnTypeProvider returnTypeProvider3 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType5 = returnTypeProvider3.getTypes().get(Float.class);
            if (returnType5 == null) {
                JSTypeConverter<?> directConverter3 = ReturnTypeKt.getDirectConverter(Float.class);
                if (directConverter3 == null) {
                    directConverter3 = ReturnTypeKt.getIndirectConverter(Float.class, null);
                }
                ReturnType returnType6 = new ReturnType(directConverter3);
                returnTypeProvider3.getTypes().put(Float.class, returnType6);
                returnType5 = returnType6;
            }
            SyncFunctionComponent syncFunctionComponent3 = new SyncFunctionComponent("get", anyTypeArr8, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$17$$inlined$Property$3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Resources resources;
                    DisplayMetrics displayMetrics;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Image image = (Image) it[0];
                    Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                    float f = (reactContext == null || (resources = reactContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
                    return Float.valueOf((DrawableKt.toBitmapOrNull$default(image.getRef(), 0, 0, null, 7, null) != null ? r8.getDensity() : 1) / (f * 160.0f));
                }
            });
            syncFunctionComponent3.setOwnerType(propertyComponentBuilderWithThis3.getThisType());
            syncFunctionComponent3.setCanTakeOwner(true);
            propertyComponentBuilderWithThis3.setGetter(syncFunctionComponent3);
            classComponentBuilder.getProperties().put("scale", propertyComponentBuilderWithThis3);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis4 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "isAnimated");
            AnyType[] anyTypeArr9 = {new AnyType(propertyComponentBuilderWithThis4.getThisType(), null, 2, null)};
            ReturnTypeProvider returnTypeProvider4 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType7 = returnTypeProvider4.getTypes().get(Boolean.class);
            if (returnType7 == null) {
                JSTypeConverter<?> directConverter4 = ReturnTypeKt.getDirectConverter(Boolean.class);
                if (directConverter4 == null) {
                    directConverter4 = ReturnTypeKt.getIndirectConverter(Boolean.class, null);
                }
                ReturnType returnType8 = new ReturnType(directConverter4);
                returnTypeProvider4.getTypes().put(Boolean.class, returnType8);
                returnType7 = returnType8;
            }
            SyncFunctionComponent syncFunctionComponent4 = new SyncFunctionComponent("get", anyTypeArr9, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$17$$inlined$Property$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Image image = (Image) it[0];
                    return Boolean.valueOf((image.getRef() instanceof GifDrawable) || (image.getRef() instanceof APNGDrawable) || (image.getRef() instanceof WebPDrawable));
                }
            });
            syncFunctionComponent4.setOwnerType(propertyComponentBuilderWithThis4.getThisType());
            syncFunctionComponent4.setCanTakeOwner(true);
            propertyComponentBuilderWithThis4.setGetter(syncFunctionComponent4);
            classComponentBuilder.getProperties().put("isAnimated", propertyComponentBuilderWithThis4);
            ClassComponentBuilder classComponentBuilder2 = classComponentBuilder;
            PropertyComponentBuilder propertyComponentBuilder = new PropertyComponentBuilder("mediaType");
            AnyType[] anyTypeArr10 = new AnyType[0];
            ReturnTypeProvider returnTypeProvider5 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType9 = returnTypeProvider5.getTypes().get(Object.class);
            if (returnType9 == null) {
                JSTypeConverter<?> directConverter5 = ReturnTypeKt.getDirectConverter(Object.class);
                if (directConverter5 == null) {
                    directConverter5 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                }
                ReturnType returnType10 = new ReturnType(directConverter5);
                returnTypeProvider5.getTypes().put(Object.class, returnType10);
                returnType9 = returnType10;
            }
            propertyComponentBuilder.setGetter(new SyncFunctionComponent("get", anyTypeArr10, returnType9, new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$17$$inlined$Property$5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            }));
            classComponentBuilder2.getProperties().put("mediaType", propertyComponentBuilder);
            moduleDefinitionBuilder3.getClassData().add(classComponentBuilder.buildClass());
            UntypedAsyncFunctionComponent untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("clearMemoryCache", new AnyType[0], new Function1<Object[], Object>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunctionWithoutArgs$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Activity currentActivity = ExpoImageModule.this.getAppContext().getCurrentActivity();
                    if (currentActivity == null) {
                        return false;
                    }
                    Glide.get(currentActivity).clearMemory();
                    return true;
                }
            });
            moduleDefinitionBuilder.getAsyncFunctions().put("clearMemoryCache", untypedAsyncFunctionComponent2);
            untypedAsyncFunctionComponent2.runOnQueue(Queues.MAIN);
            ModuleDefinitionBuilder moduleDefinitionBuilder4 = moduleDefinitionBuilder;
            AnyType[] anyTypeArr11 = new AnyType[0];
            Function1<Object[], Boolean> function1 = new Function1<Object[], Boolean>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunction$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object[] it) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Activity currentActivity = ExpoImageModule.this.getAppContext().getCurrentActivity();
                    if (currentActivity == null) {
                        z = false;
                    } else {
                        Glide.get(currentActivity).clearDiskCache();
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            };
            moduleDefinitionBuilder4.getAsyncFunctions().put("clearDiskCache", Intrinsics.areEqual(Boolean.class, Integer.TYPE) ? new IntAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1) : Intrinsics.areEqual(Boolean.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1) : Intrinsics.areEqual(Boolean.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1) : Intrinsics.areEqual(Boolean.class, Float.TYPE) ? new FloatAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1) : Intrinsics.areEqual(Boolean.class, String.class) ? new StringAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1) : new UntypedAsyncFunctionComponent("clearDiskCache", anyTypeArr11, function1));
            ModuleDefinitionBuilder moduleDefinitionBuilder5 = moduleDefinitionBuilder;
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                untypedAsyncFunctionComponent = new AsyncFunctionWithPromiseComponent("getCachePathAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunction$2
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        String str = (String) promise;
                        Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                        if (reactContext == null) {
                            return;
                        }
                        FutureTarget submit = Glide.with(reactContext).asFile().load((Object) new GlideUrl(str)).onlyRetrieveFromCache(true).submit();
                        Intrinsics.checkNotNullExpressionValue(submit, "submit(...)");
                        try {
                            ((File) submit.get()).getAbsolutePath();
                        } catch (Exception unused) {
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters6 = moduleDefinitionBuilder5.getConverters();
                AnyType[] anyTypeArr12 = new AnyType[1];
                AnyType anyType13 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                if (anyType13 == null) {
                    try {
                        Result.Companion companion23 = Result.INSTANCE;
                        m1873constructorimpl12 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunction$3
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(String.class);
                            }
                        }));
                    } catch (Throwable th12) {
                        Result.Companion companion24 = Result.INSTANCE;
                        m1873constructorimpl12 = Result.m1873constructorimpl(ResultKt.createFailure(th12));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl12)) {
                        m1873constructorimpl12 = null;
                    }
                    TypeDescriptor typeDescriptor12 = (TypeDescriptor) m1873constructorimpl12;
                    if (typeDescriptor12 == null) {
                        typeDescriptor12 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                    }
                    anyType13 = new AnyType(typeDescriptor12, converters6);
                }
                anyTypeArr12[0] = anyType13;
                untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("getCachePathAsync", anyTypeArr12, new Function1<Object[], String>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$AsyncFunction$4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        String str = (String) objArr[0];
                        Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                        if (reactContext == null) {
                            return null;
                        }
                        FutureTarget submit = Glide.with(reactContext).asFile().load((Object) new GlideUrl(str)).onlyRetrieveFromCache(true).submit();
                        Intrinsics.checkNotNullExpressionValue(submit, "submit(...)");
                        try {
                            return ((File) submit.get()).getAbsolutePath();
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                });
            }
            moduleDefinitionBuilder5.getAsyncFunctions().put("getCachePathAsync", untypedAsyncFunctionComponent);
            AsyncFunctionBuilder AsyncFunction5 = moduleDefinitionBuilder.AsyncFunction("readFromCacheAsync");
            String name5 = AsyncFunction5.getName();
            TypeConverterProvider converters7 = AsyncFunction5.getConverters();
            AnyType[] anyTypeArr13 = new AnyType[1];
            AnyType anyType14 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType14 == null) {
                try {
                    Result.Companion companion25 = Result.INSTANCE;
                    m1873constructorimpl13 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }));
                } catch (Throwable th13) {
                    Result.Companion companion26 = Result.INSTANCE;
                    m1873constructorimpl13 = Result.m1873constructorimpl(ResultKt.createFailure(th13));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl13)) {
                    m1873constructorimpl13 = null;
                }
                TypeDescriptor typeDescriptor13 = (TypeDescriptor) m1873constructorimpl13;
                if (typeDescriptor13 == null) {
                    typeDescriptor13 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                }
                anyType14 = new AnyType(typeDescriptor13, converters7);
            }
            anyTypeArr13[0] = anyType14;
            AsyncFunction5.setAsyncFunctionComponent(new SuspendFunctionComponent(name5, anyTypeArr13, new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$13(null, this)));
            ModuleDefinitionBuilder moduleDefinitionBuilder6 = moduleDefinitionBuilder;
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class);
            try {
                Result.Companion companion27 = Result.INSTANCE;
                m1873constructorimpl14 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$View$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(ExpoImageViewWrapper.class);
                    }
                }));
            } catch (Throwable th14) {
                Result.Companion companion28 = Result.INSTANCE;
                m1873constructorimpl14 = Result.m1873constructorimpl(ResultKt.createFailure(th14));
            }
            if (Result.m1879isFailureimpl(m1873constructorimpl14)) {
                m1873constructorimpl14 = null;
            }
            TypeDescriptor typeDescriptor14 = (TypeDescriptor) m1873constructorimpl14;
            if (typeDescriptor14 == null) {
                typeDescriptor14 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
            }
            ViewDefinitionBuilder viewDefinitionBuilder = new ViewDefinitionBuilder(orCreateKotlinClass2, typeDescriptor14, moduleDefinitionBuilder6.getConverters());
            CSSPropsKt.UseCSSProps(viewDefinitionBuilder);
            viewDefinitionBuilder.Events("onLoadStart", "onProgress", "onError", "onLoad", "onDisplay");
            Function2<ExpoImageViewWrapper, EitherOfThree<List<? extends SourceMap>, SharedRef<Drawable>, SharedRef<Bitmap>>, Unit> function2 = new Function2<ExpoImageViewWrapper, EitherOfThree<List<? extends SourceMap>, SharedRef<Drawable>, SharedRef<Bitmap>>, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, EitherOfThree<List<? extends SourceMap>, SharedRef<Drawable>, SharedRef<Bitmap>> eitherOfThree) {
                    invoke2(expoImageViewWrapper, (EitherOfThree<List<SourceMap>, SharedRef<Drawable>, SharedRef<Bitmap>>) eitherOfThree);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, EitherOfThree<List<SourceMap>, SharedRef<Drawable>, SharedRef<Bitmap>> eitherOfThree) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (eitherOfThree == null) {
                        view.setSources$expo_image_release(CollectionsKt.emptyList());
                        return;
                    }
                    if (eitherOfThree.isFirstType(Reflection.getOrCreateKotlinClass(List.class))) {
                        view.setSources$expo_image_release(eitherOfThree.getFirstType(Reflection.getOrCreateKotlinClass(List.class)));
                        return;
                    }
                    if (eitherOfThree.isSecondType(Reflection.getOrCreateKotlinClass(SharedRef.class))) {
                        view.setSources$expo_image_release(CollectionsKt.listOf(new DecodedSource(eitherOfThree.getSecondType(Reflection.getOrCreateKotlinClass(SharedRef.class)).getRef())));
                        return;
                    }
                    Bitmap ref = eitherOfThree.getThirdType(Reflection.getOrCreateKotlinClass(SharedRef.class)).getRef();
                    Context reactContext = ExpoImageModule.this.getAppContext().getReactContext();
                    if (reactContext == null) {
                        throw new Exceptions.ReactContextLost();
                    }
                    view.setSources$expo_image_release(CollectionsKt.listOf(new DecodedSource(new BitmapDrawable(reactContext.getResources(), ref))));
                }
            };
            AnyType anyType15 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(EitherOfThree.class), true));
            if (anyType15 == null) {
                try {
                    Result.Companion companion29 = Result.INSTANCE;
                    m1873constructorimpl15 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(EitherOfThree.class, true, Arrays.asList(PTypeDescriptorRegistry.getOrCreateParameterized(List.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(SourceMap.class, false, SourceMap.__Pika.__pika$IntrospectionData)), null), PTypeDescriptorRegistry.getOrCreateParameterized(SharedRef.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(Drawable.class, false, null)), null), PTypeDescriptorRegistry.getOrCreateParameterized(SharedRef.class, false, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(Bitmap.class, false, null)), null)), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(EitherOfThree.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SourceMap.class)))), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SharedRef.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Drawable.class)))), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SharedRef.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Bitmap.class)))));
                        }
                    }));
                } catch (Throwable th15) {
                    Result.Companion companion30 = Result.INSTANCE;
                    m1873constructorimpl15 = Result.m1873constructorimpl(ResultKt.createFailure(th15));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl15)) {
                    m1873constructorimpl15 = null;
                }
                TypeDescriptor typeDescriptor15 = (TypeDescriptor) m1873constructorimpl15;
                if (typeDescriptor15 == null) {
                    typeDescriptor15 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(EitherOfThree.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SourceMap.class)))), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SharedRef.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Drawable.class)))), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SharedRef.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(Bitmap.class))))));
                }
                anyType15 = new AnyType(typeDescriptor15, null);
            }
            viewDefinitionBuilder.getProps().put("source", new ConcreteViewProp("source", anyType15, function2));
            ExpoImageModule$definition$1$15$2 expoImageModule$definition$1$15$2 = new Function2<ExpoImageViewWrapper, ContentFit, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, ContentFit contentFit) {
                    invoke2(expoImageViewWrapper, contentFit);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, ContentFit contentFit) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (contentFit == null) {
                        contentFit = ContentFit.Cover;
                    }
                    view.setContentFit$expo_image_release(contentFit);
                }
            };
            AnyType anyType16 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ContentFit.class), true));
            if (anyType16 == null) {
                try {
                    Result.Companion companion31 = Result.INSTANCE;
                    m1873constructorimpl16 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ContentFit.class, true, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(ContentFit.class);
                        }
                    }));
                } catch (Throwable th16) {
                    Result.Companion companion32 = Result.INSTANCE;
                    m1873constructorimpl16 = Result.m1873constructorimpl(ResultKt.createFailure(th16));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl16)) {
                    m1873constructorimpl16 = null;
                }
                TypeDescriptor typeDescriptor16 = (TypeDescriptor) m1873constructorimpl16;
                if (typeDescriptor16 == null) {
                    typeDescriptor16 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ContentFit.class));
                }
                anyType16 = new AnyType(typeDescriptor16, null);
            }
            viewDefinitionBuilder.getProps().put("contentFit", new ConcreteViewProp("contentFit", anyType16, expoImageModule$definition$1$15$2));
            ExpoImageModule$definition$1$15$3 expoImageModule$definition$1$15$3 = new Function2<ExpoImageViewWrapper, ContentFit, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, ContentFit contentFit) {
                    invoke2(expoImageViewWrapper, contentFit);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, ContentFit contentFit) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (contentFit == null) {
                        contentFit = ContentFit.ScaleDown;
                    }
                    view.setPlaceholderContentFit$expo_image_release(contentFit);
                }
            };
            AnyType anyType17 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ContentFit.class), true));
            if (anyType17 == null) {
                try {
                    Result.Companion companion33 = Result.INSTANCE;
                    m1873constructorimpl17 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ContentFit.class, true, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$3
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(ContentFit.class);
                        }
                    }));
                } catch (Throwable th17) {
                    Result.Companion companion34 = Result.INSTANCE;
                    m1873constructorimpl17 = Result.m1873constructorimpl(ResultKt.createFailure(th17));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl17)) {
                    m1873constructorimpl17 = null;
                }
                TypeDescriptor typeDescriptor17 = (TypeDescriptor) m1873constructorimpl17;
                if (typeDescriptor17 == null) {
                    typeDescriptor17 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ContentFit.class));
                }
                anyType17 = new AnyType(typeDescriptor17, null);
            }
            viewDefinitionBuilder.getProps().put("placeholderContentFit", new ConcreteViewProp("placeholderContentFit", anyType17, expoImageModule$definition$1$15$3));
            ExpoImageModule$definition$1$15$4 expoImageModule$definition$1$15$4 = new Function2<ExpoImageViewWrapper, ContentPosition, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, ContentPosition contentPosition) {
                    invoke2(expoImageViewWrapper, contentPosition);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, ContentPosition contentPosition) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (contentPosition == null) {
                        contentPosition = ContentPosition.INSTANCE.getCenter();
                    }
                    view.setContentPosition$expo_image_release(contentPosition);
                }
            };
            AnyType anyType18 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ContentPosition.class), true));
            if (anyType18 == null) {
                try {
                    Result.Companion companion35 = Result.INSTANCE;
                    m1873constructorimpl18 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ContentPosition.class, true, ContentPosition.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$4
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(ContentPosition.class);
                        }
                    }));
                } catch (Throwable th18) {
                    Result.Companion companion36 = Result.INSTANCE;
                    m1873constructorimpl18 = Result.m1873constructorimpl(ResultKt.createFailure(th18));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl18)) {
                    m1873constructorimpl18 = null;
                }
                TypeDescriptor typeDescriptor18 = (TypeDescriptor) m1873constructorimpl18;
                if (typeDescriptor18 == null) {
                    typeDescriptor18 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ContentPosition.class));
                }
                anyType18 = new AnyType(typeDescriptor18, null);
            }
            viewDefinitionBuilder.getProps().put("contentPosition", new ConcreteViewProp("contentPosition", anyType18, expoImageModule$definition$1$15$4));
            ExpoImageModule$definition$1$15$5 expoImageModule$definition$1$15$5 = new Function2<ExpoImageViewWrapper, Integer, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Integer num) {
                    invoke2(expoImageViewWrapper, num);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Integer num) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (num == null || num.intValue() <= 0) {
                        num = null;
                    }
                    view.setBlurRadius$expo_image_release(num);
                }
            };
            AnyType anyType19 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Integer.class), true));
            if (anyType19 == null) {
                try {
                    Result.Companion companion37 = Result.INSTANCE;
                    m1873constructorimpl19 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Integer.class);
                        }
                    }));
                } catch (Throwable th19) {
                    Result.Companion companion38 = Result.INSTANCE;
                    m1873constructorimpl19 = Result.m1873constructorimpl(ResultKt.createFailure(th19));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl19)) {
                    m1873constructorimpl19 = null;
                }
                TypeDescriptor typeDescriptor19 = (TypeDescriptor) m1873constructorimpl19;
                if (typeDescriptor19 == null) {
                    typeDescriptor19 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
                }
                anyType19 = new AnyType(typeDescriptor19, null);
            }
            viewDefinitionBuilder.getProps().put("blurRadius", new ConcreteViewProp("blurRadius", anyType19, expoImageModule$definition$1$15$5));
            ExpoImageModule$definition$1$15$6 expoImageModule$definition$1$15$6 = new Function2<ExpoImageViewWrapper, ImageTransition, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, ImageTransition imageTransition) {
                    invoke2(expoImageViewWrapper, imageTransition);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, ImageTransition imageTransition) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setTransition$expo_image_release(imageTransition);
                }
            };
            AnyType anyType20 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ImageTransition.class), true));
            if (anyType20 == null) {
                try {
                    Result.Companion companion39 = Result.INSTANCE;
                    m1873constructorimpl20 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ImageTransition.class, true, ImageTransition.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$6
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(ImageTransition.class);
                        }
                    }));
                } catch (Throwable th20) {
                    Result.Companion companion40 = Result.INSTANCE;
                    m1873constructorimpl20 = Result.m1873constructorimpl(ResultKt.createFailure(th20));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl20)) {
                    m1873constructorimpl20 = null;
                }
                TypeDescriptor typeDescriptor20 = (TypeDescriptor) m1873constructorimpl20;
                if (typeDescriptor20 == null) {
                    typeDescriptor20 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(ImageTransition.class));
                }
                anyType20 = new AnyType(typeDescriptor20, null);
            }
            viewDefinitionBuilder.getProps().put("transition", new ConcreteViewProp("transition", anyType20, expoImageModule$definition$1$15$6));
            ExpoImageModule$definition$1$15$7 expoImageModule$definition$1$15$7 = new Function2<ExpoImageViewWrapper, Integer, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Integer num) {
                    invoke2(expoImageViewWrapper, num);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Integer num) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setTintColor$expo_image_release(num);
                }
            };
            AnyType anyType21 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Integer.class), true));
            if (anyType21 == null) {
                try {
                    Result.Companion companion41 = Result.INSTANCE;
                    m1873constructorimpl21 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.INT_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$7
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Integer.class);
                        }
                    }));
                } catch (Throwable th21) {
                    Result.Companion companion42 = Result.INSTANCE;
                    m1873constructorimpl21 = Result.m1873constructorimpl(ResultKt.createFailure(th21));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl21)) {
                    m1873constructorimpl21 = null;
                }
                TypeDescriptor typeDescriptor21 = (TypeDescriptor) m1873constructorimpl21;
                if (typeDescriptor21 == null) {
                    typeDescriptor21 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Integer.class));
                }
                anyType21 = new AnyType(typeDescriptor21, null);
            }
            viewDefinitionBuilder.getProps().put("tintColor", new ConcreteViewProp("tintColor", anyType21, expoImageModule$definition$1$15$7));
            ExpoImageModule$definition$1$15$8 expoImageModule$definition$1$15$8 = new Function2<ExpoImageViewWrapper, List<? extends SourceMap>, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$8
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, List<? extends SourceMap> list) {
                    invoke2(expoImageViewWrapper, (List<SourceMap>) list);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, List<SourceMap> list) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                    view.setPlaceholders$expo_image_release(list);
                }
            };
            AnyType anyType22 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(List.class), true));
            if (anyType22 == null) {
                try {
                    Result.Companion companion43 = Result.INSTANCE;
                    m1873constructorimpl22 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(List.class, true, Arrays.asList(PTypeDescriptorRegistry.getOrCreateConcrete(SourceMap.class, false, SourceMap.__Pika.__pika$IntrospectionData)), null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SourceMap.class)));
                        }
                    }));
                } catch (Throwable th22) {
                    Result.Companion companion44 = Result.INSTANCE;
                    m1873constructorimpl22 = Result.m1873constructorimpl(ResultKt.createFailure(th22));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl22)) {
                    m1873constructorimpl22 = null;
                }
                TypeDescriptor typeDescriptor22 = (TypeDescriptor) m1873constructorimpl22;
                if (typeDescriptor22 == null) {
                    typeDescriptor22 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(SourceMap.class))));
                }
                anyType22 = new AnyType(typeDescriptor22, null);
            }
            viewDefinitionBuilder.getProps().put("placeholder", new ConcreteViewProp("placeholder", anyType22, expoImageModule$definition$1$15$8));
            ExpoImageModule$definition$1$15$9 expoImageModule$definition$1$15$9 = new Function2<ExpoImageViewWrapper, Boolean, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$9
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
                    invoke2(expoImageViewWrapper, bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Boolean bool) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setAccessible$expo_image_release(Intrinsics.areEqual((Object) bool, (Object) true));
                }
            };
            AnyType anyType23 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), true));
            if (anyType23 == null) {
                try {
                    Result.Companion companion45 = Result.INSTANCE;
                    m1873constructorimpl23 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$9
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Boolean.class);
                        }
                    }));
                } catch (Throwable th23) {
                    Result.Companion companion46 = Result.INSTANCE;
                    m1873constructorimpl23 = Result.m1873constructorimpl(ResultKt.createFailure(th23));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl23)) {
                    m1873constructorimpl23 = null;
                }
                TypeDescriptor typeDescriptor23 = (TypeDescriptor) m1873constructorimpl23;
                if (typeDescriptor23 == null) {
                    typeDescriptor23 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Boolean.class));
                }
                anyType23 = new AnyType(typeDescriptor23, null);
            }
            viewDefinitionBuilder.getProps().put("accessible", new ConcreteViewProp("accessible", anyType23, expoImageModule$definition$1$15$9));
            ExpoImageModule$definition$1$15$10 expoImageModule$definition$1$15$10 = new Function2<ExpoImageViewWrapper, String, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$10
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, String str) {
                    invoke2(expoImageViewWrapper, str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, String str) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setAccessibilityLabel$expo_image_release(str);
                }
            };
            AnyType anyType24 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType24 == null) {
                try {
                    Result.Companion companion47 = Result.INSTANCE;
                    m1873constructorimpl24 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$10
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(String.class);
                        }
                    }));
                } catch (Throwable th24) {
                    Result.Companion companion48 = Result.INSTANCE;
                    m1873constructorimpl24 = Result.m1873constructorimpl(ResultKt.createFailure(th24));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl24)) {
                    m1873constructorimpl24 = null;
                }
                TypeDescriptor typeDescriptor24 = (TypeDescriptor) m1873constructorimpl24;
                if (typeDescriptor24 == null) {
                    typeDescriptor24 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                }
                anyType24 = new AnyType(typeDescriptor24, null);
            }
            viewDefinitionBuilder.getProps().put(ViewProps.ACCESSIBILITY_LABEL, new ConcreteViewProp(ViewProps.ACCESSIBILITY_LABEL, anyType24, expoImageModule$definition$1$15$10));
            ExpoImageModule$definition$1$15$11 expoImageModule$definition$1$15$11 = new Function2<ExpoImageViewWrapper, Boolean, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$11
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
                    invoke2(expoImageViewWrapper, bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Boolean bool) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setFocusableProp$expo_image_release(Intrinsics.areEqual((Object) bool, (Object) true));
                }
            };
            AnyType anyType25 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), true));
            if (anyType25 == null) {
                try {
                    Result.Companion companion49 = Result.INSTANCE;
                    m1873constructorimpl25 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$11
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Boolean.class);
                        }
                    }));
                } catch (Throwable th25) {
                    Result.Companion companion50 = Result.INSTANCE;
                    m1873constructorimpl25 = Result.m1873constructorimpl(ResultKt.createFailure(th25));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl25)) {
                    m1873constructorimpl25 = null;
                }
                TypeDescriptor typeDescriptor25 = (TypeDescriptor) m1873constructorimpl25;
                if (typeDescriptor25 == null) {
                    typeDescriptor25 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Boolean.class));
                }
                anyType25 = new AnyType(typeDescriptor25, null);
            }
            viewDefinitionBuilder.getProps().put("focusable", new ConcreteViewProp("focusable", anyType25, expoImageModule$definition$1$15$11));
            ExpoImageModule$definition$1$15$12 expoImageModule$definition$1$15$12 = new Function2<ExpoImageViewWrapper, Priority, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$12
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Priority priority) {
                    invoke2(expoImageViewWrapper, priority);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Priority priority) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (priority == null) {
                        priority = Priority.NORMAL;
                    }
                    view.setPriority$expo_image_release(priority);
                }
            };
            AnyType anyType26 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Priority.class), true));
            if (anyType26 == null) {
                try {
                    Result.Companion companion51 = Result.INSTANCE;
                    m1873constructorimpl26 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Priority.class, true, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$12
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Priority.class);
                        }
                    }));
                } catch (Throwable th26) {
                    Result.Companion companion52 = Result.INSTANCE;
                    m1873constructorimpl26 = Result.m1873constructorimpl(ResultKt.createFailure(th26));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl26)) {
                    m1873constructorimpl26 = null;
                }
                TypeDescriptor typeDescriptor26 = (TypeDescriptor) m1873constructorimpl26;
                if (typeDescriptor26 == null) {
                    typeDescriptor26 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Priority.class));
                }
                anyType26 = new AnyType(typeDescriptor26, null);
            }
            viewDefinitionBuilder.getProps().put("priority", new ConcreteViewProp("priority", anyType26, expoImageModule$definition$1$15$12));
            ExpoImageModule$definition$1$15$13 expoImageModule$definition$1$15$13 = new Function2<ExpoImageViewWrapper, CachePolicy, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$13
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, CachePolicy cachePolicy) {
                    invoke2(expoImageViewWrapper, cachePolicy);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, CachePolicy cachePolicy) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (cachePolicy == null) {
                        cachePolicy = CachePolicy.DISK;
                    }
                    view.setCachePolicy$expo_image_release(cachePolicy);
                }
            };
            AnyType anyType27 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(CachePolicy.class), true));
            if (anyType27 == null) {
                try {
                    Result.Companion companion53 = Result.INSTANCE;
                    m1873constructorimpl27 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(CachePolicy.class, true, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$13
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(CachePolicy.class);
                        }
                    }));
                } catch (Throwable th27) {
                    Result.Companion companion54 = Result.INSTANCE;
                    m1873constructorimpl27 = Result.m1873constructorimpl(ResultKt.createFailure(th27));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl27)) {
                    m1873constructorimpl27 = null;
                }
                TypeDescriptor typeDescriptor27 = (TypeDescriptor) m1873constructorimpl27;
                if (typeDescriptor27 == null) {
                    typeDescriptor27 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(CachePolicy.class));
                }
                anyType27 = new AnyType(typeDescriptor27, null);
            }
            viewDefinitionBuilder.getProps().put("cachePolicy", new ConcreteViewProp("cachePolicy", anyType27, expoImageModule$definition$1$15$13));
            ExpoImageModule$definition$1$15$14 expoImageModule$definition$1$15$14 = new Function2<ExpoImageViewWrapper, String, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$14
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, String str) {
                    invoke2(expoImageViewWrapper, str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, String str) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setRecyclingKey(str);
                }
            };
            AnyType anyType28 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType28 == null) {
                try {
                    Result.Companion companion55 = Result.INSTANCE;
                    m1873constructorimpl28 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$14
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(String.class);
                        }
                    }));
                } catch (Throwable th28) {
                    Result.Companion companion56 = Result.INSTANCE;
                    m1873constructorimpl28 = Result.m1873constructorimpl(ResultKt.createFailure(th28));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl28)) {
                    m1873constructorimpl28 = null;
                }
                TypeDescriptor typeDescriptor28 = (TypeDescriptor) m1873constructorimpl28;
                if (typeDescriptor28 == null) {
                    typeDescriptor28 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                }
                anyType28 = new AnyType(typeDescriptor28, null);
            }
            viewDefinitionBuilder.getProps().put("recyclingKey", new ConcreteViewProp("recyclingKey", anyType28, expoImageModule$definition$1$15$14));
            ExpoImageModule$definition$1$15$15 expoImageModule$definition$1$15$15 = new Function2<ExpoImageViewWrapper, Boolean, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$15
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
                    invoke2(expoImageViewWrapper, bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Boolean bool) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setAllowDownscaling$expo_image_release(!Intrinsics.areEqual((Object) bool, (Object) false));
                }
            };
            AnyType anyType29 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), true));
            if (anyType29 == null) {
                try {
                    Result.Companion companion57 = Result.INSTANCE;
                    m1873constructorimpl29 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$15
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Boolean.class);
                        }
                    }));
                } catch (Throwable th29) {
                    Result.Companion companion58 = Result.INSTANCE;
                    m1873constructorimpl29 = Result.m1873constructorimpl(ResultKt.createFailure(th29));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl29)) {
                    m1873constructorimpl29 = null;
                }
                TypeDescriptor typeDescriptor29 = (TypeDescriptor) m1873constructorimpl29;
                if (typeDescriptor29 == null) {
                    typeDescriptor29 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Boolean.class));
                }
                anyType29 = new AnyType(typeDescriptor29, null);
            }
            viewDefinitionBuilder.getProps().put("allowDownscaling", new ConcreteViewProp("allowDownscaling", anyType29, expoImageModule$definition$1$15$15));
            ExpoImageModule$definition$1$15$16 expoImageModule$definition$1$15$16 = new Function2<ExpoImageViewWrapper, Boolean, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$16
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, Boolean bool) {
                    invoke2(expoImageViewWrapper, bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, Boolean bool) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.setAutoplay$expo_image_release(!Intrinsics.areEqual((Object) bool, (Object) false));
                }
            };
            AnyType anyType30 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), true));
            if (anyType30 == null) {
                try {
                    Result.Companion companion59 = Result.INSTANCE;
                    m1873constructorimpl30 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.BOOLEAN_NULLABLE), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$16
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Boolean.class);
                        }
                    }));
                } catch (Throwable th30) {
                    Result.Companion companion60 = Result.INSTANCE;
                    m1873constructorimpl30 = Result.m1873constructorimpl(ResultKt.createFailure(th30));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl30)) {
                    m1873constructorimpl30 = null;
                }
                TypeDescriptor typeDescriptor30 = (TypeDescriptor) m1873constructorimpl30;
                if (typeDescriptor30 == null) {
                    typeDescriptor30 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Boolean.class));
                }
                anyType30 = new AnyType(typeDescriptor30, null);
            }
            viewDefinitionBuilder.getProps().put("autoplay", new ConcreteViewProp("autoplay", anyType30, expoImageModule$definition$1$15$16));
            ExpoImageModule$definition$1$15$17 expoImageModule$definition$1$15$17 = new Function2<ExpoImageViewWrapper, DecodeFormat, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$1$15$17
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ExpoImageViewWrapper expoImageViewWrapper, DecodeFormat decodeFormat) {
                    invoke2(expoImageViewWrapper, decodeFormat);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ExpoImageViewWrapper view, DecodeFormat decodeFormat) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (decodeFormat == null) {
                        decodeFormat = DecodeFormat.ARGB_8888;
                    }
                    view.setDecodeFormat$expo_image_release(decodeFormat);
                }
            };
            AnyType anyType31 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DecodeFormat.class), true));
            if (anyType31 == null) {
                try {
                    Result.Companion companion61 = Result.INSTANCE;
                    m1873constructorimpl31 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(DecodeFormat.class, true, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$Prop$17
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(DecodeFormat.class);
                        }
                    }));
                } catch (Throwable th31) {
                    Result.Companion companion62 = Result.INSTANCE;
                    m1873constructorimpl31 = Result.m1873constructorimpl(ResultKt.createFailure(th31));
                }
                if (Result.m1879isFailureimpl(m1873constructorimpl31)) {
                    m1873constructorimpl31 = null;
                }
                TypeDescriptor typeDescriptor31 = (TypeDescriptor) m1873constructorimpl31;
                if (typeDescriptor31 == null) {
                    typeDescriptor31 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(DecodeFormat.class));
                }
                anyType31 = new AnyType(typeDescriptor31, null);
            }
            viewDefinitionBuilder.getProps().put("decodeFormat", new ConcreteViewProp("decodeFormat", anyType31, expoImageModule$definition$1$15$17));
            if (ExpoImageViewWrapper.class == Promise.class) {
                intAsyncFunctionComponent = new AsyncFunctionWithPromiseComponent("startAnimating", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((ExpoImageViewWrapper) promise).setIsAnimating(true);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AnyType[] anyTypeArr14 = new AnyType[1];
                AnyType anyType32 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class), false));
                if (anyType32 == null) {
                    try {
                        Result.Companion companion63 = Result.INSTANCE;
                        m1873constructorimpl32 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$2
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(ExpoImageViewWrapper.class);
                            }
                        }));
                    } catch (Throwable th32) {
                        Result.Companion companion64 = Result.INSTANCE;
                        m1873constructorimpl32 = Result.m1873constructorimpl(ResultKt.createFailure(th32));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl32)) {
                        m1873constructorimpl32 = null;
                    }
                    TypeDescriptor typeDescriptor32 = (TypeDescriptor) m1873constructorimpl32;
                    if (typeDescriptor32 == null) {
                        typeDescriptor32 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
                    }
                    anyType32 = new AnyType(typeDescriptor32, null);
                }
                anyTypeArr14[0] = anyType32;
                Function1<Object[], Unit> function12 = new Function1<Object[], Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((ExpoImageViewWrapper) objArr[0]).setIsAnimating(true);
                        return Unit.INSTANCE;
                    }
                };
                intAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, Integer.TYPE) ? new IntAsyncFunctionComponent("startAnimating", anyTypeArr14, function12) : Intrinsics.areEqual(Unit.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("startAnimating", anyTypeArr14, function12) : Intrinsics.areEqual(Unit.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("startAnimating", anyTypeArr14, function12) : Intrinsics.areEqual(Unit.class, Float.TYPE) ? new FloatAsyncFunctionComponent("startAnimating", anyTypeArr14, function12) : Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("startAnimating", anyTypeArr14, function12) : new UntypedAsyncFunctionComponent("startAnimating", anyTypeArr14, function12);
            }
            viewDefinitionBuilder.getAsyncFunctions().put("startAnimating", intAsyncFunctionComponent);
            if (ExpoImageViewWrapper.class == Promise.class) {
                intAsyncFunctionComponent2 = new AsyncFunctionWithPromiseComponent("stopAnimating", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$4
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((ExpoImageViewWrapper) promise).setIsAnimating(false);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AnyType[] anyTypeArr15 = new AnyType[1];
                AnyType anyType33 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class), false));
                if (anyType33 == null) {
                    try {
                        Result.Companion companion65 = Result.INSTANCE;
                        m1873constructorimpl33 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$5
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(ExpoImageViewWrapper.class);
                            }
                        }));
                    } catch (Throwable th33) {
                        Result.Companion companion66 = Result.INSTANCE;
                        m1873constructorimpl33 = Result.m1873constructorimpl(ResultKt.createFailure(th33));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl33)) {
                        m1873constructorimpl33 = null;
                    }
                    TypeDescriptor typeDescriptor33 = (TypeDescriptor) m1873constructorimpl33;
                    if (typeDescriptor33 == null) {
                        typeDescriptor33 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
                    }
                    anyType33 = new AnyType(typeDescriptor33, null);
                }
                anyTypeArr15[0] = anyType33;
                Function1<Object[], Unit> function13 = new Function1<Object[], Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((ExpoImageViewWrapper) objArr[0]).setIsAnimating(false);
                        return Unit.INSTANCE;
                    }
                };
                intAsyncFunctionComponent2 = Intrinsics.areEqual(Unit.class, Integer.TYPE) ? new IntAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13) : Intrinsics.areEqual(Unit.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13) : Intrinsics.areEqual(Unit.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13) : Intrinsics.areEqual(Unit.class, Float.TYPE) ? new FloatAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13) : Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13) : new UntypedAsyncFunctionComponent("stopAnimating", anyTypeArr15, function13);
            }
            viewDefinitionBuilder.getAsyncFunctions().put("stopAnimating", intAsyncFunctionComponent2);
            if (ExpoImageViewWrapper.class == Promise.class) {
                intAsyncFunctionComponent3 = new AsyncFunctionWithPromiseComponent("lockResourceAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((ExpoImageViewWrapper) promise).setLockResource$expo_image_release(true);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AnyType[] anyTypeArr16 = new AnyType[1];
                AnyType anyType34 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class), false));
                if (anyType34 == null) {
                    try {
                        Result.Companion companion67 = Result.INSTANCE;
                        m1873constructorimpl34 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$8
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(ExpoImageViewWrapper.class);
                            }
                        }));
                    } catch (Throwable th34) {
                        Result.Companion companion68 = Result.INSTANCE;
                        m1873constructorimpl34 = Result.m1873constructorimpl(ResultKt.createFailure(th34));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl34)) {
                        m1873constructorimpl34 = null;
                    }
                    TypeDescriptor typeDescriptor34 = (TypeDescriptor) m1873constructorimpl34;
                    if (typeDescriptor34 == null) {
                        typeDescriptor34 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
                    }
                    anyType34 = new AnyType(typeDescriptor34, null);
                }
                anyTypeArr16[0] = anyType34;
                Function1<Object[], Unit> function14 = new Function1<Object[], Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((ExpoImageViewWrapper) objArr[0]).setLockResource$expo_image_release(true);
                        return Unit.INSTANCE;
                    }
                };
                intAsyncFunctionComponent3 = Intrinsics.areEqual(Unit.class, Integer.TYPE) ? new IntAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14) : Intrinsics.areEqual(Unit.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14) : Intrinsics.areEqual(Unit.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14) : Intrinsics.areEqual(Unit.class, Float.TYPE) ? new FloatAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14) : Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14) : new UntypedAsyncFunctionComponent("lockResourceAsync", anyTypeArr16, function14);
            }
            viewDefinitionBuilder.getAsyncFunctions().put("lockResourceAsync", intAsyncFunctionComponent3);
            if (ExpoImageViewWrapper.class == Promise.class) {
                intAsyncFunctionComponent4 = new AsyncFunctionWithPromiseComponent("unlockResourceAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$10
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((ExpoImageViewWrapper) promise).setLockResource$expo_image_release(false);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AnyType[] anyTypeArr17 = new AnyType[1];
                AnyType anyType35 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class), false));
                if (anyType35 == null) {
                    try {
                        Result.Companion companion69 = Result.INSTANCE;
                        m1873constructorimpl35 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$11
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(ExpoImageViewWrapper.class);
                            }
                        }));
                    } catch (Throwable th35) {
                        Result.Companion companion70 = Result.INSTANCE;
                        m1873constructorimpl35 = Result.m1873constructorimpl(ResultKt.createFailure(th35));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl35)) {
                        m1873constructorimpl35 = null;
                    }
                    TypeDescriptor typeDescriptor35 = (TypeDescriptor) m1873constructorimpl35;
                    if (typeDescriptor35 == null) {
                        typeDescriptor35 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
                    }
                    anyType35 = new AnyType(typeDescriptor35, null);
                }
                anyTypeArr17[0] = anyType35;
                Function1<Object[], Unit> function15 = new Function1<Object[], Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$12
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((ExpoImageViewWrapper) objArr[0]).setLockResource$expo_image_release(false);
                        return Unit.INSTANCE;
                    }
                };
                intAsyncFunctionComponent4 = Intrinsics.areEqual(Unit.class, Integer.TYPE) ? new IntAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15) : Intrinsics.areEqual(Unit.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15) : Intrinsics.areEqual(Unit.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15) : Intrinsics.areEqual(Unit.class, Float.TYPE) ? new FloatAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15) : Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15) : new UntypedAsyncFunctionComponent("unlockResourceAsync", anyTypeArr17, function15);
            }
            viewDefinitionBuilder.getAsyncFunctions().put("unlockResourceAsync", intAsyncFunctionComponent4);
            if (ExpoImageViewWrapper.class == Promise.class) {
                intAsyncFunctionComponent5 = new AsyncFunctionWithPromiseComponent("reloadAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$13
                    /* JADX WARN: Multi-variable type inference failed */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) promise;
                        expoImageViewWrapper.setShouldRerender$expo_image_release(true);
                        ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default(expoImageViewWrapper, false, true, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                AnyType[] anyTypeArr18 = new AnyType[1];
                AnyType anyType36 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ExpoImageViewWrapper.class), false));
                if (anyType36 == null) {
                    try {
                        Result.Companion companion71 = Result.INSTANCE;
                        m1873constructorimpl36 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(ExpoImageViewWrapper.class, false, null)), new Function0<KType>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$14
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(ExpoImageViewWrapper.class);
                            }
                        }));
                    } catch (Throwable th36) {
                        Result.Companion companion72 = Result.INSTANCE;
                        m1873constructorimpl36 = Result.m1873constructorimpl(ResultKt.createFailure(th36));
                    }
                    if (Result.m1879isFailureimpl(m1873constructorimpl36)) {
                        m1873constructorimpl36 = null;
                    }
                    TypeDescriptor typeDescriptor36 = (TypeDescriptor) m1873constructorimpl36;
                    if (typeDescriptor36 == null) {
                        typeDescriptor36 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(ExpoImageViewWrapper.class));
                    }
                    anyType36 = new AnyType(typeDescriptor36, null);
                }
                anyTypeArr18[0] = anyType36;
                Function1<Object[], Unit> function16 = new Function1<Object[], Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$AsyncFunction$15
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) objArr[0];
                        expoImageViewWrapper.setShouldRerender$expo_image_release(true);
                        ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default(expoImageViewWrapper, false, true, 1, null);
                        return Unit.INSTANCE;
                    }
                };
                intAsyncFunctionComponent5 = Intrinsics.areEqual(Unit.class, Integer.TYPE) ? new IntAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16) : Intrinsics.areEqual(Unit.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16) : Intrinsics.areEqual(Unit.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16) : Intrinsics.areEqual(Unit.class, Float.TYPE) ? new FloatAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16) : Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16) : new UntypedAsyncFunctionComponent("reloadAsync", anyTypeArr18, function16);
            }
            viewDefinitionBuilder.getAsyncFunctions().put("reloadAsync", intAsyncFunctionComponent5);
            viewDefinitionBuilder.setOnViewDidUpdateProps(new Function1<View, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$OnViewDidUpdateProps$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ExpoImageViewWrapper.rerenderIfNeeded$expo_image_release$default((ExpoImageViewWrapper) it, false, false, 3, null);
                }
            });
            viewDefinitionBuilder.setOnViewDestroys(new Function1<View, Unit>() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$$inlined$OnViewDestroys$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    final ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) it;
                    final ExpoImageViewWrapper expoImageViewWrapper2 = expoImageViewWrapper;
                    if (!expoImageViewWrapper2.isAttachedToWindow()) {
                        expoImageViewWrapper.onViewDestroys();
                    } else {
                        expoImageViewWrapper2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: expo.modules.image.ExpoImageModule$definition$lambda$32$lambda$31$lambda$30$$inlined$doOnDetach$1
                            @Override // android.view.View.OnAttachStateChangeListener
                            public void onViewAttachedToWindow(View view) {
                            }

                            @Override // android.view.View.OnAttachStateChangeListener
                            public void onViewDetachedFromWindow(View view) {
                                expoImageViewWrapper2.removeOnAttachStateChangeListener(this);
                                expoImageViewWrapper.onViewDestroys();
                            }
                        });
                    }
                }
            });
            moduleDefinitionBuilder6.registerViewDefinition(viewDefinitionBuilder.build());
            return moduleDefinitionBuilder.buildModule();
        } finally {
            androidx.tracing.Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        if (r1 == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object definition$lambda$32$generatePlaceholder(expo.modules.image.ExpoImageModule r17, expo.modules.kotlin.types.Either<java.net.URL, expo.modules.image.Image> r18, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, java.lang.String> r19, kotlin.coroutines.Continuation<? super java.lang.String> r20) {
        /*
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$1
            if (r2 == 0) goto L18
            r2 = r1
            expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$1 r2 = (expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$1 r2 = new expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$1
            r2.<init>(r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L41
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.throwOnFailure(r1)
            return r1
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            java.lang.Object r0 = r2.L$0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L9c
        L41:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Class<expo.modules.image.Image> r1 = expo.modules.image.Image.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            boolean r1 = r0.isSecondType(r1)
            if (r1 == 0) goto L60
            java.lang.Class<expo.modules.image.Image> r1 = expo.modules.image.Image.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            java.lang.Object r0 = r0.getSecondType(r1)
            expo.modules.image.Image r0 = (expo.modules.image.Image) r0
            r1 = r0
            r0 = r19
            goto L9e
        L60:
            expo.modules.image.ImageLoadTask r1 = new expo.modules.image.ImageLoadTask
            expo.modules.kotlin.AppContext r4 = r17.getAppContext()
            expo.modules.image.records.SourceMap r7 = new expo.modules.image.records.SourceMap
            java.lang.Class<java.net.URL> r8 = java.net.URL.class
            kotlin.reflect.KClass r8 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r8)
            java.lang.Object r0 = r0.getFirstType(r8)
            java.net.URL r0 = (java.net.URL) r0
            java.lang.String r8 = r0.toString()
            r15 = 62
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r13, r14, r15, r16)
            expo.modules.image.records.ImageLoadOptions r8 = new expo.modules.image.records.ImageLoadOptions
            r12 = 7
            r11 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r1.<init>(r4, r7, r8)
            r0 = r19
            r2.L$0 = r0
            r2.label = r6
            java.lang.Object r1 = r1.load(r2)
            if (r1 != r3) goto L9c
            goto Lb6
        L9c:
            expo.modules.image.Image r1 = (expo.modules.image.Image) r1
        L9e:
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getDefault()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$2 r6 = new expo.modules.image.ExpoImageModule$definition$1$generatePlaceholder$2
            r7 = 0
            r6.<init>(r0, r1, r7)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r2.L$0 = r7
            r2.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r2)
            if (r0 != r3) goto Lb7
        Lb6:
            return r3
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule.definition$lambda$32$generatePlaceholder(expo.modules.image.ExpoImageModule, expo.modules.kotlin.types.Either, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void emitImageLoaded(String url, int width, int height) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!this.hasImageLoadedListener || width <= 0 || height <= 0 || url.length() == 0) {
            return;
        }
        sendEvent("imageLoaded", MapsKt.mapOf(TuplesKt.to("url", url), TuplesKt.to("width", Integer.valueOf(width)), TuplesKt.to("height", Integer.valueOf(height))));
    }
}
