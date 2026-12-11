package expo.modules.filesystem;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.tracing.Trace;
import com.facebook.share.internal.ShareConstants;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.DirectoryInfo;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.FileInfo;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.PathInfo;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.filesystem.WatchOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionBuilder;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SuspendFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.ConstantComponentBuilder;
import expo.modules.kotlin.objects.PropertyComponentBuilder;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.typedarray.TypedArray;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.JSTypeConverter;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeKt;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.lukmccall.pika.PTypeDescriptorRegistry;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: FileSystemModule.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0017R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/FileSystemModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "filesDirectory", "Ljava/io/File;", "getFilesDirectory", "()Ljava/io/File;", "cacheDirectory", "getCacheDirectory", "downloadStore", "Lexpo/modules/filesystem/DownloadTaskStore;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSystemModule extends Module {
    private final DownloadTaskStore downloadStore = new DownloadTaskStore();

    private final Context getContext() {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getFilesDirectory() {
        return getAppContext().getPersistentFilesDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDirectory() {
        return getAppContext().getCacheDirectory();
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        ReturnType returnType;
        String str;
        ReturnTypeProvider returnTypeProvider;
        Object m1873constructorimpl;
        Object m1873constructorimpl2;
        Object m1873constructorimpl3;
        Object m1873constructorimpl4;
        Object m1873constructorimpl5;
        Object m1873constructorimpl6;
        Object m1873constructorimpl7;
        Object m1873constructorimpl8;
        Object m1873constructorimpl9;
        AnyType anyType;
        Object m1873constructorimpl10;
        Object m1873constructorimpl11;
        Object m1873constructorimpl12;
        Object m1873constructorimpl13;
        Object m1873constructorimpl14;
        Object m1873constructorimpl15;
        Object m1873constructorimpl16;
        Object m1873constructorimpl17;
        Object m1873constructorimpl18;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent;
        Object m1873constructorimpl19;
        Object m1873constructorimpl20;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent2;
        Object m1873constructorimpl21;
        Object obj;
        Object m1873constructorimpl22;
        AsyncFunctionWithPromiseComponent intAsyncFunctionComponent3;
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
        Object m1873constructorimpl33;
        Object m1873constructorimpl34;
        Object m1873constructorimpl35;
        Object m1873constructorimpl36;
        Object m1873constructorimpl37;
        Object m1873constructorimpl38;
        Object m1873constructorimpl39;
        Object m1873constructorimpl40;
        Object m1873constructorimpl41;
        Object m1873constructorimpl42;
        AnyType anyType2;
        Object m1873constructorimpl43;
        Object m1873constructorimpl44;
        Object m1873constructorimpl45;
        Object m1873constructorimpl46;
        Object m1873constructorimpl47;
        Object m1873constructorimpl48;
        Object m1873constructorimpl49;
        Object m1873constructorimpl50;
        Object m1873constructorimpl51;
        AnyType anyType3;
        Object m1873constructorimpl52;
        Object m1873constructorimpl53;
        Object m1873constructorimpl54;
        Object m1873constructorimpl55;
        Object m1873constructorimpl56;
        Object m1873constructorimpl57;
        Object m1873constructorimpl58;
        Object m1873constructorimpl59;
        Object m1873constructorimpl60;
        Object m1873constructorimpl61;
        Object m1873constructorimpl62;
        Object m1873constructorimpl63;
        Object m1873constructorimpl64;
        Object m1873constructorimpl65;
        Object m1873constructorimpl66;
        Object m1873constructorimpl67;
        Object m1873constructorimpl68;
        Object m1873constructorimpl69;
        Object m1873constructorimpl70;
        Object m1873constructorimpl71;
        Object m1873constructorimpl72;
        Object m1873constructorimpl73;
        Object m1873constructorimpl74;
        Object m1873constructorimpl75;
        Object m1873constructorimpl76;
        Object m1873constructorimpl77;
        Object m1873constructorimpl78;
        AnyType anyType4;
        Object m1873constructorimpl79;
        Object m1873constructorimpl80;
        Object m1873constructorimpl81;
        Object m1873constructorimpl82;
        Object m1873constructorimpl83;
        Object m1873constructorimpl84;
        AnyType anyType5;
        Object m1873constructorimpl85;
        Object m1873constructorimpl86;
        Object m1873constructorimpl87;
        Object m1873constructorimpl88;
        Object m1873constructorimpl89;
        Object m1873constructorimpl90;
        Object m1873constructorimpl91;
        Object m1873constructorimpl92;
        Object m1873constructorimpl93;
        Object m1873constructorimpl94;
        Object m1873constructorimpl95;
        Object m1873constructorimpl96;
        AnyType anyType6;
        Object m1873constructorimpl97;
        Object m1873constructorimpl98;
        Object m1873constructorimpl99;
        Object m1873constructorimpl100;
        FileSystemModule fileSystemModule = this;
        Trace.beginSection("[ExpoModulesCore] " + (fileSystemModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(fileSystemModule);
            moduleDefinitionBuilder.Name("FileSystem");
            moduleDefinitionBuilder.Events("downloadProgress");
            ConstantComponentBuilder constantComponentBuilder = new ConstantComponentBuilder("documentDirectory");
            constantComponentBuilder.setGetter(new Function0<String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Constant$1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    File filesDirectory;
                    filesDirectory = FileSystemModule.this.getFilesDirectory();
                    return Uri.fromFile(filesDirectory) + "/";
                }
            });
            moduleDefinitionBuilder.getConstants().put("documentDirectory", constantComponentBuilder);
            ConstantComponentBuilder constantComponentBuilder2 = new ConstantComponentBuilder("cacheDirectory");
            constantComponentBuilder2.setGetter(new Function0<String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Constant$2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    File cacheDirectory;
                    cacheDirectory = FileSystemModule.this.getCacheDirectory();
                    return Uri.fromFile(cacheDirectory) + "/";
                }
            });
            moduleDefinitionBuilder.getConstants().put("cacheDirectory", constantComponentBuilder2);
            ConstantComponentBuilder constantComponentBuilder3 = new ConstantComponentBuilder("bundleDirectory");
            constantComponentBuilder3.setGetter(new Function0<String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Constant$3
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "asset://";
                }
            });
            moduleDefinitionBuilder.getConstants().put("bundleDirectory", constantComponentBuilder3);
            ModuleDefinitionBuilder moduleDefinitionBuilder2 = moduleDefinitionBuilder;
            PropertyComponentBuilder propertyComponentBuilder = new PropertyComponentBuilder("totalDiskSpace");
            AnyType[] anyTypeArr = new AnyType[0];
            ReturnTypeProvider returnTypeProvider2 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType2 = returnTypeProvider2.getTypes().get(Long.class);
            if (returnType2 != null) {
                str = "create";
                returnType = returnType2;
            } else {
                JSTypeConverter<?> directConverter = ReturnTypeKt.getDirectConverter(Long.class);
                if (directConverter == null) {
                    directConverter = ReturnTypeKt.getIndirectConverter(Long.class, null);
                }
                returnType = new ReturnType(directConverter);
                str = "create";
                returnTypeProvider2.getTypes().put(Long.class, returnType);
            }
            propertyComponentBuilder.setGetter(new SyncFunctionComponent("get", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    File filesDirectory;
                    Intrinsics.checkNotNullParameter(it, "it");
                    filesDirectory = FileSystemModule.this.getFilesDirectory();
                    return Long.valueOf(filesDirectory.getTotalSpace());
                }
            }));
            moduleDefinitionBuilder2.getProperties().put("totalDiskSpace", propertyComponentBuilder);
            ModuleDefinitionBuilder moduleDefinitionBuilder3 = moduleDefinitionBuilder;
            PropertyComponentBuilder propertyComponentBuilder2 = new PropertyComponentBuilder("availableDiskSpace");
            AnyType[] anyTypeArr2 = new AnyType[0];
            ReturnTypeProvider returnTypeProvider3 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType3 = returnTypeProvider3.getTypes().get(Long.class);
            if (returnType3 == null) {
                JSTypeConverter<?> directConverter2 = ReturnTypeKt.getDirectConverter(Long.class);
                if (directConverter2 == null) {
                    returnTypeProvider = returnTypeProvider3;
                    directConverter2 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                } else {
                    returnTypeProvider = returnTypeProvider3;
                }
                ReturnType returnType4 = new ReturnType(directConverter2);
                returnTypeProvider.getTypes().put(Long.class, returnType4);
                returnType3 = returnType4;
            }
            propertyComponentBuilder2.setGetter(new SyncFunctionComponent("get", anyTypeArr2, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    File filesDirectory;
                    Intrinsics.checkNotNullParameter(it, "it");
                    filesDirectory = FileSystemModule.this.getFilesDirectory();
                    return Long.valueOf(filesDirectory.getFreeSpace());
                }
            }));
            moduleDefinitionBuilder3.getProperties().put("availableDiskSpace", propertyComponentBuilder2);
            AsyncFunctionBuilder AsyncFunction = moduleDefinitionBuilder.AsyncFunction("downloadFileAsync");
            String name = AsyncFunction.getName();
            TypeConverterProvider converters = AsyncFunction.getConverters();
            AnyType[] anyTypeArr3 = new AnyType[4];
            AnyType anyType7 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URI.class), false));
            if (anyType7 == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m1873constructorimpl = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$1
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(URI.class);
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
                    typeDescriptor = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
                }
                anyType7 = new AnyType(typeDescriptor, converters);
            }
            anyTypeArr3[0] = anyType7;
            AnyType anyType8 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
            if (anyType8 == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    m1873constructorimpl2 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(FileSystemPath.class);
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
                    typeDescriptor2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                }
                anyType8 = new AnyType(typeDescriptor2, converters);
            }
            anyTypeArr3[1] = anyType8;
            AnyType anyType9 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DownloadOptions.class), true));
            if (anyType9 == null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    m1873constructorimpl3 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(DownloadOptions.class, true, DownloadOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$3
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(DownloadOptions.class);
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
                    typeDescriptor3 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(DownloadOptions.class));
                }
                anyType9 = new AnyType(typeDescriptor3, converters);
            }
            anyTypeArr3[2] = anyType9;
            AnyType anyType10 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType10 == null) {
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    m1873constructorimpl4 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$4
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(String.class);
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
                    typeDescriptor4 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                }
                anyType10 = new AnyType(typeDescriptor4, converters);
            }
            anyTypeArr3[3] = anyType10;
            AsyncFunction.setAsyncFunctionComponent(new SuspendFunctionComponent(name, anyTypeArr3, new FileSystemModule$definition$lambda$79$$inlined$Coroutine$5(null, this)));
            ModuleDefinitionBuilder moduleDefinitionBuilder4 = moduleDefinitionBuilder;
            TypeConverterProvider converters2 = moduleDefinitionBuilder4.getConverters();
            AnyType[] anyTypeArr4 = new AnyType[1];
            AnyType anyType11 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType11 == null) {
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    m1873constructorimpl5 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Function$1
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
                anyType11 = new AnyType(typeDescriptor5, converters2);
            }
            anyTypeArr4[0] = anyType11;
            ReturnTypeProvider returnTypeProvider4 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType5 = returnTypeProvider4.getTypes().get(Unit.class);
            if (returnType5 == null) {
                JSTypeConverter<?> directConverter3 = ReturnTypeKt.getDirectConverter(Unit.class);
                if (directConverter3 == null) {
                    directConverter3 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                }
                ReturnType returnType6 = new ReturnType(directConverter3);
                returnTypeProvider4.getTypes().put(Unit.class, returnType6);
                returnType5 = returnType6;
            }
            moduleDefinitionBuilder4.getSyncFunctions().put("cancelDownloadAsync", new SyncFunctionComponent("cancelDownloadAsync", anyTypeArr4, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    DownloadTaskStore downloadTaskStore;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    String str2 = (String) objArr[0];
                    downloadTaskStore = FileSystemModule.this.downloadStore;
                    downloadTaskStore.cancel(str2);
                    return Unit.INSTANCE;
                }
            }));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            moduleDefinitionBuilder.RegisterActivityContracts(new FileSystemModule$definition$1$8(objectRef, this, null));
            AsyncFunctionBuilder AsyncFunction2 = moduleDefinitionBuilder.AsyncFunction("pickDirectoryAsync");
            String name2 = AsyncFunction2.getName();
            TypeConverterProvider converters3 = AsyncFunction2.getConverters();
            AnyType[] anyTypeArr5 = new AnyType[1];
            AnyType anyType12 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Uri.class), true));
            if (anyType12 == null) {
                try {
                    Result.Companion companion11 = Result.INSTANCE;
                    m1873constructorimpl6 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, true, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$6
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(Uri.class);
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
                    typeDescriptor6 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(Uri.class));
                }
                anyType12 = new AnyType(typeDescriptor6, converters3);
            }
            anyTypeArr5[0] = anyType12;
            AsyncFunction2.setAsyncFunctionComponent(new SuspendFunctionComponent(name2, anyTypeArr5, new FileSystemModule$definition$lambda$79$$inlined$Coroutine$7(null, objectRef)));
            AsyncFunctionBuilder AsyncFunction3 = moduleDefinitionBuilder.AsyncFunction("pickFileAsync");
            String name3 = AsyncFunction3.getName();
            TypeConverterProvider converters4 = AsyncFunction3.getConverters();
            AnyType[] anyTypeArr6 = new AnyType[1];
            AnyType anyType13 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(PickFileOptions.class), true));
            if (anyType13 == null) {
                try {
                    Result.Companion companion13 = Result.INSTANCE;
                    m1873constructorimpl7 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(PickFileOptions.class, true, PickFileOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Coroutine$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(PickFileOptions.class);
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
                    typeDescriptor7 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(PickFileOptions.class));
                }
                anyType13 = new AnyType(typeDescriptor7, converters4);
            }
            anyTypeArr6[0] = anyType13;
            AsyncFunction3.setAsyncFunctionComponent(new SuspendFunctionComponent(name3, anyTypeArr6, new FileSystemModule$definition$lambda$79$$inlined$Coroutine$9(null, objectRef)));
            ModuleDefinitionBuilder moduleDefinitionBuilder5 = moduleDefinitionBuilder;
            TypeConverterProvider converters5 = moduleDefinitionBuilder5.getConverters();
            AnyType[] anyTypeArr7 = new AnyType[1];
            AnyType anyType14 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URI.class), false));
            if (anyType14 == null) {
                try {
                    Result.Companion companion15 = Result.INSTANCE;
                    m1873constructorimpl8 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Function$3
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(URI.class);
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
                    typeDescriptor8 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
                }
                anyType14 = new AnyType(typeDescriptor8, converters5);
            }
            anyTypeArr7[0] = anyType14;
            ReturnTypeProvider returnTypeProvider5 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType7 = returnTypeProvider5.getTypes().get(PathInfo.class);
            if (returnType7 == null) {
                JSTypeConverter<?> directConverter4 = ReturnTypeKt.getDirectConverter(PathInfo.class);
                if (directConverter4 == null) {
                    directConverter4 = ReturnTypeKt.getIndirectConverter(PathInfo.class, PathInfo.__Pika.__pika$IntrospectionData);
                }
                ReturnType returnType8 = new ReturnType(directConverter4);
                returnTypeProvider5.getTypes().put(PathInfo.class, returnType8);
                returnType7 = returnType8;
            }
            moduleDefinitionBuilder5.getSyncFunctions().put("info", new SyncFunctionComponent("info", anyTypeArr7, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Function$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    File file = new File((URI) objArr[0]);
                    FilePermissionService filePermission = FileSystemModule.this.getAppContext().getFilePermission();
                    Context reactContext = FileSystemModule.this.getAppContext().getReactContext();
                    if (reactContext == null) {
                        throw new Exceptions.ReactContextLost();
                    }
                    String path = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    if (filePermission.getPathPermissions(reactContext, path).contains(FilePermissionService.Permission.READ) && file.exists()) {
                        return new PathInfo(file.exists(), Boolean.valueOf(file.isDirectory()));
                    }
                    return new PathInfo(false, null);
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder6 = moduleDefinitionBuilder;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FileSystemFile.class);
            Module module = moduleDefinitionBuilder6.getModule();
            try {
                if (module == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                AppContext appContext = module.getAppContext();
                String simpleName = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                AnyType anyType15 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType15 != null) {
                    anyType = anyType15;
                } else {
                    try {
                        Result.Companion companion17 = Result.INSTANCE;
                        m1873constructorimpl9 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor9 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType = new AnyType(typeDescriptor9, null);
                }
                ClassComponentBuilder classComponentBuilder = new ClassComponentBuilder(appContext, simpleName, orCreateKotlinClass, anyType, moduleDefinitionBuilder6.getConverters());
                TypeConverterProvider converters6 = classComponentBuilder.getConverters();
                AnyType[] anyTypeArr8 = new AnyType[1];
                AnyType anyType16 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Uri.class), false));
                if (anyType16 == null) {
                    try {
                        Result.Companion companion19 = Result.INSTANCE;
                        m1873constructorimpl10 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Constructor$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(Uri.class);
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
                        typeDescriptor10 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uri.class));
                    }
                    anyType16 = new AnyType(typeDescriptor10, converters6);
                }
                anyTypeArr8[0] = anyType16;
                ReturnTypeProvider returnTypeProvider6 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType9 = returnTypeProvider6.getTypes().get(Object.class);
                if (returnType9 == null) {
                    JSTypeConverter<?> directConverter5 = ReturnTypeKt.getDirectConverter(Object.class);
                    if (directConverter5 == null) {
                        directConverter5 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                    }
                    ReturnType returnType10 = new ReturnType(directConverter5);
                    returnTypeProvider6.getTypes().put(Object.class, returnType10);
                    returnType9 = returnType10;
                }
                classComponentBuilder.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr8, returnType9, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Constructor$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return new FileSystemFile((Uri) objArr[0]);
                    }
                }));
                ClassComponentBuilder classComponentBuilder2 = classComponentBuilder;
                TypeConverterProvider converters7 = classComponentBuilder2.getConverters();
                AnyType[] anyTypeArr9 = new AnyType[1];
                AnyType anyType17 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType17 == null) {
                    try {
                        Result.Companion companion21 = Result.INSTANCE;
                        m1873constructorimpl11 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor11 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType17 = new AnyType(typeDescriptor11, converters7);
                }
                anyTypeArr9[0] = anyType17;
                ReturnTypeProvider returnTypeProvider7 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType11 = returnTypeProvider7.getTypes().get(Unit.class);
                if (returnType11 == null) {
                    JSTypeConverter<?> directConverter6 = ReturnTypeKt.getDirectConverter(Unit.class);
                    if (directConverter6 == null) {
                        directConverter6 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                    }
                    ReturnType returnType12 = new ReturnType(directConverter6);
                    returnTypeProvider7.getTypes().put(Unit.class, returnType12);
                    returnType11 = returnType12;
                }
                classComponentBuilder2.getSyncFunctions().put("delete", new SyncFunctionComponent("delete", anyTypeArr9, returnType11, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((FileSystemFile) objArr[0]).delete();
                        return Unit.INSTANCE;
                    }
                }));
                ClassComponentBuilder classComponentBuilder3 = classComponentBuilder;
                TypeConverterProvider converters8 = classComponentBuilder3.getConverters();
                AnyType[] anyTypeArr10 = new AnyType[1];
                AnyType anyType18 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType18 == null) {
                    try {
                        Result.Companion companion23 = Result.INSTANCE;
                        m1873constructorimpl12 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$3
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor12 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType18 = new AnyType(typeDescriptor12, converters8);
                }
                anyTypeArr10[0] = anyType18;
                ReturnTypeProvider returnTypeProvider8 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType13 = returnTypeProvider8.getTypes().get(Unit.class);
                if (returnType13 == null) {
                    JSTypeConverter<?> directConverter7 = ReturnTypeKt.getDirectConverter(Unit.class);
                    if (directConverter7 == null) {
                        directConverter7 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                    }
                    ReturnType returnType14 = new ReturnType(directConverter7);
                    returnTypeProvider8.getTypes().put(Unit.class, returnType14);
                    returnType13 = returnType14;
                }
                classComponentBuilder3.getSyncFunctions().put("validatePath", new SyncFunctionComponent("validatePath", anyTypeArr10, returnType13, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((FileSystemFile) objArr[0]).validatePath();
                        return Unit.INSTANCE;
                    }
                }));
                ClassComponentBuilder classComponentBuilder4 = classComponentBuilder;
                TypeConverterProvider converters9 = classComponentBuilder4.getConverters();
                AnyType[] anyTypeArr11 = new AnyType[2];
                AnyType anyType19 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType19 == null) {
                    try {
                        Result.Companion companion25 = Result.INSTANCE;
                        m1873constructorimpl13 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$5
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor13 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType19 = new AnyType(typeDescriptor13, converters9);
                }
                anyTypeArr11[0] = anyType19;
                AnyType anyType20 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(CreateOptions.class), true));
                if (anyType20 == null) {
                    try {
                        Result.Companion companion27 = Result.INSTANCE;
                        m1873constructorimpl14 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(CreateOptions.class, true, CreateOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$6
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.nullableTypeOf(CreateOptions.class);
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
                        typeDescriptor14 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(CreateOptions.class));
                    }
                    anyType20 = new AnyType(typeDescriptor14, converters9);
                }
                anyTypeArr11[1] = anyType20;
                ReturnTypeProvider returnTypeProvider9 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType15 = returnTypeProvider9.getTypes().get(Unit.class);
                if (returnType15 == null) {
                    JSTypeConverter<?> directConverter8 = ReturnTypeKt.getDirectConverter(Unit.class);
                    if (directConverter8 == null) {
                        directConverter8 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                    }
                    ReturnType returnType16 = new ReturnType(directConverter8);
                    returnTypeProvider9.getTypes().put(Unit.class, returnType16);
                    returnType15 = returnType16;
                }
                String str2 = str;
                classComponentBuilder4.getSyncFunctions().put(str2, new SyncFunctionComponent(str2, anyTypeArr11, returnType15, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Object obj2 = objArr[0];
                        CreateOptions createOptions = (CreateOptions) objArr[1];
                        FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                        if (createOptions == null) {
                            createOptions = new CreateOptions(false, false, false, 7, null);
                        }
                        fileSystemFile.create(createOptions);
                        return Unit.INSTANCE;
                    }
                }));
                ClassComponentBuilder classComponentBuilder5 = classComponentBuilder;
                TypeConverterProvider converters10 = classComponentBuilder5.getConverters();
                AnyType[] anyTypeArr12 = new AnyType[3];
                AnyType anyType21 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType21 == null) {
                    try {
                        Result.Companion companion29 = Result.INSTANCE;
                        m1873constructorimpl15 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$8
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor15 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType21 = new AnyType(typeDescriptor15, converters10);
                }
                anyTypeArr12[0] = anyType21;
                AnyType anyType22 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Either.class), false));
                if (anyType22 == null) {
                    try {
                        Result.Companion companion31 = Result.INSTANCE;
                        m1873constructorimpl16 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateParameterized(Either.class, false, Arrays.asList(PTypeDescriptorRegistry.STRING, PTypeDescriptorRegistry.getOrCreateConcrete(TypedArray.class, false, null)), null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$9
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(TypedArray.class)));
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
                        typeDescriptor16 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Either.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(TypedArray.class))));
                    }
                    anyType22 = new AnyType(typeDescriptor16, converters10);
                }
                anyTypeArr12[1] = anyType22;
                AnyType anyType23 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(WriteOptions.class), true));
                if (anyType23 == null) {
                    try {
                        Result.Companion companion33 = Result.INSTANCE;
                        m1873constructorimpl17 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(WriteOptions.class, true, WriteOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$10
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.nullableTypeOf(WriteOptions.class);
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
                        typeDescriptor17 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(WriteOptions.class));
                    }
                    anyType23 = new AnyType(typeDescriptor17, converters10);
                }
                anyTypeArr12[2] = anyType23;
                ReturnTypeProvider returnTypeProvider10 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType17 = returnTypeProvider10.getTypes().get(Unit.class);
                if (returnType17 == null) {
                    JSTypeConverter<?> directConverter9 = ReturnTypeKt.getDirectConverter(Unit.class);
                    if (directConverter9 == null) {
                        directConverter9 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                    }
                    ReturnType returnType18 = new ReturnType(directConverter9);
                    returnTypeProvider10.getTypes().put(Unit.class, returnType18);
                    returnType17 = returnType18;
                }
                classComponentBuilder5.getSyncFunctions().put("write", new SyncFunctionComponent("write", anyTypeArr12, returnType17, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        WriteOptions writeOptions = (WriteOptions) objArr[2];
                        Either either = (Either) obj3;
                        FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                        boolean append = writeOptions != null ? writeOptions.getAppend() : false;
                        if (either.isFirstType(Reflection.getOrCreateKotlinClass(String.class))) {
                            String str3 = (String) either.getFirstType(Reflection.getOrCreateKotlinClass(String.class));
                            if ((writeOptions != null ? writeOptions.getEncoding() : null) == EncodingType.BASE64) {
                                byte[] decode = Base64.decode(str3, 0);
                                Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
                                fileSystemFile.write(decode, append);
                            } else {
                                fileSystemFile.write(str3, append);
                            }
                        }
                        if (either.isSecondType(Reflection.getOrCreateKotlinClass(TypedArray.class))) {
                            fileSystemFile.write((TypedArray) either.getSecondType(Reflection.getOrCreateKotlinClass(TypedArray.class)), append);
                        }
                        return Unit.INSTANCE;
                    }
                }));
                ClassComponentBuilder classComponentBuilder6 = classComponentBuilder;
                if (Intrinsics.areEqual(FileSystemFile.class, Promise.class)) {
                    intAsyncFunctionComponent = new AsyncFunctionWithPromiseComponent("text", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            ((FileSystemFile) promise).text();
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    TypeConverterProvider converters11 = classComponentBuilder6.getConverters();
                    AnyType[] anyTypeArr13 = new AnyType[1];
                    AnyType anyType24 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType24 == null) {
                        try {
                            Result.Companion companion35 = Result.INSTANCE;
                            m1873constructorimpl18 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor18 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType24 = new AnyType(typeDescriptor18, converters11);
                    }
                    anyTypeArr13[0] = anyType24;
                    Function1<Object[], String> function1 = new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$3
                        @Override // kotlin.jvm.functions.Function1
                        public final String invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFile) objArr[0]).text();
                        }
                    };
                    intAsyncFunctionComponent = Intrinsics.areEqual(String.class, Integer.TYPE) ? new IntAsyncFunctionComponent("text", anyTypeArr13, function1) : Intrinsics.areEqual(String.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("text", anyTypeArr13, function1) : Intrinsics.areEqual(String.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("text", anyTypeArr13, function1) : Intrinsics.areEqual(String.class, Float.TYPE) ? new FloatAsyncFunctionComponent("text", anyTypeArr13, function1) : Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("text", anyTypeArr13, function1) : new UntypedAsyncFunctionComponent("text", anyTypeArr13, function1);
                }
                classComponentBuilder6.getAsyncFunctions().put("text", intAsyncFunctionComponent);
                ClassComponentBuilder classComponentBuilder7 = classComponentBuilder;
                TypeConverterProvider converters12 = classComponentBuilder7.getConverters();
                AnyType[] anyTypeArr14 = new AnyType[1];
                AnyType anyType25 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType25 == null) {
                    try {
                        Result.Companion companion37 = Result.INSTANCE;
                        m1873constructorimpl19 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$12
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor19 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType25 = new AnyType(typeDescriptor19, converters12);
                }
                anyTypeArr14[0] = anyType25;
                ReturnTypeProvider returnTypeProvider11 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType19 = returnTypeProvider11.getTypes().get(String.class);
                if (returnType19 == null) {
                    JSTypeConverter<?> directConverter10 = ReturnTypeKt.getDirectConverter(String.class);
                    if (directConverter10 == null) {
                        directConverter10 = ReturnTypeKt.getIndirectConverter(String.class, null);
                    }
                    ReturnType returnType20 = new ReturnType(directConverter10);
                    returnTypeProvider11.getTypes().put(String.class, returnType20);
                    returnType19 = returnType20;
                }
                classComponentBuilder7.getSyncFunctions().put("textSync", new SyncFunctionComponent("textSync", anyTypeArr14, returnType19, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return ((FileSystemFile) objArr[0]).text();
                    }
                }));
                ClassComponentBuilder classComponentBuilder8 = classComponentBuilder;
                if (Intrinsics.areEqual(FileSystemFile.class, Promise.class)) {
                    intAsyncFunctionComponent2 = new AsyncFunctionWithPromiseComponent("base64", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$4
                        /* JADX WARN: Multi-variable type inference failed */
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            ((FileSystemFile) promise).base64();
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    TypeConverterProvider converters13 = classComponentBuilder8.getConverters();
                    AnyType[] anyTypeArr15 = new AnyType[1];
                    AnyType anyType26 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType26 == null) {
                        try {
                            Result.Companion companion39 = Result.INSTANCE;
                            m1873constructorimpl20 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor20 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType26 = new AnyType(typeDescriptor20, converters13);
                    }
                    anyTypeArr15[0] = anyType26;
                    Function1<Object[], String> function12 = new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$6
                        @Override // kotlin.jvm.functions.Function1
                        public final String invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFile) objArr[0]).base64();
                        }
                    };
                    intAsyncFunctionComponent2 = Intrinsics.areEqual(String.class, Integer.TYPE) ? new IntAsyncFunctionComponent("base64", anyTypeArr15, function12) : Intrinsics.areEqual(String.class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("base64", anyTypeArr15, function12) : Intrinsics.areEqual(String.class, Double.TYPE) ? new DoubleAsyncFunctionComponent("base64", anyTypeArr15, function12) : Intrinsics.areEqual(String.class, Float.TYPE) ? new FloatAsyncFunctionComponent("base64", anyTypeArr15, function12) : Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("base64", anyTypeArr15, function12) : new UntypedAsyncFunctionComponent("base64", anyTypeArr15, function12);
                }
                classComponentBuilder8.getAsyncFunctions().put("base64", intAsyncFunctionComponent2);
                ClassComponentBuilder classComponentBuilder9 = classComponentBuilder;
                TypeConverterProvider converters14 = classComponentBuilder9.getConverters();
                AnyType[] anyTypeArr16 = new AnyType[1];
                AnyType anyType27 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType27 == null) {
                    try {
                        Result.Companion companion41 = Result.INSTANCE;
                        m1873constructorimpl21 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$14
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor21 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType27 = new AnyType(typeDescriptor21, converters14);
                }
                anyTypeArr16[0] = anyType27;
                ReturnTypeProvider returnTypeProvider12 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType21 = returnTypeProvider12.getTypes().get(String.class);
                if (returnType21 == null) {
                    JSTypeConverter<?> directConverter11 = ReturnTypeKt.getDirectConverter(String.class);
                    if (directConverter11 == null) {
                        directConverter11 = ReturnTypeKt.getIndirectConverter(String.class, null);
                    }
                    ReturnType returnType22 = new ReturnType(directConverter11);
                    returnTypeProvider12.getTypes().put(String.class, returnType22);
                    returnType21 = returnType22;
                }
                classComponentBuilder9.getSyncFunctions().put("base64Sync", new SyncFunctionComponent("base64Sync", anyTypeArr16, returnType21, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return ((FileSystemFile) objArr[0]).base64();
                    }
                }));
                ClassComponentBuilder classComponentBuilder10 = classComponentBuilder;
                if (Intrinsics.areEqual(FileSystemFile.class, Promise.class)) {
                    intAsyncFunctionComponent3 = new AsyncFunctionWithPromiseComponent("bytes", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$7
                        /* JADX WARN: Multi-variable type inference failed */
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            ((FileSystemFile) promise).bytes();
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    });
                    obj = "Required value was null.";
                } else {
                    TypeConverterProvider converters15 = classComponentBuilder10.getConverters();
                    AnyType[] anyTypeArr17 = new AnyType[1];
                    obj = "Required value was null.";
                    AnyType anyType28 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType28 == null) {
                        try {
                            Result.Companion companion43 = Result.INSTANCE;
                            m1873constructorimpl22 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$8
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor22 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType28 = new AnyType(typeDescriptor22, converters15);
                    }
                    anyTypeArr17[0] = anyType28;
                    Function1<Object[], byte[]> function13 = new Function1<Object[], byte[]>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$AsyncFunction$9
                        @Override // kotlin.jvm.functions.Function1
                        public final byte[] invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFile) objArr[0]).bytes();
                        }
                    };
                    intAsyncFunctionComponent3 = Intrinsics.areEqual(byte[].class, Integer.TYPE) ? new IntAsyncFunctionComponent("bytes", anyTypeArr17, function13) : Intrinsics.areEqual(byte[].class, Boolean.TYPE) ? new BoolAsyncFunctionComponent("bytes", anyTypeArr17, function13) : Intrinsics.areEqual(byte[].class, Double.TYPE) ? new DoubleAsyncFunctionComponent("bytes", anyTypeArr17, function13) : Intrinsics.areEqual(byte[].class, Float.TYPE) ? new FloatAsyncFunctionComponent("bytes", anyTypeArr17, function13) : Intrinsics.areEqual(byte[].class, String.class) ? new StringAsyncFunctionComponent("bytes", anyTypeArr17, function13) : new UntypedAsyncFunctionComponent("bytes", anyTypeArr17, function13);
                }
                classComponentBuilder10.getAsyncFunctions().put("bytes", intAsyncFunctionComponent3);
                ClassComponentBuilder classComponentBuilder11 = classComponentBuilder;
                TypeConverterProvider converters16 = classComponentBuilder11.getConverters();
                AnyType[] anyTypeArr18 = new AnyType[1];
                AnyType anyType29 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType29 == null) {
                    try {
                        Result.Companion companion45 = Result.INSTANCE;
                        m1873constructorimpl23 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$16
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor23 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType29 = new AnyType(typeDescriptor23, converters16);
                }
                anyTypeArr18[0] = anyType29;
                ReturnTypeProvider returnTypeProvider13 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType23 = returnTypeProvider13.getTypes().get(byte[].class);
                if (returnType23 == null) {
                    JSTypeConverter<?> directConverter12 = ReturnTypeKt.getDirectConverter(byte[].class);
                    if (directConverter12 == null) {
                        directConverter12 = ReturnTypeKt.getIndirectConverter(byte[].class, null);
                    }
                    ReturnType returnType24 = new ReturnType(directConverter12);
                    returnTypeProvider13.getTypes().put(byte[].class, returnType24);
                    returnType23 = returnType24;
                }
                classComponentBuilder11.getSyncFunctions().put("bytesSync", new SyncFunctionComponent("bytesSync", anyTypeArr18, returnType23, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return ((FileSystemFile) objArr[0]).bytes();
                    }
                }));
                ClassComponentBuilder classComponentBuilder12 = classComponentBuilder;
                TypeConverterProvider converters17 = classComponentBuilder12.getConverters();
                AnyType[] anyTypeArr19 = new AnyType[2];
                AnyType anyType30 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                if (anyType30 == null) {
                    try {
                        Result.Companion companion47 = Result.INSTANCE;
                        m1873constructorimpl24 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$18
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(FileSystemFile.class);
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
                        typeDescriptor24 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                    }
                    anyType30 = new AnyType(typeDescriptor24, converters17);
                }
                anyTypeArr19[0] = anyType30;
                AnyType anyType31 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(InfoOptions.class), true));
                if (anyType31 == null) {
                    try {
                        Result.Companion companion49 = Result.INSTANCE;
                        m1873constructorimpl25 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(InfoOptions.class, true, InfoOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$19
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.nullableTypeOf(InfoOptions.class);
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
                        typeDescriptor25 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(InfoOptions.class));
                    }
                    anyType31 = new AnyType(typeDescriptor25, converters17);
                }
                anyTypeArr19[1] = anyType31;
                ReturnTypeProvider returnTypeProvider14 = ReturnTypeProvider.INSTANCE;
                ReturnType returnType25 = returnTypeProvider14.getTypes().get(FileInfo.class);
                if (returnType25 == null) {
                    JSTypeConverter<?> directConverter13 = ReturnTypeKt.getDirectConverter(FileInfo.class);
                    if (directConverter13 == null) {
                        directConverter13 = ReturnTypeKt.getIndirectConverter(FileInfo.class, FileInfo.__Pika.__pika$IntrospectionData);
                    }
                    ReturnType returnType26 = new ReturnType(directConverter13);
                    returnTypeProvider14.getTypes().put(FileInfo.class, returnType26);
                    returnType25 = returnType26;
                }
                classComponentBuilder12.getSyncFunctions().put("info", new SyncFunctionComponent("info", anyTypeArr19, returnType25, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return ((FileSystemFile) objArr[0]).info((InfoOptions) objArr[1]);
                    }
                }));
                PropertyComponentBuilderWithThis propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "exists");
                AnyType[] anyTypeArr20 = new AnyType[1];
                try {
                    anyTypeArr20[0] = new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, null);
                    ReturnTypeProvider returnTypeProvider15 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType27 = returnTypeProvider15.getTypes().get(Boolean.class);
                    if (returnType27 == null) {
                        JSTypeConverter<?> directConverter14 = ReturnTypeKt.getDirectConverter(Boolean.class);
                        if (directConverter14 == null) {
                            directConverter14 = ReturnTypeKt.getIndirectConverter(Boolean.class, null);
                        }
                        ReturnType returnType28 = new ReturnType(directConverter14);
                        returnTypeProvider15.getTypes().put(Boolean.class, returnType28);
                        returnType27 = returnType28;
                    }
                    SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr20, returnType27, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(((FileSystemFile) it[0]).getExists());
                        }
                    });
                    syncFunctionComponent.setOwnerType(propertyComponentBuilderWithThis.getThisType());
                    syncFunctionComponent.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis.setGetter(syncFunctionComponent);
                    classComponentBuilder.getProperties().put("exists", propertyComponentBuilderWithThis);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis2 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "modificationTime");
                    AnyType[] anyTypeArr21 = {new AnyType(propertyComponentBuilderWithThis2.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider16 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType29 = returnTypeProvider16.getTypes().get(Long.class);
                    if (returnType29 == null) {
                        JSTypeConverter<?> directConverter15 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter15 == null) {
                            directConverter15 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType30 = new ReturnType(directConverter15);
                        returnTypeProvider16.getTypes().put(Long.class, returnType30);
                        returnType29 = returnType30;
                    }
                    SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent("get", anyTypeArr21, returnType29, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).getModificationTime();
                        }
                    });
                    syncFunctionComponent2.setOwnerType(propertyComponentBuilderWithThis2.getThisType());
                    syncFunctionComponent2.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis2.setGetter(syncFunctionComponent2);
                    classComponentBuilder.getProperties().put("modificationTime", propertyComponentBuilderWithThis2);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis3 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "lastModified");
                    AnyType[] anyTypeArr22 = {new AnyType(propertyComponentBuilderWithThis3.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider17 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType31 = returnTypeProvider17.getTypes().get(Long.class);
                    if (returnType31 == null) {
                        JSTypeConverter<?> directConverter16 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter16 == null) {
                            directConverter16 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType32 = new ReturnType(directConverter16);
                        returnTypeProvider17.getTypes().put(Long.class, returnType32);
                        returnType31 = returnType32;
                    }
                    SyncFunctionComponent syncFunctionComponent3 = new SyncFunctionComponent("get", anyTypeArr22, returnType31, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).getModificationTime();
                        }
                    });
                    syncFunctionComponent3.setOwnerType(propertyComponentBuilderWithThis3.getThisType());
                    syncFunctionComponent3.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis3.setGetter(syncFunctionComponent3);
                    classComponentBuilder.getProperties().put("lastModified", propertyComponentBuilderWithThis3);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis4 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "creationTime");
                    AnyType[] anyTypeArr23 = {new AnyType(propertyComponentBuilderWithThis4.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider18 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType33 = returnTypeProvider18.getTypes().get(Long.class);
                    if (returnType33 == null) {
                        JSTypeConverter<?> directConverter17 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter17 == null) {
                            directConverter17 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType34 = new ReturnType(directConverter17);
                        returnTypeProvider18.getTypes().put(Long.class, returnType34);
                        returnType33 = returnType34;
                    }
                    SyncFunctionComponent syncFunctionComponent4 = new SyncFunctionComponent("get", anyTypeArr23, returnType33, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).getCreationTime();
                        }
                    });
                    syncFunctionComponent4.setOwnerType(propertyComponentBuilderWithThis4.getThisType());
                    syncFunctionComponent4.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis4.setGetter(syncFunctionComponent4);
                    classComponentBuilder.getProperties().put("creationTime", propertyComponentBuilderWithThis4);
                    AsyncFunctionBuilder AsyncFunction4 = classComponentBuilder.AsyncFunction("copy");
                    String name4 = AsyncFunction4.getName();
                    TypeConverterProvider converters18 = AsyncFunction4.getConverters();
                    AnyType[] anyTypeArr24 = new AnyType[3];
                    AnyType anyType32 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType32 == null) {
                        try {
                            Result.Companion companion51 = Result.INSTANCE;
                            m1873constructorimpl26 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor26 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType32 = new AnyType(typeDescriptor26, converters18);
                    }
                    anyTypeArr24[0] = anyType32;
                    AnyType anyType33 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType33 == null) {
                        try {
                            Result.Companion companion53 = Result.INSTANCE;
                            m1873constructorimpl27 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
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
                            typeDescriptor27 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType33 = new AnyType(typeDescriptor27, converters18);
                    }
                    anyTypeArr24[1] = anyType33;
                    AnyType anyType34 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType34 == null) {
                        try {
                            Result.Companion companion55 = Result.INSTANCE;
                            m1873constructorimpl28 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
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
                            typeDescriptor28 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType34 = new AnyType(typeDescriptor28, converters18);
                    }
                    anyTypeArr24[2] = anyType34;
                    AsyncFunction4.setAsyncFunctionComponent(new SuspendFunctionComponent(name4, anyTypeArr24, new FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$4(null)));
                    ClassComponentBuilder classComponentBuilder13 = classComponentBuilder;
                    TypeConverterProvider converters19 = classComponentBuilder13.getConverters();
                    AnyType[] anyTypeArr25 = new AnyType[3];
                    AnyType anyType35 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType35 == null) {
                        try {
                            Result.Companion companion57 = Result.INSTANCE;
                            m1873constructorimpl29 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$21
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor29 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType35 = new AnyType(typeDescriptor29, converters19);
                    }
                    anyTypeArr25[0] = anyType35;
                    AnyType anyType36 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType36 == null) {
                        try {
                            Result.Companion companion59 = Result.INSTANCE;
                            m1873constructorimpl30 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$22
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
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
                            typeDescriptor30 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType36 = new AnyType(typeDescriptor30, converters19);
                    }
                    anyTypeArr25[1] = anyType36;
                    AnyType anyType37 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType37 == null) {
                        try {
                            Result.Companion companion61 = Result.INSTANCE;
                            m1873constructorimpl31 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$23
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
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
                            typeDescriptor31 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType37 = new AnyType(typeDescriptor31, converters19);
                    }
                    anyTypeArr25[2] = anyType37;
                    ReturnTypeProvider returnTypeProvider19 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType35 = returnTypeProvider19.getTypes().get(Unit.class);
                    if (returnType35 == null) {
                        JSTypeConverter<?> directConverter18 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter18 == null) {
                            directConverter18 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType36 = new ReturnType(directConverter18);
                        returnTypeProvider19.getTypes().put(Unit.class, returnType36);
                        returnType35 = returnType36;
                    }
                    classComponentBuilder13.getSyncFunctions().put("copySync", new SyncFunctionComponent("copySync", anyTypeArr25, returnType35, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                            BuildersKt__BuildersKt.runBlocking$default(null, new FileSystemModule$definition$1$12$18$1(fileSystemFile, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
                            return Unit.INSTANCE;
                        }
                    }));
                    AsyncFunctionBuilder AsyncFunction5 = classComponentBuilder.AsyncFunction("move");
                    String name5 = AsyncFunction5.getName();
                    TypeConverterProvider converters20 = AsyncFunction5.getConverters();
                    AnyType[] anyTypeArr26 = new AnyType[3];
                    AnyType anyType38 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType38 == null) {
                        try {
                            Result.Companion companion63 = Result.INSTANCE;
                            m1873constructorimpl32 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor32 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType38 = new AnyType(typeDescriptor32, converters20);
                    }
                    anyTypeArr26[0] = anyType38;
                    AnyType anyType39 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType39 == null) {
                        try {
                            Result.Companion companion65 = Result.INSTANCE;
                            m1873constructorimpl33 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$6
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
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
                            typeDescriptor33 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType39 = new AnyType(typeDescriptor33, converters20);
                    }
                    anyTypeArr26[1] = anyType39;
                    AnyType anyType40 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType40 == null) {
                        try {
                            Result.Companion companion67 = Result.INSTANCE;
                            m1873constructorimpl34 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$7
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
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
                            typeDescriptor34 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType40 = new AnyType(typeDescriptor34, converters20);
                    }
                    anyTypeArr26[2] = anyType40;
                    AsyncFunction5.setAsyncFunctionComponent(new SuspendFunctionComponent(name5, anyTypeArr26, new FileSystemModule$definition$lambda$79$lambda$39$$inlined$Coroutine$8(null)));
                    ClassComponentBuilder classComponentBuilder14 = classComponentBuilder;
                    TypeConverterProvider converters21 = classComponentBuilder14.getConverters();
                    AnyType[] anyTypeArr27 = new AnyType[3];
                    AnyType anyType41 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType41 == null) {
                        try {
                            Result.Companion companion69 = Result.INSTANCE;
                            m1873constructorimpl35 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$25
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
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
                            typeDescriptor35 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType41 = new AnyType(typeDescriptor35, converters21);
                    }
                    anyTypeArr27[0] = anyType41;
                    AnyType anyType42 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType42 == null) {
                        try {
                            Result.Companion companion71 = Result.INSTANCE;
                            m1873constructorimpl36 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$26
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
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
                            typeDescriptor36 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType42 = new AnyType(typeDescriptor36, converters21);
                    }
                    anyTypeArr27[1] = anyType42;
                    AnyType anyType43 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType43 == null) {
                        try {
                            Result.Companion companion73 = Result.INSTANCE;
                            m1873constructorimpl37 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$27
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
                                }
                            }));
                        } catch (Throwable th37) {
                            Result.Companion companion74 = Result.INSTANCE;
                            m1873constructorimpl37 = Result.m1873constructorimpl(ResultKt.createFailure(th37));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl37)) {
                            m1873constructorimpl37 = null;
                        }
                        TypeDescriptor typeDescriptor37 = (TypeDescriptor) m1873constructorimpl37;
                        if (typeDescriptor37 == null) {
                            typeDescriptor37 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType43 = new AnyType(typeDescriptor37, converters21);
                    }
                    anyTypeArr27[2] = anyType43;
                    ReturnTypeProvider returnTypeProvider20 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType37 = returnTypeProvider20.getTypes().get(Unit.class);
                    if (returnType37 == null) {
                        JSTypeConverter<?> directConverter19 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter19 == null) {
                            directConverter19 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType38 = new ReturnType(directConverter19);
                        returnTypeProvider20.getTypes().put(Unit.class, returnType38);
                        returnType37 = returnType38;
                    }
                    classComponentBuilder14.getSyncFunctions().put("moveSync", new SyncFunctionComponent("moveSync", anyTypeArr27, returnType37, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$28
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                            BuildersKt__BuildersKt.runBlocking$default(null, new FileSystemModule$definition$1$12$20$1(fileSystemFile, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder15 = classComponentBuilder;
                    TypeConverterProvider converters22 = classComponentBuilder15.getConverters();
                    AnyType[] anyTypeArr28 = new AnyType[2];
                    AnyType anyType44 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType44 == null) {
                        try {
                            Result.Companion companion75 = Result.INSTANCE;
                            m1873constructorimpl38 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$29
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
                                }
                            }));
                        } catch (Throwable th38) {
                            Result.Companion companion76 = Result.INSTANCE;
                            m1873constructorimpl38 = Result.m1873constructorimpl(ResultKt.createFailure(th38));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl38)) {
                            m1873constructorimpl38 = null;
                        }
                        TypeDescriptor typeDescriptor38 = (TypeDescriptor) m1873constructorimpl38;
                        if (typeDescriptor38 == null) {
                            typeDescriptor38 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType44 = new AnyType(typeDescriptor38, converters22);
                    }
                    anyTypeArr28[0] = anyType44;
                    AnyType anyType45 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType45 == null) {
                        try {
                            Result.Companion companion77 = Result.INSTANCE;
                            m1873constructorimpl39 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$30
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th39) {
                            Result.Companion companion78 = Result.INSTANCE;
                            m1873constructorimpl39 = Result.m1873constructorimpl(ResultKt.createFailure(th39));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl39)) {
                            m1873constructorimpl39 = null;
                        }
                        TypeDescriptor typeDescriptor39 = (TypeDescriptor) m1873constructorimpl39;
                        if (typeDescriptor39 == null) {
                            typeDescriptor39 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType45 = new AnyType(typeDescriptor39, converters22);
                    }
                    anyTypeArr28[1] = anyType45;
                    ReturnTypeProvider returnTypeProvider21 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType39 = returnTypeProvider21.getTypes().get(Unit.class);
                    if (returnType39 == null) {
                        JSTypeConverter<?> directConverter20 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter20 == null) {
                            directConverter20 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType40 = new ReturnType(directConverter20);
                        returnTypeProvider21.getTypes().put(Unit.class, returnType40);
                        returnType39 = returnType40;
                    }
                    classComponentBuilder15.getSyncFunctions().put("rename", new SyncFunctionComponent("rename", anyTypeArr28, returnType39, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$31
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemFile) objArr[0]).rename((String) objArr[1]);
                            return Unit.INSTANCE;
                        }
                    }));
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis5 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), ShareConstants.MEDIA_URI);
                    AnyType[] anyTypeArr29 = {new AnyType(propertyComponentBuilderWithThis5.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider22 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType41 = returnTypeProvider22.getTypes().get(String.class);
                    if (returnType41 == null) {
                        JSTypeConverter<?> directConverter21 = ReturnTypeKt.getDirectConverter(String.class);
                        if (directConverter21 == null) {
                            directConverter21 = ReturnTypeKt.getIndirectConverter(String.class, null);
                        }
                        ReturnType returnType42 = new ReturnType(directConverter21);
                        returnTypeProvider22.getTypes().put(String.class, returnType42);
                        returnType41 = returnType42;
                    }
                    SyncFunctionComponent syncFunctionComponent5 = new SyncFunctionComponent("get", anyTypeArr29, returnType41, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).asString();
                        }
                    });
                    syncFunctionComponent5.setOwnerType(propertyComponentBuilderWithThis5.getThisType());
                    syncFunctionComponent5.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis5.setGetter(syncFunctionComponent5);
                    classComponentBuilder.getProperties().put(ShareConstants.MEDIA_URI, propertyComponentBuilderWithThis5);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis6 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "contentUri");
                    AnyType[] anyTypeArr30 = {new AnyType(propertyComponentBuilderWithThis6.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider23 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType43 = returnTypeProvider23.getTypes().get(Uri.class);
                    if (returnType43 == null) {
                        JSTypeConverter<?> directConverter22 = ReturnTypeKt.getDirectConverter(Uri.class);
                        if (directConverter22 == null) {
                            directConverter22 = ReturnTypeKt.getIndirectConverter(Uri.class, null);
                        }
                        ReturnType returnType44 = new ReturnType(directConverter22);
                        returnTypeProvider23.getTypes().put(Uri.class, returnType44);
                        returnType43 = returnType44;
                    }
                    SyncFunctionComponent syncFunctionComponent6 = new SyncFunctionComponent("get", anyTypeArr30, returnType43, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).asContentUri();
                        }
                    });
                    syncFunctionComponent6.setOwnerType(propertyComponentBuilderWithThis6.getThisType());
                    syncFunctionComponent6.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis6.setGetter(syncFunctionComponent6);
                    classComponentBuilder.getProperties().put("contentUri", propertyComponentBuilderWithThis6);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis7 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "md5");
                    AnyType[] anyTypeArr31 = {new AnyType(propertyComponentBuilderWithThis7.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider24 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType45 = returnTypeProvider24.getTypes().get(String.class);
                    if (returnType45 == null) {
                        JSTypeConverter<?> directConverter23 = ReturnTypeKt.getDirectConverter(String.class);
                        if (directConverter23 == null) {
                            directConverter23 = ReturnTypeKt.getIndirectConverter(String.class, null);
                        }
                        ReturnType returnType46 = new ReturnType(directConverter23);
                        returnTypeProvider24.getTypes().put(String.class, returnType46);
                        returnType45 = returnType46;
                    }
                    SyncFunctionComponent syncFunctionComponent7 = new SyncFunctionComponent("get", anyTypeArr31, returnType45, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            try {
                                return ((FileSystemFile) it[0]).getMd5();
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                    });
                    syncFunctionComponent7.setOwnerType(propertyComponentBuilderWithThis7.getThisType());
                    syncFunctionComponent7.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis7.setGetter(syncFunctionComponent7);
                    classComponentBuilder.getProperties().put("md5", propertyComponentBuilderWithThis7);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis8 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), RRWebVideoEvent.JsonKeys.SIZE);
                    AnyType[] anyTypeArr32 = {new AnyType(propertyComponentBuilderWithThis8.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider25 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType47 = returnTypeProvider25.getTypes().get(Long.class);
                    if (returnType47 == null) {
                        JSTypeConverter<?> directConverter24 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter24 == null) {
                            directConverter24 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType48 = new ReturnType(directConverter24);
                        returnTypeProvider25.getTypes().put(Long.class, returnType48);
                        returnType47 = returnType48;
                    }
                    SyncFunctionComponent syncFunctionComponent8 = new SyncFunctionComponent("get", anyTypeArr32, returnType47, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            try {
                                return ((FileSystemFile) it[0]).getSize();
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                    });
                    syncFunctionComponent8.setOwnerType(propertyComponentBuilderWithThis8.getThisType());
                    syncFunctionComponent8.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis8.setGetter(syncFunctionComponent8);
                    classComponentBuilder.getProperties().put(RRWebVideoEvent.JsonKeys.SIZE, propertyComponentBuilderWithThis8);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis9 = new PropertyComponentBuilderWithThis(classComponentBuilder.getOwnerType().getTypeDescriptor(), "type");
                    AnyType[] anyTypeArr33 = {new AnyType(propertyComponentBuilderWithThis9.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider26 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType49 = returnTypeProvider26.getTypes().get(String.class);
                    if (returnType49 == null) {
                        JSTypeConverter<?> directConverter25 = ReturnTypeKt.getDirectConverter(String.class);
                        if (directConverter25 == null) {
                            directConverter25 = ReturnTypeKt.getIndirectConverter(String.class, null);
                        }
                        ReturnType returnType50 = new ReturnType(directConverter25);
                        returnTypeProvider26.getTypes().put(String.class, returnType50);
                        returnType49 = returnType50;
                    }
                    SyncFunctionComponent syncFunctionComponent9 = new SyncFunctionComponent("get", anyTypeArr33, returnType49, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Property$9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFile) it[0]).getType();
                        }
                    });
                    syncFunctionComponent9.setOwnerType(propertyComponentBuilderWithThis9.getThisType());
                    syncFunctionComponent9.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis9.setGetter(syncFunctionComponent9);
                    classComponentBuilder.getProperties().put("type", propertyComponentBuilderWithThis9);
                    ClassComponentBuilder classComponentBuilder16 = classComponentBuilder;
                    TypeConverterProvider converters23 = classComponentBuilder16.getConverters();
                    AnyType[] anyTypeArr34 = new AnyType[2];
                    AnyType anyType46 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType46 == null) {
                        try {
                            Result.Companion companion79 = Result.INSTANCE;
                            m1873constructorimpl40 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$32
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
                                }
                            }));
                        } catch (Throwable th40) {
                            Result.Companion companion80 = Result.INSTANCE;
                            m1873constructorimpl40 = Result.m1873constructorimpl(ResultKt.createFailure(th40));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl40)) {
                            m1873constructorimpl40 = null;
                        }
                        TypeDescriptor typeDescriptor40 = (TypeDescriptor) m1873constructorimpl40;
                        if (typeDescriptor40 == null) {
                            typeDescriptor40 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType46 = new AnyType(typeDescriptor40, converters23);
                    }
                    anyTypeArr34[0] = anyType46;
                    AnyType anyType47 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileMode.class), true));
                    if (anyType47 == null) {
                        try {
                            Result.Companion companion81 = Result.INSTANCE;
                            m1873constructorimpl41 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileMode.class, true, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$33
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(FileMode.class);
                                }
                            }));
                        } catch (Throwable th41) {
                            Result.Companion companion82 = Result.INSTANCE;
                            m1873constructorimpl41 = Result.m1873constructorimpl(ResultKt.createFailure(th41));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl41)) {
                            m1873constructorimpl41 = null;
                        }
                        TypeDescriptor typeDescriptor41 = (TypeDescriptor) m1873constructorimpl41;
                        if (typeDescriptor41 == null) {
                            typeDescriptor41 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(FileMode.class));
                        }
                        anyType47 = new AnyType(typeDescriptor41, converters23);
                    }
                    anyTypeArr34[1] = anyType47;
                    ReturnTypeProvider returnTypeProvider27 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType51 = returnTypeProvider27.getTypes().get(FileSystemFileHandle.class);
                    if (returnType51 == null) {
                        JSTypeConverter<?> directConverter26 = ReturnTypeKt.getDirectConverter(FileSystemFileHandle.class);
                        if (directConverter26 == null) {
                            directConverter26 = ReturnTypeKt.getIndirectConverter(FileSystemFileHandle.class, null);
                        }
                        ReturnType returnType52 = new ReturnType(directConverter26);
                        returnTypeProvider27.getTypes().put(FileSystemFileHandle.class, returnType52);
                        returnType51 = returnType52;
                    }
                    classComponentBuilder16.getSyncFunctions().put(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new SyncFunctionComponent(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, anyTypeArr34, returnType51, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$39$$inlined$Function$34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFile) objArr[0]).openHandle((FileMode) objArr[1]);
                        }
                    }));
                    moduleDefinitionBuilder6.getClassData().add(classComponentBuilder.buildClass());
                    ModuleDefinitionBuilder moduleDefinitionBuilder7 = moduleDefinitionBuilder;
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class);
                    Module module2 = moduleDefinitionBuilder7.getModule();
                    if (module2 == null) {
                        throw new IllegalArgumentException(obj.toString());
                    }
                    AppContext appContext2 = module2.getAppContext();
                    String simpleName2 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass2).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    AnyType anyType48 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false));
                    if (anyType48 != null) {
                        anyType2 = anyType48;
                    } else {
                        try {
                            Result.Companion companion83 = Result.INSTANCE;
                            m1873constructorimpl42 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFileHandle.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFileHandle.class);
                                }
                            }));
                        } catch (Throwable th42) {
                            Result.Companion companion84 = Result.INSTANCE;
                            m1873constructorimpl42 = Result.m1873constructorimpl(ResultKt.createFailure(th42));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl42)) {
                            m1873constructorimpl42 = null;
                        }
                        TypeDescriptor typeDescriptor42 = (TypeDescriptor) m1873constructorimpl42;
                        if (typeDescriptor42 == null) {
                            typeDescriptor42 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFileHandle.class));
                        }
                        anyType2 = new AnyType(typeDescriptor42, null);
                    }
                    ClassComponentBuilder classComponentBuilder17 = new ClassComponentBuilder(appContext2, simpleName2, orCreateKotlinClass2, anyType2, moduleDefinitionBuilder7.getConverters());
                    TypeConverterProvider converters24 = classComponentBuilder17.getConverters();
                    AnyType[] anyTypeArr35 = new AnyType[2];
                    AnyType anyType49 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType49 == null) {
                        try {
                            Result.Companion companion85 = Result.INSTANCE;
                            m1873constructorimpl43 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Constructor$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
                                }
                            }));
                        } catch (Throwable th43) {
                            Result.Companion companion86 = Result.INSTANCE;
                            m1873constructorimpl43 = Result.m1873constructorimpl(ResultKt.createFailure(th43));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl43)) {
                            m1873constructorimpl43 = null;
                        }
                        TypeDescriptor typeDescriptor43 = (TypeDescriptor) m1873constructorimpl43;
                        if (typeDescriptor43 == null) {
                            typeDescriptor43 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType49 = new AnyType(typeDescriptor43, converters24);
                    }
                    anyTypeArr35[0] = anyType49;
                    AnyType anyType50 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileMode.class), true));
                    if (anyType50 == null) {
                        try {
                            Result.Companion companion87 = Result.INSTANCE;
                            m1873constructorimpl44 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileMode.class, true, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Constructor$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(FileMode.class);
                                }
                            }));
                        } catch (Throwable th44) {
                            Result.Companion companion88 = Result.INSTANCE;
                            m1873constructorimpl44 = Result.m1873constructorimpl(ResultKt.createFailure(th44));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl44)) {
                            m1873constructorimpl44 = null;
                        }
                        TypeDescriptor typeDescriptor44 = (TypeDescriptor) m1873constructorimpl44;
                        if (typeDescriptor44 == null) {
                            typeDescriptor44 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(FileMode.class));
                        }
                        anyType50 = new AnyType(typeDescriptor44, converters24);
                    }
                    anyTypeArr35[1] = anyType50;
                    ReturnTypeProvider returnTypeProvider28 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType53 = returnTypeProvider28.getTypes().get(Object.class);
                    if (returnType53 == null) {
                        JSTypeConverter<?> directConverter27 = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter27 == null) {
                            directConverter27 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                        }
                        ReturnType returnType54 = new ReturnType(directConverter27);
                        returnTypeProvider28.getTypes().put(Object.class, returnType54);
                        returnType53 = returnType54;
                    }
                    classComponentBuilder17.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr35, returnType53, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Constructor$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFile) objArr[0]).openHandle((FileMode) objArr[1]);
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder18 = classComponentBuilder17;
                    TypeConverterProvider converters25 = classComponentBuilder18.getConverters();
                    AnyType[] anyTypeArr36 = new AnyType[2];
                    AnyType anyType51 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false));
                    if (anyType51 == null) {
                        try {
                            Result.Companion companion89 = Result.INSTANCE;
                            m1873constructorimpl45 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFileHandle.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFileHandle.class);
                                }
                            }));
                        } catch (Throwable th45) {
                            Result.Companion companion90 = Result.INSTANCE;
                            m1873constructorimpl45 = Result.m1873constructorimpl(ResultKt.createFailure(th45));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl45)) {
                            m1873constructorimpl45 = null;
                        }
                        TypeDescriptor typeDescriptor45 = (TypeDescriptor) m1873constructorimpl45;
                        if (typeDescriptor45 == null) {
                            typeDescriptor45 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFileHandle.class));
                        }
                        anyType51 = new AnyType(typeDescriptor45, converters25);
                    }
                    anyTypeArr36[0] = anyType51;
                    AnyType anyType52 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Long.class), false));
                    if (anyType52 == null) {
                        try {
                            Result.Companion companion91 = Result.INSTANCE;
                            m1873constructorimpl46 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.LONG), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(Long.TYPE);
                                }
                            }));
                        } catch (Throwable th46) {
                            Result.Companion companion92 = Result.INSTANCE;
                            m1873constructorimpl46 = Result.m1873constructorimpl(ResultKt.createFailure(th46));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl46)) {
                            m1873constructorimpl46 = null;
                        }
                        TypeDescriptor typeDescriptor46 = (TypeDescriptor) m1873constructorimpl46;
                        if (typeDescriptor46 == null) {
                            typeDescriptor46 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Long.TYPE));
                        }
                        anyType52 = new AnyType(typeDescriptor46, converters25);
                    }
                    anyTypeArr36[1] = anyType52;
                    ReturnTypeProvider returnTypeProvider29 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType55 = returnTypeProvider29.getTypes().get(byte[].class);
                    if (returnType55 == null) {
                        JSTypeConverter<?> directConverter28 = ReturnTypeKt.getDirectConverter(byte[].class);
                        if (directConverter28 == null) {
                            directConverter28 = ReturnTypeKt.getIndirectConverter(byte[].class, null);
                        }
                        ReturnType returnType56 = new ReturnType(directConverter28);
                        returnTypeProvider29.getTypes().put(byte[].class, returnType56);
                        returnType55 = returnType56;
                    }
                    classComponentBuilder18.getSyncFunctions().put("readBytes", new SyncFunctionComponent("readBytes", anyTypeArr36, returnType55, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemFileHandle) objArr[0]).read(((Number) objArr[1]).longValue());
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder19 = classComponentBuilder17;
                    TypeConverterProvider converters26 = classComponentBuilder19.getConverters();
                    AnyType[] anyTypeArr37 = new AnyType[2];
                    AnyType anyType53 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false));
                    if (anyType53 == null) {
                        try {
                            Result.Companion companion93 = Result.INSTANCE;
                            m1873constructorimpl47 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFileHandle.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$4
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFileHandle.class);
                                }
                            }));
                        } catch (Throwable th47) {
                            Result.Companion companion94 = Result.INSTANCE;
                            m1873constructorimpl47 = Result.m1873constructorimpl(ResultKt.createFailure(th47));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl47)) {
                            m1873constructorimpl47 = null;
                        }
                        TypeDescriptor typeDescriptor47 = (TypeDescriptor) m1873constructorimpl47;
                        if (typeDescriptor47 == null) {
                            typeDescriptor47 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFileHandle.class));
                        }
                        anyType53 = new AnyType(typeDescriptor47, converters26);
                    }
                    anyTypeArr37[0] = anyType53;
                    AnyType anyType54 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), false));
                    if (anyType54 == null) {
                        try {
                            Result.Companion companion95 = Result.INSTANCE;
                            m1873constructorimpl48 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(byte[].class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(byte[].class);
                                }
                            }));
                        } catch (Throwable th48) {
                            Result.Companion companion96 = Result.INSTANCE;
                            m1873constructorimpl48 = Result.m1873constructorimpl(ResultKt.createFailure(th48));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl48)) {
                            m1873constructorimpl48 = null;
                        }
                        TypeDescriptor typeDescriptor48 = (TypeDescriptor) m1873constructorimpl48;
                        if (typeDescriptor48 == null) {
                            typeDescriptor48 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(byte[].class));
                        }
                        anyType54 = new AnyType(typeDescriptor48, converters26);
                    }
                    anyTypeArr37[1] = anyType54;
                    ReturnTypeProvider returnTypeProvider30 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType57 = returnTypeProvider30.getTypes().get(Unit.class);
                    if (returnType57 == null) {
                        JSTypeConverter<?> directConverter29 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter29 == null) {
                            directConverter29 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType58 = new ReturnType(directConverter29);
                        returnTypeProvider30.getTypes().put(Unit.class, returnType58);
                        returnType57 = returnType58;
                    }
                    classComponentBuilder19.getSyncFunctions().put("writeBytes", new SyncFunctionComponent("writeBytes", anyTypeArr37, returnType57, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemFileHandle) objArr[0]).write((byte[]) objArr[1]);
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder20 = classComponentBuilder17;
                    TypeConverterProvider converters27 = classComponentBuilder20.getConverters();
                    AnyType[] anyTypeArr38 = new AnyType[1];
                    AnyType anyType55 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFileHandle.class), false));
                    if (anyType55 == null) {
                        try {
                            Result.Companion companion97 = Result.INSTANCE;
                            m1873constructorimpl49 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFileHandle.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$7
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFileHandle.class);
                                }
                            }));
                        } catch (Throwable th49) {
                            Result.Companion companion98 = Result.INSTANCE;
                            m1873constructorimpl49 = Result.m1873constructorimpl(ResultKt.createFailure(th49));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl49)) {
                            m1873constructorimpl49 = null;
                        }
                        TypeDescriptor typeDescriptor49 = (TypeDescriptor) m1873constructorimpl49;
                        if (typeDescriptor49 == null) {
                            typeDescriptor49 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFileHandle.class));
                        }
                        anyType55 = new AnyType(typeDescriptor49, converters27);
                    }
                    anyTypeArr38[0] = anyType55;
                    ReturnTypeProvider returnTypeProvider31 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType59 = returnTypeProvider31.getTypes().get(Unit.class);
                    if (returnType59 == null) {
                        JSTypeConverter<?> directConverter30 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter30 == null) {
                            directConverter30 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType60 = new ReturnType(directConverter30);
                        returnTypeProvider31.getTypes().put(Unit.class, returnType60);
                        returnType59 = returnType60;
                    }
                    classComponentBuilder20.getSyncFunctions().put("close", new SyncFunctionComponent("close", anyTypeArr38, returnType59, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Function$8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemFileHandle) objArr[0]).close();
                            return Unit.INSTANCE;
                        }
                    }));
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis10 = new PropertyComponentBuilderWithThis(classComponentBuilder17.getOwnerType().getTypeDescriptor(), TypedValues.CycleType.S_WAVE_OFFSET);
                    AnyType[] anyTypeArr39 = {new AnyType(propertyComponentBuilderWithThis10.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider32 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType61 = returnTypeProvider32.getTypes().get(Long.class);
                    if (returnType61 == null) {
                        JSTypeConverter<?> directConverter31 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter31 == null) {
                            directConverter31 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType62 = new ReturnType(directConverter31);
                        returnTypeProvider32.getTypes().put(Long.class, returnType62);
                        returnType61 = returnType62;
                    }
                    SyncFunctionComponent syncFunctionComponent10 = new SyncFunctionComponent("get", anyTypeArr39, returnType61, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Property$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFileHandle) it[0]).getOffset();
                        }
                    });
                    syncFunctionComponent10.setOwnerType(propertyComponentBuilderWithThis10.getThisType());
                    syncFunctionComponent10.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis10.setGetter(syncFunctionComponent10);
                    classComponentBuilder17.getProperties().put(TypedValues.CycleType.S_WAVE_OFFSET, propertyComponentBuilderWithThis10);
                    AnyType[] anyTypeArr40 = new AnyType[2];
                    anyTypeArr40[0] = new AnyType(propertyComponentBuilderWithThis10.getThisType(), null, 2, null);
                    AnyType anyType56 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Long.class), false));
                    if (anyType56 == null) {
                        try {
                            Result.Companion companion99 = Result.INSTANCE;
                            m1873constructorimpl50 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.LONG), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$set$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(Long.TYPE);
                                }
                            }));
                        } catch (Throwable th50) {
                            Result.Companion companion100 = Result.INSTANCE;
                            m1873constructorimpl50 = Result.m1873constructorimpl(ResultKt.createFailure(th50));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl50)) {
                            m1873constructorimpl50 = null;
                        }
                        TypeDescriptor typeDescriptor50 = (TypeDescriptor) m1873constructorimpl50;
                        if (typeDescriptor50 == null) {
                            typeDescriptor50 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Long.TYPE));
                        }
                        anyType56 = new AnyType(typeDescriptor50, null);
                    }
                    anyTypeArr40[1] = anyType56;
                    ReturnTypeProvider returnTypeProvider33 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType63 = returnTypeProvider33.getTypes().get(Unit.class);
                    if (returnType63 == null) {
                        JSTypeConverter<?> directConverter32 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter32 == null) {
                            directConverter32 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType64 = new ReturnType(directConverter32);
                        returnTypeProvider33.getTypes().put(Unit.class, returnType64);
                        returnType63 = returnType64;
                    }
                    SyncFunctionComponent syncFunctionComponent11 = new SyncFunctionComponent("set", anyTypeArr40, returnType63, new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$set$2
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object obj2 = it[0];
                            Object obj3 = it[1];
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            ((FileSystemFileHandle) obj2).setOffset(Long.valueOf(((Long) obj3).longValue()));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                            invoke2(objArr);
                            return Unit.INSTANCE;
                        }
                    });
                    syncFunctionComponent11.setOwnerType(propertyComponentBuilderWithThis10.getThisType());
                    syncFunctionComponent11.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis10.setSetter(syncFunctionComponent11);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis11 = new PropertyComponentBuilderWithThis(classComponentBuilder17.getOwnerType().getTypeDescriptor(), RRWebVideoEvent.JsonKeys.SIZE);
                    AnyType[] anyTypeArr41 = {new AnyType(propertyComponentBuilderWithThis11.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider34 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType65 = returnTypeProvider34.getTypes().get(Long.class);
                    if (returnType65 == null) {
                        JSTypeConverter<?> directConverter33 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter33 == null) {
                            directConverter33 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType66 = new ReturnType(directConverter33);
                        returnTypeProvider34.getTypes().put(Long.class, returnType66);
                        returnType65 = returnType66;
                    }
                    SyncFunctionComponent syncFunctionComponent12 = new SyncFunctionComponent("get", anyTypeArr41, returnType65, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$47$$inlined$Property$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemFileHandle) it[0]).getSize();
                        }
                    });
                    syncFunctionComponent12.setOwnerType(propertyComponentBuilderWithThis11.getThisType());
                    syncFunctionComponent12.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis11.setGetter(syncFunctionComponent12);
                    classComponentBuilder17.getProperties().put(RRWebVideoEvent.JsonKeys.SIZE, propertyComponentBuilderWithThis11);
                    moduleDefinitionBuilder7.getClassData().add(classComponentBuilder17.buildClass());
                    ModuleDefinitionBuilder moduleDefinitionBuilder8 = moduleDefinitionBuilder;
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(FileSystemDirectory.class);
                    Module module3 = moduleDefinitionBuilder8.getModule();
                    if (module3 == null) {
                        throw new IllegalArgumentException(obj.toString());
                    }
                    AppContext appContext3 = module3.getAppContext();
                    String simpleName3 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass3).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                    AnyType anyType57 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType57 != null) {
                        anyType3 = anyType57;
                    } else {
                        try {
                            Result.Companion companion101 = Result.INSTANCE;
                            m1873constructorimpl51 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th51) {
                            Result.Companion companion102 = Result.INSTANCE;
                            m1873constructorimpl51 = Result.m1873constructorimpl(ResultKt.createFailure(th51));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl51)) {
                            m1873constructorimpl51 = null;
                        }
                        TypeDescriptor typeDescriptor51 = (TypeDescriptor) m1873constructorimpl51;
                        if (typeDescriptor51 == null) {
                            typeDescriptor51 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType3 = new AnyType(typeDescriptor51, null);
                    }
                    ClassComponentBuilder classComponentBuilder21 = new ClassComponentBuilder(appContext3, simpleName3, orCreateKotlinClass3, anyType3, moduleDefinitionBuilder8.getConverters());
                    TypeConverterProvider converters28 = classComponentBuilder21.getConverters();
                    AnyType[] anyTypeArr42 = new AnyType[1];
                    AnyType anyType58 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Uri.class), false));
                    if (anyType58 == null) {
                        try {
                            Result.Companion companion103 = Result.INSTANCE;
                            m1873constructorimpl52 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Constructor$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(Uri.class);
                                }
                            }));
                        } catch (Throwable th52) {
                            Result.Companion companion104 = Result.INSTANCE;
                            m1873constructorimpl52 = Result.m1873constructorimpl(ResultKt.createFailure(th52));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl52)) {
                            m1873constructorimpl52 = null;
                        }
                        TypeDescriptor typeDescriptor52 = (TypeDescriptor) m1873constructorimpl52;
                        if (typeDescriptor52 == null) {
                            typeDescriptor52 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uri.class));
                        }
                        anyType58 = new AnyType(typeDescriptor52, converters28);
                    }
                    anyTypeArr42[0] = anyType58;
                    ReturnTypeProvider returnTypeProvider35 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType67 = returnTypeProvider35.getTypes().get(Object.class);
                    if (returnType67 == null) {
                        JSTypeConverter<?> directConverter34 = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter34 == null) {
                            directConverter34 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                        }
                        ReturnType returnType68 = new ReturnType(directConverter34);
                        returnTypeProvider35.getTypes().put(Object.class, returnType68);
                        returnType67 = returnType68;
                    }
                    classComponentBuilder21.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr42, returnType67, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Constructor$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return new FileSystemDirectory((Uri) objArr[0]);
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder22 = classComponentBuilder21;
                    TypeConverterProvider converters29 = classComponentBuilder22.getConverters();
                    AnyType[] anyTypeArr43 = new AnyType[1];
                    AnyType anyType59 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType59 == null) {
                        try {
                            Result.Companion companion105 = Result.INSTANCE;
                            m1873constructorimpl53 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th53) {
                            Result.Companion companion106 = Result.INSTANCE;
                            m1873constructorimpl53 = Result.m1873constructorimpl(ResultKt.createFailure(th53));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl53)) {
                            m1873constructorimpl53 = null;
                        }
                        TypeDescriptor typeDescriptor53 = (TypeDescriptor) m1873constructorimpl53;
                        if (typeDescriptor53 == null) {
                            typeDescriptor53 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType59 = new AnyType(typeDescriptor53, converters29);
                    }
                    anyTypeArr43[0] = anyType59;
                    ReturnTypeProvider returnTypeProvider36 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType69 = returnTypeProvider36.getTypes().get(DirectoryInfo.class);
                    if (returnType69 == null) {
                        JSTypeConverter<?> directConverter35 = ReturnTypeKt.getDirectConverter(DirectoryInfo.class);
                        if (directConverter35 == null) {
                            directConverter35 = ReturnTypeKt.getIndirectConverter(DirectoryInfo.class, DirectoryInfo.__Pika.__pika$IntrospectionData);
                        }
                        ReturnType returnType70 = new ReturnType(directConverter35);
                        returnTypeProvider36.getTypes().put(DirectoryInfo.class, returnType70);
                        returnType69 = returnType70;
                    }
                    classComponentBuilder22.getSyncFunctions().put("info", new SyncFunctionComponent("info", anyTypeArr43, returnType69, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemDirectory) objArr[0]).info();
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder23 = classComponentBuilder21;
                    TypeConverterProvider converters30 = classComponentBuilder23.getConverters();
                    AnyType[] anyTypeArr44 = new AnyType[1];
                    AnyType anyType60 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType60 == null) {
                        try {
                            Result.Companion companion107 = Result.INSTANCE;
                            m1873constructorimpl54 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th54) {
                            Result.Companion companion108 = Result.INSTANCE;
                            m1873constructorimpl54 = Result.m1873constructorimpl(ResultKt.createFailure(th54));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl54)) {
                            m1873constructorimpl54 = null;
                        }
                        TypeDescriptor typeDescriptor54 = (TypeDescriptor) m1873constructorimpl54;
                        if (typeDescriptor54 == null) {
                            typeDescriptor54 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType60 = new AnyType(typeDescriptor54, converters30);
                    }
                    anyTypeArr44[0] = anyType60;
                    ReturnTypeProvider returnTypeProvider37 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType71 = returnTypeProvider37.getTypes().get(Unit.class);
                    if (returnType71 == null) {
                        JSTypeConverter<?> directConverter36 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter36 == null) {
                            directConverter36 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType72 = new ReturnType(directConverter36);
                        returnTypeProvider37.getTypes().put(Unit.class, returnType72);
                        returnType71 = returnType72;
                    }
                    classComponentBuilder23.getSyncFunctions().put("delete", new SyncFunctionComponent("delete", anyTypeArr44, returnType71, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemDirectory) objArr[0]).delete();
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder24 = classComponentBuilder21;
                    TypeConverterProvider converters31 = classComponentBuilder24.getConverters();
                    AnyType[] anyTypeArr45 = new AnyType[2];
                    AnyType anyType61 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType61 == null) {
                        try {
                            Result.Companion companion109 = Result.INSTANCE;
                            m1873constructorimpl55 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th55) {
                            Result.Companion companion110 = Result.INSTANCE;
                            m1873constructorimpl55 = Result.m1873constructorimpl(ResultKt.createFailure(th55));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl55)) {
                            m1873constructorimpl55 = null;
                        }
                        TypeDescriptor typeDescriptor55 = (TypeDescriptor) m1873constructorimpl55;
                        if (typeDescriptor55 == null) {
                            typeDescriptor55 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType61 = new AnyType(typeDescriptor55, converters31);
                    }
                    anyTypeArr45[0] = anyType61;
                    AnyType anyType62 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(CreateOptions.class), true));
                    if (anyType62 == null) {
                        try {
                            Result.Companion companion111 = Result.INSTANCE;
                            m1873constructorimpl56 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(CreateOptions.class, true, CreateOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$6
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(CreateOptions.class);
                                }
                            }));
                        } catch (Throwable th56) {
                            Result.Companion companion112 = Result.INSTANCE;
                            m1873constructorimpl56 = Result.m1873constructorimpl(ResultKt.createFailure(th56));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl56)) {
                            m1873constructorimpl56 = null;
                        }
                        TypeDescriptor typeDescriptor56 = (TypeDescriptor) m1873constructorimpl56;
                        if (typeDescriptor56 == null) {
                            typeDescriptor56 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(CreateOptions.class));
                        }
                        anyType62 = new AnyType(typeDescriptor56, converters31);
                    }
                    anyTypeArr45[1] = anyType62;
                    ReturnTypeProvider returnTypeProvider38 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType73 = returnTypeProvider38.getTypes().get(Unit.class);
                    if (returnType73 == null) {
                        JSTypeConverter<?> directConverter37 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter37 == null) {
                            directConverter37 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType74 = new ReturnType(directConverter37);
                        returnTypeProvider38.getTypes().put(Unit.class, returnType74);
                        returnType73 = returnType74;
                    }
                    classComponentBuilder24.getSyncFunctions().put(str2, new SyncFunctionComponent(str2, anyTypeArr45, returnType73, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            CreateOptions createOptions = (CreateOptions) objArr[1];
                            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj2;
                            if (createOptions == null) {
                                createOptions = new CreateOptions(false, false, false, 7, null);
                            }
                            fileSystemDirectory.create(createOptions);
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder25 = classComponentBuilder21;
                    TypeConverterProvider converters32 = classComponentBuilder25.getConverters();
                    AnyType[] anyTypeArr46 = new AnyType[2];
                    AnyType anyType63 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType63 == null) {
                        try {
                            Result.Companion companion113 = Result.INSTANCE;
                            m1873constructorimpl57 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$8
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th57) {
                            Result.Companion companion114 = Result.INSTANCE;
                            m1873constructorimpl57 = Result.m1873constructorimpl(ResultKt.createFailure(th57));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl57)) {
                            m1873constructorimpl57 = null;
                        }
                        TypeDescriptor typeDescriptor57 = (TypeDescriptor) m1873constructorimpl57;
                        if (typeDescriptor57 == null) {
                            typeDescriptor57 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType63 = new AnyType(typeDescriptor57, converters32);
                    }
                    anyTypeArr46[0] = anyType63;
                    AnyType anyType64 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType64 == null) {
                        try {
                            Result.Companion companion115 = Result.INSTANCE;
                            m1873constructorimpl58 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$9
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th58) {
                            Result.Companion companion116 = Result.INSTANCE;
                            m1873constructorimpl58 = Result.m1873constructorimpl(ResultKt.createFailure(th58));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl58)) {
                            m1873constructorimpl58 = null;
                        }
                        TypeDescriptor typeDescriptor58 = (TypeDescriptor) m1873constructorimpl58;
                        if (typeDescriptor58 == null) {
                            typeDescriptor58 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType64 = new AnyType(typeDescriptor58, converters32);
                    }
                    anyTypeArr46[1] = anyType64;
                    ReturnTypeProvider returnTypeProvider39 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType75 = returnTypeProvider39.getTypes().get(FileSystemDirectory.class);
                    if (returnType75 == null) {
                        JSTypeConverter<?> directConverter38 = ReturnTypeKt.getDirectConverter(FileSystemDirectory.class);
                        if (directConverter38 == null) {
                            directConverter38 = ReturnTypeKt.getIndirectConverter(FileSystemDirectory.class, null);
                        }
                        ReturnType returnType76 = new ReturnType(directConverter38);
                        returnTypeProvider39.getTypes().put(FileSystemDirectory.class, returnType76);
                        returnType75 = returnType76;
                    }
                    classComponentBuilder25.getSyncFunctions().put("createDirectory", new SyncFunctionComponent("createDirectory", anyTypeArr46, returnType75, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemDirectory) objArr[0]).createDirectory((String) objArr[1]);
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder26 = classComponentBuilder21;
                    TypeConverterProvider converters33 = classComponentBuilder26.getConverters();
                    AnyType[] anyTypeArr47 = new AnyType[3];
                    AnyType anyType65 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType65 == null) {
                        try {
                            Result.Companion companion117 = Result.INSTANCE;
                            m1873constructorimpl59 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$11
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th59) {
                            Result.Companion companion118 = Result.INSTANCE;
                            m1873constructorimpl59 = Result.m1873constructorimpl(ResultKt.createFailure(th59));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl59)) {
                            m1873constructorimpl59 = null;
                        }
                        TypeDescriptor typeDescriptor59 = (TypeDescriptor) m1873constructorimpl59;
                        if (typeDescriptor59 == null) {
                            typeDescriptor59 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType65 = new AnyType(typeDescriptor59, converters33);
                    }
                    anyTypeArr47[0] = anyType65;
                    AnyType anyType66 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType66 == null) {
                        try {
                            Result.Companion companion119 = Result.INSTANCE;
                            m1873constructorimpl60 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$12
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th60) {
                            Result.Companion companion120 = Result.INSTANCE;
                            m1873constructorimpl60 = Result.m1873constructorimpl(ResultKt.createFailure(th60));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl60)) {
                            m1873constructorimpl60 = null;
                        }
                        TypeDescriptor typeDescriptor60 = (TypeDescriptor) m1873constructorimpl60;
                        if (typeDescriptor60 == null) {
                            typeDescriptor60 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType66 = new AnyType(typeDescriptor60, converters33);
                    }
                    anyTypeArr47[1] = anyType66;
                    AnyType anyType67 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
                    if (anyType67 == null) {
                        try {
                            Result.Companion companion121 = Result.INSTANCE;
                            m1873constructorimpl61 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$13
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(String.class);
                                }
                            }));
                        } catch (Throwable th61) {
                            Result.Companion companion122 = Result.INSTANCE;
                            m1873constructorimpl61 = Result.m1873constructorimpl(ResultKt.createFailure(th61));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl61)) {
                            m1873constructorimpl61 = null;
                        }
                        TypeDescriptor typeDescriptor61 = (TypeDescriptor) m1873constructorimpl61;
                        if (typeDescriptor61 == null) {
                            typeDescriptor61 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                        }
                        anyType67 = new AnyType(typeDescriptor61, converters33);
                    }
                    anyTypeArr47[2] = anyType67;
                    ReturnTypeProvider returnTypeProvider40 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType77 = returnTypeProvider40.getTypes().get(FileSystemFile.class);
                    if (returnType77 == null) {
                        JSTypeConverter<?> directConverter39 = ReturnTypeKt.getDirectConverter(FileSystemFile.class);
                        if (directConverter39 == null) {
                            directConverter39 = ReturnTypeKt.getIndirectConverter(FileSystemFile.class, null);
                        }
                        ReturnType returnType78 = new ReturnType(directConverter39);
                        returnTypeProvider40.getTypes().put(FileSystemFile.class, returnType78);
                        returnType77 = returnType78;
                    }
                    classComponentBuilder26.getSyncFunctions().put("createFile", new SyncFunctionComponent("createFile", anyTypeArr47, returnType77, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            return ((FileSystemDirectory) obj2).createFile((String) objArr[2], (String) objArr[1]);
                        }
                    }));
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis12 = new PropertyComponentBuilderWithThis(classComponentBuilder21.getOwnerType().getTypeDescriptor(), "exists");
                    AnyType[] anyTypeArr48 = {new AnyType(propertyComponentBuilderWithThis12.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider41 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType79 = returnTypeProvider41.getTypes().get(Boolean.class);
                    if (returnType79 == null) {
                        JSTypeConverter<?> directConverter40 = ReturnTypeKt.getDirectConverter(Boolean.class);
                        if (directConverter40 == null) {
                            directConverter40 = ReturnTypeKt.getIndirectConverter(Boolean.class, null);
                        }
                        ReturnType returnType80 = new ReturnType(directConverter40);
                        returnTypeProvider41.getTypes().put(Boolean.class, returnType80);
                        returnType79 = returnType80;
                    }
                    SyncFunctionComponent syncFunctionComponent13 = new SyncFunctionComponent("get", anyTypeArr48, returnType79, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Property$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(((FileSystemDirectory) it[0]).getExists());
                        }
                    });
                    syncFunctionComponent13.setOwnerType(propertyComponentBuilderWithThis12.getThisType());
                    syncFunctionComponent13.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis12.setGetter(syncFunctionComponent13);
                    classComponentBuilder21.getProperties().put("exists", propertyComponentBuilderWithThis12);
                    ClassComponentBuilder classComponentBuilder27 = classComponentBuilder21;
                    TypeConverterProvider converters34 = classComponentBuilder27.getConverters();
                    AnyType[] anyTypeArr49 = new AnyType[1];
                    AnyType anyType68 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType68 == null) {
                        try {
                            Result.Companion companion123 = Result.INSTANCE;
                            m1873constructorimpl62 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$15
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th62) {
                            Result.Companion companion124 = Result.INSTANCE;
                            m1873constructorimpl62 = Result.m1873constructorimpl(ResultKt.createFailure(th62));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl62)) {
                            m1873constructorimpl62 = null;
                        }
                        TypeDescriptor typeDescriptor62 = (TypeDescriptor) m1873constructorimpl62;
                        if (typeDescriptor62 == null) {
                            typeDescriptor62 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType68 = new AnyType(typeDescriptor62, converters34);
                    }
                    anyTypeArr49[0] = anyType68;
                    ReturnTypeProvider returnTypeProvider42 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType81 = returnTypeProvider42.getTypes().get(Unit.class);
                    if (returnType81 == null) {
                        JSTypeConverter<?> directConverter41 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter41 == null) {
                            directConverter41 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType82 = new ReturnType(directConverter41);
                        returnTypeProvider42.getTypes().put(Unit.class, returnType82);
                        returnType81 = returnType82;
                    }
                    classComponentBuilder27.getSyncFunctions().put("validatePath", new SyncFunctionComponent("validatePath", anyTypeArr49, returnType81, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemDirectory) objArr[0]).validatePath();
                            return Unit.INSTANCE;
                        }
                    }));
                    AsyncFunctionBuilder AsyncFunction6 = classComponentBuilder21.AsyncFunction("copy");
                    String name6 = AsyncFunction6.getName();
                    TypeConverterProvider converters35 = AsyncFunction6.getConverters();
                    AnyType[] anyTypeArr50 = new AnyType[3];
                    AnyType anyType69 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType69 == null) {
                        try {
                            Result.Companion companion125 = Result.INSTANCE;
                            m1873constructorimpl63 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th63) {
                            Result.Companion companion126 = Result.INSTANCE;
                            m1873constructorimpl63 = Result.m1873constructorimpl(ResultKt.createFailure(th63));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl63)) {
                            m1873constructorimpl63 = null;
                        }
                        TypeDescriptor typeDescriptor63 = (TypeDescriptor) m1873constructorimpl63;
                        if (typeDescriptor63 == null) {
                            typeDescriptor63 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType69 = new AnyType(typeDescriptor63, converters35);
                    }
                    anyTypeArr50[0] = anyType69;
                    AnyType anyType70 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType70 == null) {
                        try {
                            Result.Companion companion127 = Result.INSTANCE;
                            m1873constructorimpl64 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th64) {
                            Result.Companion companion128 = Result.INSTANCE;
                            m1873constructorimpl64 = Result.m1873constructorimpl(ResultKt.createFailure(th64));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl64)) {
                            m1873constructorimpl64 = null;
                        }
                        TypeDescriptor typeDescriptor64 = (TypeDescriptor) m1873constructorimpl64;
                        if (typeDescriptor64 == null) {
                            typeDescriptor64 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType70 = new AnyType(typeDescriptor64, converters35);
                    }
                    anyTypeArr50[1] = anyType70;
                    AnyType anyType71 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType71 == null) {
                        try {
                            Result.Companion companion129 = Result.INSTANCE;
                            m1873constructorimpl65 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
                                }
                            }));
                        } catch (Throwable th65) {
                            Result.Companion companion130 = Result.INSTANCE;
                            m1873constructorimpl65 = Result.m1873constructorimpl(ResultKt.createFailure(th65));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl65)) {
                            m1873constructorimpl65 = null;
                        }
                        TypeDescriptor typeDescriptor65 = (TypeDescriptor) m1873constructorimpl65;
                        if (typeDescriptor65 == null) {
                            typeDescriptor65 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType71 = new AnyType(typeDescriptor65, converters35);
                    }
                    anyTypeArr50[2] = anyType71;
                    AsyncFunction6.setAsyncFunctionComponent(new SuspendFunctionComponent(name6, anyTypeArr50, new FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$4(null)));
                    ClassComponentBuilder classComponentBuilder28 = classComponentBuilder21;
                    TypeConverterProvider converters36 = classComponentBuilder28.getConverters();
                    AnyType[] anyTypeArr51 = new AnyType[3];
                    AnyType anyType72 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType72 == null) {
                        try {
                            Result.Companion companion131 = Result.INSTANCE;
                            m1873constructorimpl66 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$17
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th66) {
                            Result.Companion companion132 = Result.INSTANCE;
                            m1873constructorimpl66 = Result.m1873constructorimpl(ResultKt.createFailure(th66));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl66)) {
                            m1873constructorimpl66 = null;
                        }
                        TypeDescriptor typeDescriptor66 = (TypeDescriptor) m1873constructorimpl66;
                        if (typeDescriptor66 == null) {
                            typeDescriptor66 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType72 = new AnyType(typeDescriptor66, converters36);
                    }
                    anyTypeArr51[0] = anyType72;
                    AnyType anyType73 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType73 == null) {
                        try {
                            Result.Companion companion133 = Result.INSTANCE;
                            m1873constructorimpl67 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$18
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th67) {
                            Result.Companion companion134 = Result.INSTANCE;
                            m1873constructorimpl67 = Result.m1873constructorimpl(ResultKt.createFailure(th67));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl67)) {
                            m1873constructorimpl67 = null;
                        }
                        TypeDescriptor typeDescriptor67 = (TypeDescriptor) m1873constructorimpl67;
                        if (typeDescriptor67 == null) {
                            typeDescriptor67 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType73 = new AnyType(typeDescriptor67, converters36);
                    }
                    anyTypeArr51[1] = anyType73;
                    AnyType anyType74 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType74 == null) {
                        try {
                            Result.Companion companion135 = Result.INSTANCE;
                            m1873constructorimpl68 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$19
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
                                }
                            }));
                        } catch (Throwable th68) {
                            Result.Companion companion136 = Result.INSTANCE;
                            m1873constructorimpl68 = Result.m1873constructorimpl(ResultKt.createFailure(th68));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl68)) {
                            m1873constructorimpl68 = null;
                        }
                        TypeDescriptor typeDescriptor68 = (TypeDescriptor) m1873constructorimpl68;
                        if (typeDescriptor68 == null) {
                            typeDescriptor68 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType74 = new AnyType(typeDescriptor68, converters36);
                    }
                    anyTypeArr51[2] = anyType74;
                    ReturnTypeProvider returnTypeProvider43 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType83 = returnTypeProvider43.getTypes().get(Unit.class);
                    if (returnType83 == null) {
                        JSTypeConverter<?> directConverter42 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter42 == null) {
                            directConverter42 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType84 = new ReturnType(directConverter42);
                        returnTypeProvider43.getTypes().put(Unit.class, returnType84);
                        returnType83 = returnType84;
                    }
                    classComponentBuilder28.getSyncFunctions().put("copySync", new SyncFunctionComponent("copySync", anyTypeArr51, returnType83, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj2;
                            BuildersKt__BuildersKt.runBlocking$default(null, new FileSystemModule$definition$1$14$10$1(fileSystemDirectory, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
                            return Unit.INSTANCE;
                        }
                    }));
                    AsyncFunctionBuilder AsyncFunction7 = classComponentBuilder21.AsyncFunction("move");
                    String name7 = AsyncFunction7.getName();
                    TypeConverterProvider converters37 = AsyncFunction7.getConverters();
                    AnyType[] anyTypeArr52 = new AnyType[3];
                    AnyType anyType75 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType75 == null) {
                        try {
                            Result.Companion companion137 = Result.INSTANCE;
                            m1873constructorimpl69 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th69) {
                            Result.Companion companion138 = Result.INSTANCE;
                            m1873constructorimpl69 = Result.m1873constructorimpl(ResultKt.createFailure(th69));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl69)) {
                            m1873constructorimpl69 = null;
                        }
                        TypeDescriptor typeDescriptor69 = (TypeDescriptor) m1873constructorimpl69;
                        if (typeDescriptor69 == null) {
                            typeDescriptor69 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType75 = new AnyType(typeDescriptor69, converters37);
                    }
                    anyTypeArr52[0] = anyType75;
                    AnyType anyType76 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType76 == null) {
                        try {
                            Result.Companion companion139 = Result.INSTANCE;
                            m1873constructorimpl70 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$6
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th70) {
                            Result.Companion companion140 = Result.INSTANCE;
                            m1873constructorimpl70 = Result.m1873constructorimpl(ResultKt.createFailure(th70));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl70)) {
                            m1873constructorimpl70 = null;
                        }
                        TypeDescriptor typeDescriptor70 = (TypeDescriptor) m1873constructorimpl70;
                        if (typeDescriptor70 == null) {
                            typeDescriptor70 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType76 = new AnyType(typeDescriptor70, converters37);
                    }
                    anyTypeArr52[1] = anyType76;
                    AnyType anyType77 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType77 == null) {
                        try {
                            Result.Companion companion141 = Result.INSTANCE;
                            m1873constructorimpl71 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$7
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
                                }
                            }));
                        } catch (Throwable th71) {
                            Result.Companion companion142 = Result.INSTANCE;
                            m1873constructorimpl71 = Result.m1873constructorimpl(ResultKt.createFailure(th71));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl71)) {
                            m1873constructorimpl71 = null;
                        }
                        TypeDescriptor typeDescriptor71 = (TypeDescriptor) m1873constructorimpl71;
                        if (typeDescriptor71 == null) {
                            typeDescriptor71 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType77 = new AnyType(typeDescriptor71, converters37);
                    }
                    anyTypeArr52[2] = anyType77;
                    AsyncFunction7.setAsyncFunctionComponent(new SuspendFunctionComponent(name7, anyTypeArr52, new FileSystemModule$definition$lambda$79$lambda$64$$inlined$Coroutine$8(null)));
                    ClassComponentBuilder classComponentBuilder29 = classComponentBuilder21;
                    TypeConverterProvider converters38 = classComponentBuilder29.getConverters();
                    AnyType[] anyTypeArr53 = new AnyType[3];
                    AnyType anyType78 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType78 == null) {
                        try {
                            Result.Companion companion143 = Result.INSTANCE;
                            m1873constructorimpl72 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$21
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th72) {
                            Result.Companion companion144 = Result.INSTANCE;
                            m1873constructorimpl72 = Result.m1873constructorimpl(ResultKt.createFailure(th72));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl72)) {
                            m1873constructorimpl72 = null;
                        }
                        TypeDescriptor typeDescriptor72 = (TypeDescriptor) m1873constructorimpl72;
                        if (typeDescriptor72 == null) {
                            typeDescriptor72 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType78 = new AnyType(typeDescriptor72, converters38);
                    }
                    anyTypeArr53[0] = anyType78;
                    AnyType anyType79 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType79 == null) {
                        try {
                            Result.Companion companion145 = Result.INSTANCE;
                            m1873constructorimpl73 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$22
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th73) {
                            Result.Companion companion146 = Result.INSTANCE;
                            m1873constructorimpl73 = Result.m1873constructorimpl(ResultKt.createFailure(th73));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl73)) {
                            m1873constructorimpl73 = null;
                        }
                        TypeDescriptor typeDescriptor73 = (TypeDescriptor) m1873constructorimpl73;
                        if (typeDescriptor73 == null) {
                            typeDescriptor73 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType79 = new AnyType(typeDescriptor73, converters38);
                    }
                    anyTypeArr53[1] = anyType79;
                    AnyType anyType80 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocationOptions.class), true));
                    if (anyType80 == null) {
                        try {
                            Result.Companion companion147 = Result.INSTANCE;
                            m1873constructorimpl74 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(RelocationOptions.class, true, RelocationOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$23
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(RelocationOptions.class);
                                }
                            }));
                        } catch (Throwable th74) {
                            Result.Companion companion148 = Result.INSTANCE;
                            m1873constructorimpl74 = Result.m1873constructorimpl(ResultKt.createFailure(th74));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl74)) {
                            m1873constructorimpl74 = null;
                        }
                        TypeDescriptor typeDescriptor74 = (TypeDescriptor) m1873constructorimpl74;
                        if (typeDescriptor74 == null) {
                            typeDescriptor74 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(RelocationOptions.class));
                        }
                        anyType80 = new AnyType(typeDescriptor74, converters38);
                    }
                    anyTypeArr53[2] = anyType80;
                    ReturnTypeProvider returnTypeProvider44 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType85 = returnTypeProvider44.getTypes().get(Unit.class);
                    if (returnType85 == null) {
                        JSTypeConverter<?> directConverter43 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter43 == null) {
                            directConverter43 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType86 = new ReturnType(directConverter43);
                        returnTypeProvider44.getTypes().put(Unit.class, returnType86);
                        returnType85 = returnType86;
                    }
                    classComponentBuilder29.getSyncFunctions().put("moveSync", new SyncFunctionComponent("moveSync", anyTypeArr53, returnType85, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj2;
                            BuildersKt__BuildersKt.runBlocking$default(null, new FileSystemModule$definition$1$14$12$1(fileSystemDirectory, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder30 = classComponentBuilder21;
                    TypeConverterProvider converters39 = classComponentBuilder30.getConverters();
                    AnyType[] anyTypeArr54 = new AnyType[2];
                    AnyType anyType81 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType81 == null) {
                        try {
                            Result.Companion companion149 = Result.INSTANCE;
                            m1873constructorimpl75 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$25
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th75) {
                            Result.Companion companion150 = Result.INSTANCE;
                            m1873constructorimpl75 = Result.m1873constructorimpl(ResultKt.createFailure(th75));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl75)) {
                            m1873constructorimpl75 = null;
                        }
                        TypeDescriptor typeDescriptor75 = (TypeDescriptor) m1873constructorimpl75;
                        if (typeDescriptor75 == null) {
                            typeDescriptor75 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType81 = new AnyType(typeDescriptor75, converters39);
                    }
                    anyTypeArr54[0] = anyType81;
                    AnyType anyType82 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType82 == null) {
                        try {
                            Result.Companion companion151 = Result.INSTANCE;
                            m1873constructorimpl76 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$26
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th76) {
                            Result.Companion companion152 = Result.INSTANCE;
                            m1873constructorimpl76 = Result.m1873constructorimpl(ResultKt.createFailure(th76));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl76)) {
                            m1873constructorimpl76 = null;
                        }
                        TypeDescriptor typeDescriptor76 = (TypeDescriptor) m1873constructorimpl76;
                        if (typeDescriptor76 == null) {
                            typeDescriptor76 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType82 = new AnyType(typeDescriptor76, converters39);
                    }
                    anyTypeArr54[1] = anyType82;
                    ReturnTypeProvider returnTypeProvider45 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType87 = returnTypeProvider45.getTypes().get(Unit.class);
                    if (returnType87 == null) {
                        JSTypeConverter<?> directConverter44 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter44 == null) {
                            directConverter44 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType88 = new ReturnType(directConverter44);
                        returnTypeProvider45.getTypes().put(Unit.class, returnType88);
                        returnType87 = returnType88;
                    }
                    classComponentBuilder30.getSyncFunctions().put("rename", new SyncFunctionComponent("rename", anyTypeArr54, returnType87, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$27
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemDirectory) objArr[0]).rename((String) objArr[1]);
                            return Unit.INSTANCE;
                        }
                    }));
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis13 = new PropertyComponentBuilderWithThis(classComponentBuilder21.getOwnerType().getTypeDescriptor(), ShareConstants.MEDIA_URI);
                    AnyType[] anyTypeArr55 = {new AnyType(propertyComponentBuilderWithThis13.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider46 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType89 = returnTypeProvider46.getTypes().get(String.class);
                    if (returnType89 == null) {
                        JSTypeConverter<?> directConverter45 = ReturnTypeKt.getDirectConverter(String.class);
                        if (directConverter45 == null) {
                            directConverter45 = ReturnTypeKt.getIndirectConverter(String.class, null);
                        }
                        ReturnType returnType90 = new ReturnType(directConverter45);
                        returnTypeProvider46.getTypes().put(String.class, returnType90);
                        returnType89 = returnType90;
                    }
                    SyncFunctionComponent syncFunctionComponent14 = new SyncFunctionComponent("get", anyTypeArr55, returnType89, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Property$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return ((FileSystemDirectory) it[0]).asString();
                        }
                    });
                    syncFunctionComponent14.setOwnerType(propertyComponentBuilderWithThis13.getThisType());
                    syncFunctionComponent14.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis13.setGetter(syncFunctionComponent14);
                    classComponentBuilder21.getProperties().put(ShareConstants.MEDIA_URI, propertyComponentBuilderWithThis13);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis14 = new PropertyComponentBuilderWithThis(classComponentBuilder21.getOwnerType().getTypeDescriptor(), RRWebVideoEvent.JsonKeys.SIZE);
                    AnyType[] anyTypeArr56 = {new AnyType(propertyComponentBuilderWithThis14.getThisType(), null, 2, null)};
                    ReturnTypeProvider returnTypeProvider47 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType91 = returnTypeProvider47.getTypes().get(Long.class);
                    if (returnType91 == null) {
                        JSTypeConverter<?> directConverter46 = ReturnTypeKt.getDirectConverter(Long.class);
                        if (directConverter46 == null) {
                            directConverter46 = ReturnTypeKt.getIndirectConverter(Long.class, null);
                        }
                        ReturnType returnType92 = new ReturnType(directConverter46);
                        returnTypeProvider47.getTypes().put(Long.class, returnType92);
                        returnType91 = returnType92;
                    }
                    SyncFunctionComponent syncFunctionComponent15 = new SyncFunctionComponent("get", anyTypeArr56, returnType91, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Property$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Long.valueOf(((FileSystemDirectory) it[0]).getSize());
                        }
                    });
                    syncFunctionComponent15.setOwnerType(propertyComponentBuilderWithThis14.getThisType());
                    syncFunctionComponent15.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis14.setGetter(syncFunctionComponent15);
                    classComponentBuilder21.getProperties().put(RRWebVideoEvent.JsonKeys.SIZE, propertyComponentBuilderWithThis14);
                    ClassComponentBuilder classComponentBuilder31 = classComponentBuilder21;
                    TypeConverterProvider converters40 = classComponentBuilder31.getConverters();
                    AnyType[] anyTypeArr57 = new AnyType[1];
                    AnyType anyType83 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDirectory.class), false));
                    if (anyType83 == null) {
                        try {
                            Result.Companion companion153 = Result.INSTANCE;
                            m1873constructorimpl77 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDirectory.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$28
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDirectory.class);
                                }
                            }));
                        } catch (Throwable th77) {
                            Result.Companion companion154 = Result.INSTANCE;
                            m1873constructorimpl77 = Result.m1873constructorimpl(ResultKt.createFailure(th77));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl77)) {
                            m1873constructorimpl77 = null;
                        }
                        TypeDescriptor typeDescriptor77 = (TypeDescriptor) m1873constructorimpl77;
                        if (typeDescriptor77 == null) {
                            typeDescriptor77 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDirectory.class));
                        }
                        anyType83 = new AnyType(typeDescriptor77, converters40);
                    }
                    anyTypeArr57[0] = anyType83;
                    ReturnTypeProvider returnTypeProvider48 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType93 = returnTypeProvider48.getTypes().get(List.class);
                    if (returnType93 == null) {
                        JSTypeConverter<?> directConverter47 = ReturnTypeKt.getDirectConverter(List.class);
                        if (directConverter47 == null) {
                            directConverter47 = ReturnTypeKt.getIndirectConverter(List.class, null);
                        }
                        ReturnType returnType94 = new ReturnType(directConverter47);
                        returnTypeProvider48.getTypes().put(List.class, returnType94);
                        returnType93 = returnType94;
                    }
                    classComponentBuilder31.getSyncFunctions().put("listAsRecords", new SyncFunctionComponent("listAsRecords", anyTypeArr57, returnType93, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$64$$inlined$Function$29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemDirectory) objArr[0]).listAsRecords();
                        }
                    }));
                    moduleDefinitionBuilder8.getClassData().add(classComponentBuilder21.buildClass());
                    ModuleDefinitionBuilder moduleDefinitionBuilder9 = moduleDefinitionBuilder;
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(FileSystemUploadTask.class);
                    Module module4 = moduleDefinitionBuilder9.getModule();
                    if (module4 == null) {
                        throw new IllegalArgumentException(obj.toString());
                    }
                    AppContext appContext4 = module4.getAppContext();
                    String simpleName4 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass4).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                    AnyType anyType84 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemUploadTask.class), false));
                    if (anyType84 != null) {
                        anyType4 = anyType84;
                    } else {
                        try {
                            Result.Companion companion155 = Result.INSTANCE;
                            m1873constructorimpl78 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemUploadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$4
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemUploadTask.class);
                                }
                            }));
                        } catch (Throwable th78) {
                            Result.Companion companion156 = Result.INSTANCE;
                            m1873constructorimpl78 = Result.m1873constructorimpl(ResultKt.createFailure(th78));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl78)) {
                            m1873constructorimpl78 = null;
                        }
                        TypeDescriptor typeDescriptor78 = (TypeDescriptor) m1873constructorimpl78;
                        if (typeDescriptor78 == null) {
                            typeDescriptor78 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemUploadTask.class));
                        }
                        anyType4 = new AnyType(typeDescriptor78, null);
                    }
                    ClassComponentBuilder classComponentBuilder32 = new ClassComponentBuilder(appContext4, simpleName4, orCreateKotlinClass4, anyType4, moduleDefinitionBuilder9.getConverters());
                    AnyType[] anyTypeArr58 = new AnyType[0];
                    ReturnTypeProvider returnTypeProvider49 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType95 = returnTypeProvider49.getTypes().get(Object.class);
                    if (returnType95 == null) {
                        JSTypeConverter<?> directConverter48 = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter48 == null) {
                            directConverter48 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                        }
                        ReturnType returnType96 = new ReturnType(directConverter48);
                        returnTypeProvider49.getTypes().put(Object.class, returnType96);
                        returnType95 = returnType96;
                    }
                    classComponentBuilder32.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr58, returnType95, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Constructor$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return new FileSystemUploadTask();
                        }
                    }));
                    classComponentBuilder32.Events("progress");
                    AsyncFunctionBuilder AsyncFunction8 = classComponentBuilder32.AsyncFunction("start");
                    String name8 = AsyncFunction8.getName();
                    TypeConverterProvider converters41 = AsyncFunction8.getConverters();
                    AnyType[] anyTypeArr59 = new AnyType[4];
                    AnyType anyType85 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemUploadTask.class), false));
                    if (anyType85 == null) {
                        try {
                            Result.Companion companion157 = Result.INSTANCE;
                            m1873constructorimpl79 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemUploadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Coroutine$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemUploadTask.class);
                                }
                            }));
                        } catch (Throwable th79) {
                            Result.Companion companion158 = Result.INSTANCE;
                            m1873constructorimpl79 = Result.m1873constructorimpl(ResultKt.createFailure(th79));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl79)) {
                            m1873constructorimpl79 = null;
                        }
                        TypeDescriptor typeDescriptor79 = (TypeDescriptor) m1873constructorimpl79;
                        if (typeDescriptor79 == null) {
                            typeDescriptor79 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemUploadTask.class));
                        }
                        anyType85 = new AnyType(typeDescriptor79, converters41);
                    }
                    anyTypeArr59[0] = anyType85;
                    AnyType anyType86 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType86 == null) {
                        try {
                            Result.Companion companion159 = Result.INSTANCE;
                            m1873constructorimpl80 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Coroutine$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th80) {
                            Result.Companion companion160 = Result.INSTANCE;
                            m1873constructorimpl80 = Result.m1873constructorimpl(ResultKt.createFailure(th80));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl80)) {
                            m1873constructorimpl80 = null;
                        }
                        TypeDescriptor typeDescriptor80 = (TypeDescriptor) m1873constructorimpl80;
                        if (typeDescriptor80 == null) {
                            typeDescriptor80 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType86 = new AnyType(typeDescriptor80, converters41);
                    }
                    anyTypeArr59[1] = anyType86;
                    AnyType anyType87 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemFile.class), false));
                    if (anyType87 == null) {
                        try {
                            Result.Companion companion161 = Result.INSTANCE;
                            m1873constructorimpl81 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemFile.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Coroutine$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemFile.class);
                                }
                            }));
                        } catch (Throwable th81) {
                            Result.Companion companion162 = Result.INSTANCE;
                            m1873constructorimpl81 = Result.m1873constructorimpl(ResultKt.createFailure(th81));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl81)) {
                            m1873constructorimpl81 = null;
                        }
                        TypeDescriptor typeDescriptor81 = (TypeDescriptor) m1873constructorimpl81;
                        if (typeDescriptor81 == null) {
                            typeDescriptor81 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemFile.class));
                        }
                        anyType87 = new AnyType(typeDescriptor81, converters41);
                    }
                    anyTypeArr59[2] = anyType87;
                    AnyType anyType88 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(UploadTaskOptions.class), false));
                    if (anyType88 == null) {
                        try {
                            Result.Companion companion163 = Result.INSTANCE;
                            m1873constructorimpl82 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(UploadTaskOptions.class, false, UploadTaskOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Coroutine$4
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(UploadTaskOptions.class);
                                }
                            }));
                        } catch (Throwable th82) {
                            Result.Companion companion164 = Result.INSTANCE;
                            m1873constructorimpl82 = Result.m1873constructorimpl(ResultKt.createFailure(th82));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl82)) {
                            m1873constructorimpl82 = null;
                        }
                        TypeDescriptor typeDescriptor82 = (TypeDescriptor) m1873constructorimpl82;
                        if (typeDescriptor82 == null) {
                            typeDescriptor82 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(UploadTaskOptions.class));
                        }
                        anyType88 = new AnyType(typeDescriptor82, converters41);
                    }
                    anyTypeArr59[3] = anyType88;
                    AsyncFunction8.setAsyncFunctionComponent(new SuspendFunctionComponent(name8, anyTypeArr59, new FileSystemModule$definition$lambda$79$lambda$68$$inlined$Coroutine$5(null)));
                    ClassComponentBuilder classComponentBuilder33 = classComponentBuilder32;
                    TypeConverterProvider converters42 = classComponentBuilder33.getConverters();
                    AnyType[] anyTypeArr60 = new AnyType[1];
                    AnyType anyType89 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemUploadTask.class), false));
                    if (anyType89 == null) {
                        try {
                            Result.Companion companion165 = Result.INSTANCE;
                            m1873constructorimpl83 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemUploadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Function$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemUploadTask.class);
                                }
                            }));
                        } catch (Throwable th83) {
                            Result.Companion companion166 = Result.INSTANCE;
                            m1873constructorimpl83 = Result.m1873constructorimpl(ResultKt.createFailure(th83));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl83)) {
                            m1873constructorimpl83 = null;
                        }
                        TypeDescriptor typeDescriptor83 = (TypeDescriptor) m1873constructorimpl83;
                        if (typeDescriptor83 == null) {
                            typeDescriptor83 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemUploadTask.class));
                        }
                        anyType89 = new AnyType(typeDescriptor83, converters42);
                    }
                    anyTypeArr60[0] = anyType89;
                    ReturnTypeProvider returnTypeProvider50 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType97 = returnTypeProvider50.getTypes().get(Unit.class);
                    if (returnType97 == null) {
                        JSTypeConverter<?> directConverter49 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter49 == null) {
                            directConverter49 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType98 = new ReturnType(directConverter49);
                        returnTypeProvider50.getTypes().put(Unit.class, returnType98);
                        returnType97 = returnType98;
                    }
                    classComponentBuilder33.getSyncFunctions().put("cancel", new SyncFunctionComponent("cancel", anyTypeArr60, returnType97, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$68$$inlined$Function$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemUploadTask) objArr[0]).cancel();
                            return Unit.INSTANCE;
                        }
                    }));
                    moduleDefinitionBuilder9.getClassData().add(classComponentBuilder32.buildClass());
                    ModuleDefinitionBuilder moduleDefinitionBuilder10 = moduleDefinitionBuilder;
                    KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class);
                    Module module5 = moduleDefinitionBuilder10.getModule();
                    if (module5 == null) {
                        throw new IllegalArgumentException(obj.toString());
                    }
                    AppContext appContext5 = module5.getAppContext();
                    String simpleName5 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass5).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                    AnyType anyType90 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class), false));
                    if (anyType90 != null) {
                        anyType5 = anyType90;
                    } else {
                        try {
                            Result.Companion companion167 = Result.INSTANCE;
                            m1873constructorimpl84 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDownloadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$5
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDownloadTask.class);
                                }
                            }));
                        } catch (Throwable th84) {
                            Result.Companion companion168 = Result.INSTANCE;
                            m1873constructorimpl84 = Result.m1873constructorimpl(ResultKt.createFailure(th84));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl84)) {
                            m1873constructorimpl84 = null;
                        }
                        TypeDescriptor typeDescriptor84 = (TypeDescriptor) m1873constructorimpl84;
                        if (typeDescriptor84 == null) {
                            typeDescriptor84 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDownloadTask.class));
                        }
                        anyType5 = new AnyType(typeDescriptor84, null);
                    }
                    ClassComponentBuilder classComponentBuilder34 = new ClassComponentBuilder(appContext5, simpleName5, orCreateKotlinClass5, anyType5, moduleDefinitionBuilder10.getConverters());
                    AnyType[] anyTypeArr61 = new AnyType[0];
                    ReturnTypeProvider returnTypeProvider51 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType99 = returnTypeProvider51.getTypes().get(Object.class);
                    if (returnType99 == null) {
                        JSTypeConverter<?> directConverter50 = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter50 == null) {
                            directConverter50 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                        }
                        ReturnType returnType100 = new ReturnType(directConverter50);
                        returnTypeProvider51.getTypes().put(Object.class, returnType100);
                        returnType99 = returnType100;
                    }
                    classComponentBuilder34.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr61, returnType99, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Constructor$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return new FileSystemDownloadTask();
                        }
                    }));
                    classComponentBuilder34.Events("progress");
                    AsyncFunctionBuilder AsyncFunction9 = classComponentBuilder34.AsyncFunction("start");
                    String name9 = AsyncFunction9.getName();
                    TypeConverterProvider converters43 = AsyncFunction9.getConverters();
                    AnyType[] anyTypeArr62 = new AnyType[4];
                    AnyType anyType91 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class), false));
                    if (anyType91 == null) {
                        try {
                            Result.Companion companion169 = Result.INSTANCE;
                            m1873constructorimpl85 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDownloadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDownloadTask.class);
                                }
                            }));
                        } catch (Throwable th85) {
                            Result.Companion companion170 = Result.INSTANCE;
                            m1873constructorimpl85 = Result.m1873constructorimpl(ResultKt.createFailure(th85));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl85)) {
                            m1873constructorimpl85 = null;
                        }
                        TypeDescriptor typeDescriptor85 = (TypeDescriptor) m1873constructorimpl85;
                        if (typeDescriptor85 == null) {
                            typeDescriptor85 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDownloadTask.class));
                        }
                        anyType91 = new AnyType(typeDescriptor85, converters43);
                    }
                    anyTypeArr62[0] = anyType91;
                    AnyType anyType92 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URI.class), false));
                    if (anyType92 == null) {
                        try {
                            Result.Companion companion171 = Result.INSTANCE;
                            m1873constructorimpl86 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(URI.class);
                                }
                            }));
                        } catch (Throwable th86) {
                            Result.Companion companion172 = Result.INSTANCE;
                            m1873constructorimpl86 = Result.m1873constructorimpl(ResultKt.createFailure(th86));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl86)) {
                            m1873constructorimpl86 = null;
                        }
                        TypeDescriptor typeDescriptor86 = (TypeDescriptor) m1873constructorimpl86;
                        if (typeDescriptor86 == null) {
                            typeDescriptor86 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
                        }
                        anyType92 = new AnyType(typeDescriptor86, converters43);
                    }
                    anyTypeArr62[1] = anyType92;
                    AnyType anyType93 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType93 == null) {
                        try {
                            Result.Companion companion173 = Result.INSTANCE;
                            m1873constructorimpl87 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th87) {
                            Result.Companion companion174 = Result.INSTANCE;
                            m1873constructorimpl87 = Result.m1873constructorimpl(ResultKt.createFailure(th87));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl87)) {
                            m1873constructorimpl87 = null;
                        }
                        TypeDescriptor typeDescriptor87 = (TypeDescriptor) m1873constructorimpl87;
                        if (typeDescriptor87 == null) {
                            typeDescriptor87 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType93 = new AnyType(typeDescriptor87, converters43);
                    }
                    anyTypeArr62[2] = anyType93;
                    AnyType anyType94 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DownloadTaskOptions.class), true));
                    if (anyType94 == null) {
                        try {
                            Result.Companion companion175 = Result.INSTANCE;
                            m1873constructorimpl88 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(DownloadTaskOptions.class, true, DownloadTaskOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$4
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(DownloadTaskOptions.class);
                                }
                            }));
                        } catch (Throwable th88) {
                            Result.Companion companion176 = Result.INSTANCE;
                            m1873constructorimpl88 = Result.m1873constructorimpl(ResultKt.createFailure(th88));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl88)) {
                            m1873constructorimpl88 = null;
                        }
                        TypeDescriptor typeDescriptor88 = (TypeDescriptor) m1873constructorimpl88;
                        if (typeDescriptor88 == null) {
                            typeDescriptor88 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(DownloadTaskOptions.class));
                        }
                        anyType94 = new AnyType(typeDescriptor88, converters43);
                    }
                    anyTypeArr62[3] = anyType94;
                    AsyncFunction9.setAsyncFunctionComponent(new SuspendFunctionComponent(name9, anyTypeArr62, new FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$5(null)));
                    ClassComponentBuilder classComponentBuilder35 = classComponentBuilder34;
                    TypeConverterProvider converters44 = classComponentBuilder35.getConverters();
                    AnyType[] anyTypeArr63 = new AnyType[1];
                    AnyType anyType95 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class), false));
                    if (anyType95 == null) {
                        try {
                            Result.Companion companion177 = Result.INSTANCE;
                            m1873constructorimpl89 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDownloadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Function$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDownloadTask.class);
                                }
                            }));
                        } catch (Throwable th89) {
                            Result.Companion companion178 = Result.INSTANCE;
                            m1873constructorimpl89 = Result.m1873constructorimpl(ResultKt.createFailure(th89));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl89)) {
                            m1873constructorimpl89 = null;
                        }
                        TypeDescriptor typeDescriptor89 = (TypeDescriptor) m1873constructorimpl89;
                        if (typeDescriptor89 == null) {
                            typeDescriptor89 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDownloadTask.class));
                        }
                        anyType95 = new AnyType(typeDescriptor89, converters44);
                    }
                    anyTypeArr63[0] = anyType95;
                    ReturnTypeProvider returnTypeProvider52 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType101 = returnTypeProvider52.getTypes().get(Map.class);
                    if (returnType101 == null) {
                        JSTypeConverter<?> directConverter51 = ReturnTypeKt.getDirectConverter(Map.class);
                        if (directConverter51 == null) {
                            directConverter51 = ReturnTypeKt.getIndirectConverter(Map.class, null);
                        }
                        ReturnType returnType102 = new ReturnType(directConverter51);
                        returnTypeProvider52.getTypes().put(Map.class, returnType102);
                        returnType101 = returnType102;
                    }
                    classComponentBuilder35.getSyncFunctions().put("pause", new SyncFunctionComponent("pause", anyTypeArr63, returnType101, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Function$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return ((FileSystemDownloadTask) objArr[0]).pause();
                        }
                    }));
                    AsyncFunctionBuilder AsyncFunction10 = classComponentBuilder34.AsyncFunction("resume");
                    String name10 = AsyncFunction10.getName();
                    TypeConverterProvider converters45 = AsyncFunction10.getConverters();
                    AnyType[] anyTypeArr64 = new AnyType[5];
                    AnyType anyType96 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class), false));
                    if (anyType96 == null) {
                        try {
                            Result.Companion companion179 = Result.INSTANCE;
                            m1873constructorimpl90 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDownloadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$6
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDownloadTask.class);
                                }
                            }));
                        } catch (Throwable th90) {
                            Result.Companion companion180 = Result.INSTANCE;
                            m1873constructorimpl90 = Result.m1873constructorimpl(ResultKt.createFailure(th90));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl90)) {
                            m1873constructorimpl90 = null;
                        }
                        TypeDescriptor typeDescriptor90 = (TypeDescriptor) m1873constructorimpl90;
                        if (typeDescriptor90 == null) {
                            typeDescriptor90 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDownloadTask.class));
                        }
                        anyType96 = new AnyType(typeDescriptor90, converters45);
                    }
                    anyTypeArr64[0] = anyType96;
                    AnyType anyType97 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URI.class), false));
                    if (anyType97 == null) {
                        try {
                            Result.Companion companion181 = Result.INSTANCE;
                            m1873constructorimpl91 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$7
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(URI.class);
                                }
                            }));
                        } catch (Throwable th91) {
                            Result.Companion companion182 = Result.INSTANCE;
                            m1873constructorimpl91 = Result.m1873constructorimpl(ResultKt.createFailure(th91));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl91)) {
                            m1873constructorimpl91 = null;
                        }
                        TypeDescriptor typeDescriptor91 = (TypeDescriptor) m1873constructorimpl91;
                        if (typeDescriptor91 == null) {
                            typeDescriptor91 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
                        }
                        anyType97 = new AnyType(typeDescriptor91, converters45);
                    }
                    anyTypeArr64[1] = anyType97;
                    AnyType anyType98 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemPath.class), false));
                    if (anyType98 == null) {
                        try {
                            Result.Companion companion183 = Result.INSTANCE;
                            m1873constructorimpl92 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemPath.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$8
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemPath.class);
                                }
                            }));
                        } catch (Throwable th92) {
                            Result.Companion companion184 = Result.INSTANCE;
                            m1873constructorimpl92 = Result.m1873constructorimpl(ResultKt.createFailure(th92));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl92)) {
                            m1873constructorimpl92 = null;
                        }
                        TypeDescriptor typeDescriptor92 = (TypeDescriptor) m1873constructorimpl92;
                        if (typeDescriptor92 == null) {
                            typeDescriptor92 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemPath.class));
                        }
                        anyType98 = new AnyType(typeDescriptor92, converters45);
                    }
                    anyTypeArr64[2] = anyType98;
                    AnyType anyType99 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                    if (anyType99 == null) {
                        try {
                            Result.Companion companion185 = Result.INSTANCE;
                            m1873constructorimpl93 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$9
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(String.class);
                                }
                            }));
                        } catch (Throwable th93) {
                            Result.Companion companion186 = Result.INSTANCE;
                            m1873constructorimpl93 = Result.m1873constructorimpl(ResultKt.createFailure(th93));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl93)) {
                            m1873constructorimpl93 = null;
                        }
                        TypeDescriptor typeDescriptor93 = (TypeDescriptor) m1873constructorimpl93;
                        if (typeDescriptor93 == null) {
                            typeDescriptor93 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                        }
                        anyType99 = new AnyType(typeDescriptor93, converters45);
                    }
                    anyTypeArr64[3] = anyType99;
                    AnyType anyType100 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DownloadTaskOptions.class), true));
                    if (anyType100 == null) {
                        try {
                            Result.Companion companion187 = Result.INSTANCE;
                            m1873constructorimpl94 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(DownloadTaskOptions.class, true, DownloadTaskOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$10
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(DownloadTaskOptions.class);
                                }
                            }));
                        } catch (Throwable th94) {
                            Result.Companion companion188 = Result.INSTANCE;
                            m1873constructorimpl94 = Result.m1873constructorimpl(ResultKt.createFailure(th94));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl94)) {
                            m1873constructorimpl94 = null;
                        }
                        TypeDescriptor typeDescriptor94 = (TypeDescriptor) m1873constructorimpl94;
                        if (typeDescriptor94 == null) {
                            typeDescriptor94 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(DownloadTaskOptions.class));
                        }
                        anyType100 = new AnyType(typeDescriptor94, converters45);
                    }
                    anyTypeArr64[4] = anyType100;
                    AsyncFunction10.setAsyncFunctionComponent(new SuspendFunctionComponent(name10, anyTypeArr64, new FileSystemModule$definition$lambda$79$lambda$74$$inlined$Coroutine$11(null)));
                    ClassComponentBuilder classComponentBuilder36 = classComponentBuilder34;
                    TypeConverterProvider converters46 = classComponentBuilder36.getConverters();
                    AnyType[] anyTypeArr65 = new AnyType[1];
                    AnyType anyType101 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemDownloadTask.class), false));
                    if (anyType101 == null) {
                        try {
                            Result.Companion companion189 = Result.INSTANCE;
                            m1873constructorimpl95 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemDownloadTask.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Function$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemDownloadTask.class);
                                }
                            }));
                        } catch (Throwable th95) {
                            Result.Companion companion190 = Result.INSTANCE;
                            m1873constructorimpl95 = Result.m1873constructorimpl(ResultKt.createFailure(th95));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl95)) {
                            m1873constructorimpl95 = null;
                        }
                        TypeDescriptor typeDescriptor95 = (TypeDescriptor) m1873constructorimpl95;
                        if (typeDescriptor95 == null) {
                            typeDescriptor95 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemDownloadTask.class));
                        }
                        anyType101 = new AnyType(typeDescriptor95, converters46);
                    }
                    anyTypeArr65[0] = anyType101;
                    ReturnTypeProvider returnTypeProvider53 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType103 = returnTypeProvider53.getTypes().get(Unit.class);
                    if (returnType103 == null) {
                        JSTypeConverter<?> directConverter52 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter52 == null) {
                            directConverter52 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType104 = new ReturnType(directConverter52);
                        returnTypeProvider53.getTypes().put(Unit.class, returnType104);
                        returnType103 = returnType104;
                    }
                    classComponentBuilder36.getSyncFunctions().put("cancel", new SyncFunctionComponent("cancel", anyTypeArr65, returnType103, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$74$$inlined$Function$4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemDownloadTask) objArr[0]).cancel();
                            return Unit.INSTANCE;
                        }
                    }));
                    moduleDefinitionBuilder10.getClassData().add(classComponentBuilder34.buildClass());
                    ModuleDefinitionBuilder moduleDefinitionBuilder11 = moduleDefinitionBuilder;
                    KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(FileSystemWatcher.class);
                    Module module6 = moduleDefinitionBuilder11.getModule();
                    if (module6 == null) {
                        throw new IllegalArgumentException(obj.toString());
                    }
                    AppContext appContext6 = module6.getAppContext();
                    String simpleName6 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass6).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName6, "getSimpleName(...)");
                    AnyType anyType102 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemWatcher.class), false));
                    if (anyType102 != null) {
                        anyType6 = anyType102;
                    } else {
                        try {
                            Result.Companion companion191 = Result.INSTANCE;
                            m1873constructorimpl96 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemWatcher.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$$inlined$Class$6
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemWatcher.class);
                                }
                            }));
                        } catch (Throwable th96) {
                            Result.Companion companion192 = Result.INSTANCE;
                            m1873constructorimpl96 = Result.m1873constructorimpl(ResultKt.createFailure(th96));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl96)) {
                            m1873constructorimpl96 = null;
                        }
                        TypeDescriptor typeDescriptor96 = (TypeDescriptor) m1873constructorimpl96;
                        if (typeDescriptor96 == null) {
                            typeDescriptor96 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemWatcher.class));
                        }
                        anyType6 = new AnyType(typeDescriptor96, null);
                    }
                    ClassComponentBuilder classComponentBuilder37 = new ClassComponentBuilder(appContext6, simpleName6, orCreateKotlinClass6, anyType6, moduleDefinitionBuilder11.getConverters());
                    classComponentBuilder37.Events("change");
                    TypeConverterProvider converters47 = classComponentBuilder37.getConverters();
                    AnyType[] anyTypeArr66 = new AnyType[2];
                    AnyType anyType103 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Uri.class), false));
                    if (anyType103 == null) {
                        try {
                            Result.Companion companion193 = Result.INSTANCE;
                            m1873constructorimpl97 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(Uri.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Constructor$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(Uri.class);
                                }
                            }));
                        } catch (Throwable th97) {
                            Result.Companion companion194 = Result.INSTANCE;
                            m1873constructorimpl97 = Result.m1873constructorimpl(ResultKt.createFailure(th97));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl97)) {
                            m1873constructorimpl97 = null;
                        }
                        TypeDescriptor typeDescriptor97 = (TypeDescriptor) m1873constructorimpl97;
                        if (typeDescriptor97 == null) {
                            typeDescriptor97 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(Uri.class));
                        }
                        anyType103 = new AnyType(typeDescriptor97, converters47);
                    }
                    anyTypeArr66[0] = anyType103;
                    AnyType anyType104 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(WatchOptions.class), true));
                    if (anyType104 == null) {
                        try {
                            Result.Companion companion195 = Result.INSTANCE;
                            m1873constructorimpl98 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(WatchOptions.class, true, WatchOptions.__Pika.__pika$IntrospectionData)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Constructor$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.nullableTypeOf(WatchOptions.class);
                                }
                            }));
                        } catch (Throwable th98) {
                            Result.Companion companion196 = Result.INSTANCE;
                            m1873constructorimpl98 = Result.m1873constructorimpl(ResultKt.createFailure(th98));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl98)) {
                            m1873constructorimpl98 = null;
                        }
                        TypeDescriptor typeDescriptor98 = (TypeDescriptor) m1873constructorimpl98;
                        if (typeDescriptor98 == null) {
                            typeDescriptor98 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(WatchOptions.class));
                        }
                        anyType104 = new AnyType(typeDescriptor98, converters47);
                    }
                    anyTypeArr66[1] = anyType104;
                    ReturnTypeProvider returnTypeProvider54 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType105 = returnTypeProvider54.getTypes().get(Object.class);
                    if (returnType105 == null) {
                        JSTypeConverter<?> directConverter53 = ReturnTypeKt.getDirectConverter(Object.class);
                        if (directConverter53 == null) {
                            directConverter53 = ReturnTypeKt.getIndirectConverter(Object.class, null);
                        }
                        ReturnType returnType106 = new ReturnType(directConverter53);
                        returnTypeProvider54.getTypes().put(Object.class, returnType106);
                        returnType105 = returnType106;
                    }
                    classComponentBuilder37.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr66, returnType105, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Constructor$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Object obj2 = objArr[0];
                            WatchOptions watchOptions = (WatchOptions) objArr[1];
                            return new FileSystemWatcher(FileSystemModule.this.getAppContext(), (Uri) obj2, watchOptions);
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder38 = classComponentBuilder37;
                    TypeConverterProvider converters48 = classComponentBuilder38.getConverters();
                    AnyType[] anyTypeArr67 = new AnyType[1];
                    AnyType anyType105 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemWatcher.class), false));
                    if (anyType105 == null) {
                        try {
                            Result.Companion companion197 = Result.INSTANCE;
                            m1873constructorimpl99 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemWatcher.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Function$1
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemWatcher.class);
                                }
                            }));
                        } catch (Throwable th99) {
                            Result.Companion companion198 = Result.INSTANCE;
                            m1873constructorimpl99 = Result.m1873constructorimpl(ResultKt.createFailure(th99));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl99)) {
                            m1873constructorimpl99 = null;
                        }
                        TypeDescriptor typeDescriptor99 = (TypeDescriptor) m1873constructorimpl99;
                        if (typeDescriptor99 == null) {
                            typeDescriptor99 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemWatcher.class));
                        }
                        anyType105 = new AnyType(typeDescriptor99, converters48);
                    }
                    anyTypeArr67[0] = anyType105;
                    ReturnTypeProvider returnTypeProvider55 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType107 = returnTypeProvider55.getTypes().get(Unit.class);
                    if (returnType107 == null) {
                        JSTypeConverter<?> directConverter54 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter54 == null) {
                            directConverter54 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType108 = new ReturnType(directConverter54);
                        returnTypeProvider55.getTypes().put(Unit.class, returnType108);
                        returnType107 = returnType108;
                    }
                    classComponentBuilder38.getSyncFunctions().put("start", new SyncFunctionComponent("start", anyTypeArr67, returnType107, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Function$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemWatcher) objArr[0]).start();
                            return Unit.INSTANCE;
                        }
                    }));
                    ClassComponentBuilder classComponentBuilder39 = classComponentBuilder37;
                    TypeConverterProvider converters49 = classComponentBuilder39.getConverters();
                    AnyType[] anyTypeArr68 = new AnyType[1];
                    AnyType anyType106 = AnyTypeCache.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemWatcher.class), false));
                    if (anyType106 == null) {
                        try {
                            Result.Companion companion199 = Result.INSTANCE;
                            m1873constructorimpl100 = Result.m1873constructorimpl(new TypeDescriptor(TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(FileSystemWatcher.class, false, null)), new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Function$3
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(FileSystemWatcher.class);
                                }
                            }));
                        } catch (Throwable th100) {
                            Result.Companion companion200 = Result.INSTANCE;
                            m1873constructorimpl100 = Result.m1873constructorimpl(ResultKt.createFailure(th100));
                        }
                        if (Result.m1879isFailureimpl(m1873constructorimpl100)) {
                            m1873constructorimpl100 = null;
                        }
                        TypeDescriptor typeDescriptor100 = (TypeDescriptor) m1873constructorimpl100;
                        if (typeDescriptor100 == null) {
                            typeDescriptor100 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(FileSystemWatcher.class));
                        }
                        anyType106 = new AnyType(typeDescriptor100, converters49);
                    }
                    anyTypeArr68[0] = anyType106;
                    ReturnTypeProvider returnTypeProvider56 = ReturnTypeProvider.INSTANCE;
                    ReturnType returnType109 = returnTypeProvider56.getTypes().get(Unit.class);
                    if (returnType109 == null) {
                        JSTypeConverter<?> directConverter55 = ReturnTypeKt.getDirectConverter(Unit.class);
                        if (directConverter55 == null) {
                            directConverter55 = ReturnTypeKt.getIndirectConverter(Unit.class, null);
                        }
                        ReturnType returnType110 = new ReturnType(directConverter55);
                        returnTypeProvider56.getTypes().put(Unit.class, returnType110);
                        returnType109 = returnType110;
                    }
                    classComponentBuilder39.getSyncFunctions().put("stop", new SyncFunctionComponent("stop", anyTypeArr68, returnType109, new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$79$lambda$78$$inlined$Function$4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            ((FileSystemWatcher) objArr[0]).stop();
                            return Unit.INSTANCE;
                        }
                    }));
                    moduleDefinitionBuilder11.getClassData().add(classComponentBuilder37.buildClass());
                    ModuleDefinitionData buildModule = moduleDefinitionBuilder.buildModule();
                    Trace.endSection();
                    return buildModule;
                } catch (Throwable th101) {
                    th = th101;
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th102) {
                th = th102;
            }
        } catch (Throwable th103) {
            th = th103;
            Trace.endSection();
            throw th;
        }
    }
}
