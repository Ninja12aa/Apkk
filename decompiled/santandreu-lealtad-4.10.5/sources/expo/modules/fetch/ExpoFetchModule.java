package expo.modules.fetch;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.network.CookieJarContainer;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.modules.Module;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

/* compiled from: ExpoFetchModule.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lexpo/modules/fetch/ExpoFetchModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "cookieHandler", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "getCookieHandler", "()Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "cookieHandler$delegate", "cookieJarContainer", "Lcom/facebook/react/modules/network/CookieJarContainer;", "getCookieJarContainer", "()Lcom/facebook/react/modules/network/CookieJarContainer;", "cookieJarContainer$delegate", "reactContext", "Lcom/facebook/react/bridge/ReactContext;", "getReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "moduleCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getModuleCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "moduleCoroutineScope$delegate", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "Companion", "expo_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExpoFetchModule extends Module {
    private static final String TAG = "ExpoFetchModule";

    /* renamed from: client$delegate, reason: from kotlin metadata */
    private final Lazy client = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OkHttpClient client_delegate$lambda$0;
            client_delegate$lambda$0 = ExpoFetchModule.client_delegate$lambda$0(ExpoFetchModule.this);
            return client_delegate$lambda$0;
        }
    });

    /* renamed from: cookieHandler$delegate, reason: from kotlin metadata */
    private final Lazy cookieHandler = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ForwardingCookieHandler cookieHandler_delegate$lambda$1;
            cookieHandler_delegate$lambda$1 = ExpoFetchModule.cookieHandler_delegate$lambda$1(ExpoFetchModule.this);
            return cookieHandler_delegate$lambda$1;
        }
    });

    /* renamed from: cookieJarContainer$delegate, reason: from kotlin metadata */
    private final Lazy cookieJarContainer = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CookieJarContainer cookieJarContainer_delegate$lambda$2;
            cookieJarContainer_delegate$lambda$2 = ExpoFetchModule.cookieJarContainer_delegate$lambda$2(ExpoFetchModule.this);
            return cookieJarContainer_delegate$lambda$2;
        }
    });

    /* renamed from: moduleCoroutineScope$delegate, reason: from kotlin metadata */
    private final Lazy moduleCoroutineScope = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CoroutineScope moduleCoroutineScope_delegate$lambda$3;
            moduleCoroutineScope_delegate$lambda$3 = ExpoFetchModule.moduleCoroutineScope_delegate$lambda$3(ExpoFetchModule.this);
            return moduleCoroutineScope_delegate$lambda$3;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return (OkHttpClient) this.client.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$0(ExpoFetchModule expoFetchModule) {
        return OkHttpClientProvider.createClient(expoFetchModule.getReactContext()).newBuilder().addInterceptor(new OkHttpFileUrlInterceptor(expoFetchModule.getReactContext())).addInterceptor(TransparentCompressionInterceptor.INSTANCE).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ForwardingCookieHandler cookieHandler_delegate$lambda$1(ExpoFetchModule expoFetchModule) {
        return new ForwardingCookieHandler(expoFetchModule.getReactContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForwardingCookieHandler getCookieHandler() {
        return (ForwardingCookieHandler) this.cookieHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CookieJarContainer cookieJarContainer_delegate$lambda$2(ExpoFetchModule expoFetchModule) {
        CookieJar cookieJar = expoFetchModule.getClient().cookieJar();
        Intrinsics.checkNotNull(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        return (CookieJarContainer) cookieJar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieJarContainer getCookieJarContainer() {
        return (CookieJarContainer) this.cookieJarContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReactContext getReactContext() {
        Context reactContext = getAppContext().getReactContext();
        ReactContext reactContext2 = reactContext instanceof ReactContext ? (ReactContext) reactContext : null;
        if (reactContext2 != null) {
            return reactContext2;
        }
        throw new Exceptions.ReactContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getModuleCoroutineScope() {
        return (CoroutineScope) this.moduleCoroutineScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope moduleCoroutineScope_delegate$lambda$3(ExpoFetchModule expoFetchModule) {
        return CoroutineScopeKt.CoroutineScope(expoFetchModule.getAppContext().getModulesQueue().getCoroutineContext().plus(new CoroutineName("expo.modules.fetch.CoroutineScope")));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0b3f A[Catch: all -> 0x0be1, TryCatch #1 {all -> 0x0be1, blocks: (B:3:0x0036, B:5:0x006a, B:6:0x013f, B:9:0x0171, B:12:0x01e2, B:15:0x021d, B:17:0x023a, B:18:0x02cc, B:21:0x034a, B:24:0x03aa, B:26:0x03bd, B:27:0x040c, B:30:0x0463, B:33:0x04d0, B:36:0x053d, B:39:0x05aa, B:42:0x0617, B:45:0x0684, B:48:0x0717, B:51:0x07a2, B:53:0x07d4, B:56:0x0848, B:59:0x08c0, B:62:0x08ed, B:65:0x0974, B:68:0x09da, B:71:0x0a43, B:122:0x0a88, B:125:0x0a90, B:128:0x0a9d, B:129:0x0a95, B:73:0x0aa2, B:75:0x0ac9, B:76:0x0bb3, B:80:0x0adc, B:83:0x0b4f, B:85:0x0b62, B:87:0x0b6b, B:89:0x0b73, B:90:0x0b7b, B:92:0x0b83, B:93:0x0b8b, B:95:0x0b93, B:96:0x0b9b, B:98:0x0ba3, B:99:0x0bab, B:105:0x0b31, B:108:0x0b3a, B:111:0x0b49, B:112:0x0b3f, B:116:0x0b27, B:132:0x0a7e, B:135:0x0a26, B:138:0x0a2d, B:141:0x0a3c, B:142:0x0a32, B:145:0x0a1c, B:148:0x09bd, B:151:0x09c4, B:154:0x09d3, B:155:0x09c9, B:158:0x09b3, B:161:0x0957, B:164:0x095e, B:167:0x096d, B:168:0x0963, B:171:0x094d, B:172:0x08d3, B:174:0x08d9, B:175:0x08de, B:178:0x08a3, B:181:0x08aa, B:184:0x08b9, B:185:0x08af, B:188:0x0899, B:191:0x082b, B:194:0x0832, B:197:0x0841, B:198:0x0837, B:201:0x0821, B:202:0x0bcd, B:203:0x0bd6, B:206:0x0785, B:209:0x078c, B:212:0x079b, B:213:0x0791, B:216:0x077b, B:219:0x06fa, B:222:0x0701, B:225:0x0710, B:226:0x0706, B:229:0x06f0, B:230:0x066a, B:232:0x0670, B:233:0x0675, B:234:0x05fd, B:236:0x0603, B:237:0x0608, B:238:0x0590, B:240:0x0596, B:241:0x059b, B:242:0x0523, B:244:0x0529, B:245:0x052e, B:246:0x04b6, B:248:0x04bc, B:249:0x04c1, B:250:0x0449, B:252:0x044f, B:253:0x0454, B:254:0x03c5, B:256:0x03cd, B:257:0x03d5, B:259:0x03dd, B:260:0x03e5, B:262:0x03ed, B:263:0x03f5, B:265:0x03fd, B:266:0x0405, B:269:0x038d, B:272:0x0394, B:275:0x03a3, B:276:0x0399, B:279:0x0383, B:282:0x032d, B:285:0x0334, B:288:0x0343, B:289:0x0339, B:292:0x0323, B:293:0x024c, B:298:0x029d, B:301:0x02a4, B:304:0x02b3, B:305:0x02a9, B:295:0x02bb, B:308:0x0293, B:309:0x0204, B:311:0x020a, B:312:0x020e, B:315:0x01c5, B:318:0x01cc, B:321:0x01db, B:322:0x01d1, B:325:0x01bb, B:326:0x0bd7, B:327:0x0be0, B:328:0x007c, B:349:0x00c1, B:352:0x00c8, B:355:0x00d5, B:356:0x00cd, B:330:0x00db, B:332:0x00ee, B:334:0x00f7, B:336:0x00ff, B:337:0x0107, B:339:0x010f, B:340:0x0117, B:342:0x011f, B:343:0x0127, B:345:0x012f, B:346:0x0137, B:359:0x00b7, B:190:0x0804, B:281:0x0306, B:268:0x036c, B:160:0x0930, B:218:0x06d3, B:297:0x0275, B:147:0x0996, B:348:0x009e, B:177:0x087c, B:314:0x01a0, B:205:0x075e, B:134:0x09fe, B:121:0x0a63), top: B:2:0x0036, inners: #0, #2, #3, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0b62 A[Catch: all -> 0x0be1, TryCatch #1 {all -> 0x0be1, blocks: (B:3:0x0036, B:5:0x006a, B:6:0x013f, B:9:0x0171, B:12:0x01e2, B:15:0x021d, B:17:0x023a, B:18:0x02cc, B:21:0x034a, B:24:0x03aa, B:26:0x03bd, B:27:0x040c, B:30:0x0463, B:33:0x04d0, B:36:0x053d, B:39:0x05aa, B:42:0x0617, B:45:0x0684, B:48:0x0717, B:51:0x07a2, B:53:0x07d4, B:56:0x0848, B:59:0x08c0, B:62:0x08ed, B:65:0x0974, B:68:0x09da, B:71:0x0a43, B:122:0x0a88, B:125:0x0a90, B:128:0x0a9d, B:129:0x0a95, B:73:0x0aa2, B:75:0x0ac9, B:76:0x0bb3, B:80:0x0adc, B:83:0x0b4f, B:85:0x0b62, B:87:0x0b6b, B:89:0x0b73, B:90:0x0b7b, B:92:0x0b83, B:93:0x0b8b, B:95:0x0b93, B:96:0x0b9b, B:98:0x0ba3, B:99:0x0bab, B:105:0x0b31, B:108:0x0b3a, B:111:0x0b49, B:112:0x0b3f, B:116:0x0b27, B:132:0x0a7e, B:135:0x0a26, B:138:0x0a2d, B:141:0x0a3c, B:142:0x0a32, B:145:0x0a1c, B:148:0x09bd, B:151:0x09c4, B:154:0x09d3, B:155:0x09c9, B:158:0x09b3, B:161:0x0957, B:164:0x095e, B:167:0x096d, B:168:0x0963, B:171:0x094d, B:172:0x08d3, B:174:0x08d9, B:175:0x08de, B:178:0x08a3, B:181:0x08aa, B:184:0x08b9, B:185:0x08af, B:188:0x0899, B:191:0x082b, B:194:0x0832, B:197:0x0841, B:198:0x0837, B:201:0x0821, B:202:0x0bcd, B:203:0x0bd6, B:206:0x0785, B:209:0x078c, B:212:0x079b, B:213:0x0791, B:216:0x077b, B:219:0x06fa, B:222:0x0701, B:225:0x0710, B:226:0x0706, B:229:0x06f0, B:230:0x066a, B:232:0x0670, B:233:0x0675, B:234:0x05fd, B:236:0x0603, B:237:0x0608, B:238:0x0590, B:240:0x0596, B:241:0x059b, B:242:0x0523, B:244:0x0529, B:245:0x052e, B:246:0x04b6, B:248:0x04bc, B:249:0x04c1, B:250:0x0449, B:252:0x044f, B:253:0x0454, B:254:0x03c5, B:256:0x03cd, B:257:0x03d5, B:259:0x03dd, B:260:0x03e5, B:262:0x03ed, B:263:0x03f5, B:265:0x03fd, B:266:0x0405, B:269:0x038d, B:272:0x0394, B:275:0x03a3, B:276:0x0399, B:279:0x0383, B:282:0x032d, B:285:0x0334, B:288:0x0343, B:289:0x0339, B:292:0x0323, B:293:0x024c, B:298:0x029d, B:301:0x02a4, B:304:0x02b3, B:305:0x02a9, B:295:0x02bb, B:308:0x0293, B:309:0x0204, B:311:0x020a, B:312:0x020e, B:315:0x01c5, B:318:0x01cc, B:321:0x01db, B:322:0x01d1, B:325:0x01bb, B:326:0x0bd7, B:327:0x0be0, B:328:0x007c, B:349:0x00c1, B:352:0x00c8, B:355:0x00d5, B:356:0x00cd, B:330:0x00db, B:332:0x00ee, B:334:0x00f7, B:336:0x00ff, B:337:0x0107, B:339:0x010f, B:340:0x0117, B:342:0x011f, B:343:0x0127, B:345:0x012f, B:346:0x0137, B:359:0x00b7, B:190:0x0804, B:281:0x0306, B:268:0x036c, B:160:0x0930, B:218:0x06d3, B:297:0x0275, B:147:0x0996, B:348:0x009e, B:177:0x087c, B:314:0x01a0, B:205:0x075e, B:134:0x09fe, B:121:0x0a63), top: B:2:0x0036, inners: #0, #2, #3, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0b6b A[Catch: all -> 0x0be1, TryCatch #1 {all -> 0x0be1, blocks: (B:3:0x0036, B:5:0x006a, B:6:0x013f, B:9:0x0171, B:12:0x01e2, B:15:0x021d, B:17:0x023a, B:18:0x02cc, B:21:0x034a, B:24:0x03aa, B:26:0x03bd, B:27:0x040c, B:30:0x0463, B:33:0x04d0, B:36:0x053d, B:39:0x05aa, B:42:0x0617, B:45:0x0684, B:48:0x0717, B:51:0x07a2, B:53:0x07d4, B:56:0x0848, B:59:0x08c0, B:62:0x08ed, B:65:0x0974, B:68:0x09da, B:71:0x0a43, B:122:0x0a88, B:125:0x0a90, B:128:0x0a9d, B:129:0x0a95, B:73:0x0aa2, B:75:0x0ac9, B:76:0x0bb3, B:80:0x0adc, B:83:0x0b4f, B:85:0x0b62, B:87:0x0b6b, B:89:0x0b73, B:90:0x0b7b, B:92:0x0b83, B:93:0x0b8b, B:95:0x0b93, B:96:0x0b9b, B:98:0x0ba3, B:99:0x0bab, B:105:0x0b31, B:108:0x0b3a, B:111:0x0b49, B:112:0x0b3f, B:116:0x0b27, B:132:0x0a7e, B:135:0x0a26, B:138:0x0a2d, B:141:0x0a3c, B:142:0x0a32, B:145:0x0a1c, B:148:0x09bd, B:151:0x09c4, B:154:0x09d3, B:155:0x09c9, B:158:0x09b3, B:161:0x0957, B:164:0x095e, B:167:0x096d, B:168:0x0963, B:171:0x094d, B:172:0x08d3, B:174:0x08d9, B:175:0x08de, B:178:0x08a3, B:181:0x08aa, B:184:0x08b9, B:185:0x08af, B:188:0x0899, B:191:0x082b, B:194:0x0832, B:197:0x0841, B:198:0x0837, B:201:0x0821, B:202:0x0bcd, B:203:0x0bd6, B:206:0x0785, B:209:0x078c, B:212:0x079b, B:213:0x0791, B:216:0x077b, B:219:0x06fa, B:222:0x0701, B:225:0x0710, B:226:0x0706, B:229:0x06f0, B:230:0x066a, B:232:0x0670, B:233:0x0675, B:234:0x05fd, B:236:0x0603, B:237:0x0608, B:238:0x0590, B:240:0x0596, B:241:0x059b, B:242:0x0523, B:244:0x0529, B:245:0x052e, B:246:0x04b6, B:248:0x04bc, B:249:0x04c1, B:250:0x0449, B:252:0x044f, B:253:0x0454, B:254:0x03c5, B:256:0x03cd, B:257:0x03d5, B:259:0x03dd, B:260:0x03e5, B:262:0x03ed, B:263:0x03f5, B:265:0x03fd, B:266:0x0405, B:269:0x038d, B:272:0x0394, B:275:0x03a3, B:276:0x0399, B:279:0x0383, B:282:0x032d, B:285:0x0334, B:288:0x0343, B:289:0x0339, B:292:0x0323, B:293:0x024c, B:298:0x029d, B:301:0x02a4, B:304:0x02b3, B:305:0x02a9, B:295:0x02bb, B:308:0x0293, B:309:0x0204, B:311:0x020a, B:312:0x020e, B:315:0x01c5, B:318:0x01cc, B:321:0x01db, B:322:0x01d1, B:325:0x01bb, B:326:0x0bd7, B:327:0x0be0, B:328:0x007c, B:349:0x00c1, B:352:0x00c8, B:355:0x00d5, B:356:0x00cd, B:330:0x00db, B:332:0x00ee, B:334:0x00f7, B:336:0x00ff, B:337:0x0107, B:339:0x010f, B:340:0x0117, B:342:0x011f, B:343:0x0127, B:345:0x012f, B:346:0x0137, B:359:0x00b7, B:190:0x0804, B:281:0x0306, B:268:0x036c, B:160:0x0930, B:218:0x06d3, B:297:0x0275, B:147:0x0996, B:348:0x009e, B:177:0x087c, B:314:0x01a0, B:205:0x075e, B:134:0x09fe, B:121:0x0a63), top: B:2:0x0036, inners: #0, #2, #3, #6, #7, #8, #9, #10, #11, #12, #13, #14, #15 }] */
    @Override // expo.modules.kotlin.modules.Module
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public expo.modules.kotlin.modules.ModuleDefinitionData definition() {
        /*
            Method dump skipped, instructions count: 3046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.ExpoFetchModule.definition():expo.modules.kotlin.modules.ModuleDefinitionData");
    }
}
