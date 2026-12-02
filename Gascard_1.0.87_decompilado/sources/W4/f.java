package W4;

import P.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final e f4960a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f4961b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f4962c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f4963d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f4964e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f4965f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f4966g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f4967h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f4968i;
    public static final e j;

    /* renamed from: k, reason: collision with root package name */
    public static final List f4969k;

    /* renamed from: l, reason: collision with root package name */
    public static final List f4970l;

    /* renamed from: m, reason: collision with root package name */
    public static final n f4971m;

    /* renamed from: n, reason: collision with root package name */
    public static final Map f4972n;

    /* JADX WARN: Type inference failed for: r3v21, types: [P.n, java.util.AbstractMap, java.util.HashMap] */
    static {
        e eVar = new e("--aot-shared-library-name=", "AOTSharedLibraryName");
        f4960a = eVar;
        e eVar2 = new e("--aot-shared-library-name=", "aot-shared-library-name", "io.flutter.embedding.engine.loader.FlutterLoader.", true);
        f4961b = eVar2;
        e eVar3 = new e("--flutter-assets-dir=", "FlutterAssetsDir");
        f4962c = eVar3;
        e eVar4 = new e("--flutter-assets-dir=", "flutter-assets-dir", "io.flutter.embedding.engine.loader.FlutterLoader.", true);
        f4963d = eVar4;
        e eVar5 = new e("--old-gen-heap-size=", "OldGenHeapSize");
        f4964e = eVar5;
        e eVar6 = new e("--enable-impeller=", "EnableImpeller");
        e eVar7 = new e("--impeller-backend=", "ImpellerBackend");
        e eVar8 = new e("--enable-dart-profiling", "EnableDartProfiling");
        e eVar9 = new e("--profile-startup", "ProfileStartup");
        e eVar10 = new e("--trace-startup", "TraceStartup");
        e eVar11 = new e("--merged-platform-ui-thread", "MergedPlatformUIThread");
        e eVar12 = new e("--vm-snapshot-data=", "VmSnapshotData");
        f4965f = eVar12;
        e eVar13 = new e("--isolate-snapshot-data=", "IsolateSnapshotData");
        f4966g = eVar13;
        e eVar14 = new e("--enable-hcpp-and-surface-control", "EnableHcpp");
        e eVar15 = new e("--enable-flutter-gpu", "EnableFlutterGPU");
        e eVar16 = new e("--impeller-lazy-shader-mode", "ImpellerLazyShaderInitialization");
        e eVar17 = new e("--impeller-antialias-lines", "ImpellerAntialiasLines");
        e eVar18 = new e("--enable-opengl-gpu-tracing", 0, "EnableOpenGLGPUTracing");
        e eVar19 = new e("--enable-vulkan-gpu-tracing", 0, "EnableVulkanGPUTracing");
        e eVar20 = new e("--skia-deterministic-rendering", 0, "SkiaDeterministicRendering");
        e eVar21 = new e("--enable-software-rendering", 0, "EnableSoftwareRendering");
        f4967h = eVar21;
        e eVar22 = new e("--use-test-fonts", 0, "UseTestFonts");
        e eVar23 = new e("--vm-service-port=", 0, "VMServicePort");
        e eVar24 = new e("--enable-vulkan-validation", 0, "EnableVulkanValidation");
        e eVar25 = new e("--test-flag", 0, "TestFlag");
        f4968i = eVar25;
        e eVar26 = new e("--leak-vm=", 0, "LeakVM");
        j = eVar26;
        e eVar27 = new e("--start-paused", 0, "StartPaused");
        e eVar28 = new e("--disable-service-auth-codes", 0, "DisableServiceAuthCodes");
        e eVar29 = new e("--endless-trace-buffer", 0, "EndlessTraceBuffer");
        e eVar30 = new e("--trace-skia", 0, "TraceSkia");
        e eVar31 = new e("--trace-skia-allowlist=", 0, "TraceSkiaAllowList");
        e eVar32 = new e("--trace-systrace", 0, "TraceSystrace");
        e eVar33 = new e("--trace-to-file=", 0, "TraceToFile");
        e eVar34 = new e("--profile-microtasks", 0, "ProfileMicrotasks");
        e eVar35 = new e("--dump-skp-on-shader-compilation", 0, "DumpSkpOnShaderCompilation");
        e eVar36 = new e("--purge-persistent-cache", 0, "PurgePersistentCache");
        e eVar37 = new e("--verbose-logging", 0, "VerboseLogging");
        e eVar38 = new e("--dart-flags=", 0, "DartFlags");
        e eVar39 = new e("--no-enable-merged-platform-ui-thread", 0, "DisableMergedPlatformUIThread");
        List<e> unmodifiableList = Collections.unmodifiableList(Arrays.asList(eVar23, eVar22, eVar21, eVar20, eVar, eVar3, eVar6, eVar7, eVar24, eVar27, eVar28, eVar29, eVar8, eVar9, eVar30, eVar31, eVar32, eVar33, eVar34, eVar35, eVar37, eVar38, eVar11, eVar39, eVar2, eVar4, eVar5, eVar12, eVar13, eVar36, eVar10, eVar26, eVar25, eVar15, eVar16, eVar17, eVar18, eVar19, eVar14));
        f4969k = unmodifiableList;
        f4970l = Collections.unmodifiableList(Arrays.asList(eVar39));
        ?? hashMap = new HashMap();
        hashMap.put(eVar2, eVar);
        hashMap.put(eVar4, eVar3);
        f4971m = hashMap;
        HashMap hashMap2 = new HashMap(unmodifiableList.size());
        HashMap hashMap3 = new HashMap(unmodifiableList.size());
        for (e eVar40 : unmodifiableList) {
            hashMap2.put(eVar40.f4957a, eVar40);
            hashMap3.put(eVar40.f4958b, eVar40);
        }
        f4972n = Collections.unmodifiableMap(hashMap2);
        Collections.unmodifiableMap(hashMap3);
    }

    public static e a(String str) {
        int indexOf = str.indexOf(61);
        if (indexOf != -1) {
            str = str.substring(0, indexOf + 1);
        }
        e eVar = (e) f4972n.get(str);
        e eVar2 = (e) f4971m.get(eVar);
        if (eVar2 != null) {
            return eVar2;
        }
        return eVar;
    }
}
