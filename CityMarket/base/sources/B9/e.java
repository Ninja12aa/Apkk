package B9;

import android.net.TrafficStats;
import com.google.mlkit.common.MlKitException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p041c9.k;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.http.impl.HttpClient$makeRequestIODispatcher$job$1", f = "HttpClient.kt", l = {157}, m = "invokeSuspend")
public final class e extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HttpURLConnection f589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONObject f596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I<A9.a> f599l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, String str, int i10, JSONObject jSONObject, String str2, i iVar, I<A9.a> i11, p045cd.b<? super e> bVar) {
        super(1, bVar);
        this.f593f = aVar;
        this.f594g = str;
        this.f595h = i10;
        this.f596i = jSONObject;
        this.f597j = str2;
        this.f598k = iVar;
        this.f599l = i11;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new e(this.f593f, this.f594g, this.f595h, this.f596i, this.f597j, this.f598k, this.f599l, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0287 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02af A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02e1 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02f8 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x030b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0333 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0336  */
    /* JADX WARN: Code duplicated, block: B:121:0x0397 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03a6 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:127:0x03be  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x041c A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:133:0x03fa, B:135:0x03fe, B:138:0x0403, B:142:0x042c, B:141:0x041c), top: B:158:0x03fa }] */
    /* JADX WARN: Code duplicated, block: B:153:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e2 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fc A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x011e A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012e A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0143 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0149 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0158 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x015e A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x016d A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0170  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ab A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e8 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x022a A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0238  */
    /* JADX WARN: Code duplicated, block: B:91:0x0243 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x024c  */
    /* JADX WARN: Code duplicated, block: B:94:0x024d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0272 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0278 A[Catch: all -> 0x0029, TryCatch #3 {all -> 0x0029, blocks: (B:6:0x0022, B:30:0x00c2, B:32:0x00d9, B:33:0x00de, B:35:0x00e2, B:36:0x00e5, B:38:0x00e9, B:39:0x00f8, B:41:0x00fc, B:46:0x0104, B:48:0x011e, B:49:0x012a, B:51:0x012e, B:54:0x0134, B:55:0x013f, B:57:0x0143, B:60:0x0149, B:61:0x0154, B:63:0x0158, B:66:0x015e, B:67:0x0169, B:69:0x016d, B:72:0x0173, B:73:0x0188, B:76:0x01ab, B:77:0x01d1, B:79:0x01e8, B:81:0x01fa, B:83:0x01fe, B:84:0x0202, B:86:0x022a, B:91:0x0243, B:95:0x024e, B:97:0x0272, B:99:0x0278, B:101:0x0287, B:102:0x028b, B:104:0x02ce, B:103:0x02af, B:105:0x02e1, B:107:0x02f8, B:109:0x02ff, B:112:0x030d, B:114:0x0333, B:117:0x0339, B:119:0x0341, B:120:0x0383, B:121:0x0397, B:123:0x03a6, B:125:0x03aa, B:129:0x03c2), top: B:157:0x0022 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x02af, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0104, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0173, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0238, please report this as an issue */
    /* JADX WARN: Type inference failed for: r3v4, types: [A9.a, T] */
    /* JADX WARN: Type inference failed for: r4v22, types: [A9.a, T] */
    /* JADX WARN: Type inference failed for: r4v8, types: [A9.a, T] */
    /* JADX WARN: Type inference failed for: r5v24, types: [A9.a, T] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int i10;
        HttpURLConnection httpURLConnectionA;
        Object id2;
        String str;
        HttpURLConnection httpURLConnection;
        String strA;
        i iVar;
        String str2;
        i iVar2;
        String str3;
        i iVar3;
        Integer num;
        i iVar4;
        Long l9;
        i iVar5;
        String str4;
        JSONObject jSONObject;
        int responseCode;
        Integer numH;
        String headerField;
        Integer intOrNull;
        long jA;
        String str5;
        i iVar6;
        String str6;
        String str7;
        String str8;
        Scanner scanner;
        String next;
        String str9;
        i iVar7;
        String str10;
        String headerField2;
        String str11;
        InputStream errorStream;
        String str12;
        String strB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f592e;
        if (i11 == 0) {
            q.b(obj);
            TrafficStats.setThreadStatsTag(10000);
            try {
                httpURLConnectionA = this.f593f.f561a.a(this.f594g);
                try {
                    httpURLConnectionA.setUseCaches(false);
                    httpURLConnectionA.setConnectTimeout(this.f595h);
                    httpURLConnectionA.setReadTimeout(this.f595h);
                    httpURLConnectionA.setRequestProperty("SDK-Version", f.f600a);
                    if (k.f16548a != null && k.f16549b != null) {
                        httpURLConnectionA.setRequestProperty("SDK-Wrapper", "onesignal/" + k.f16548a + '/' + k.f16549b);
                    }
                    httpURLConnectionA.setRequestProperty("Accept", "application/vnd.onesignal.v1+json");
                    String pushSubscriptionId = this.f593f.f563c.f().getPushSubscriptionId();
                    if (pushSubscriptionId != null && pushSubscriptionId.length() > 0) {
                        httpURLConnectionA.setRequestProperty("OneSignal-Subscription-Id", pushSubscriptionId);
                    }
                    p374x9.c cVar = this.f593f.f565e;
                    this.f589b = httpURLConnectionA;
                    this.f590c = httpURLConnectionA;
                    this.f591d = "OneSignal-Install-Id";
                    this.f588a = -1;
                    this.f592e = 1;
                    id2 = cVar.getId();
                    if (id2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str = "OneSignal-Install-Id";
                    httpURLConnection = httpURLConnectionA;
                    httpURLConnection.setRequestProperty(str, ((UUID) id2).toString());
                    strA = this.f593f.f566f.a();
                    if (strA.length() > 0) {
                        httpURLConnectionA.setRequestProperty("OneSignal-Fid-Env", strA);
                    }
                    if (this.f596i != null) {
                        httpURLConnectionA.setDoInput(true);
                    }
                    if (this.f597j != null) {
                        httpURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                        httpURLConnectionA.setRequestMethod(this.f597j);
                        httpURLConnectionA.setDoOutput(true);
                    }
                    iVar = this.f598k;
                    if (iVar != null) {
                        str2 = iVar.f602a;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        strB = this.f593f.f562b.b("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f598k.f602a, null);
                        if (strB != null) {
                            httpURLConnectionA.setRequestProperty("If-None-Match", strB);
                            S9.a.b("HttpClient: Adding header if-none-match: ".concat(strB));
                        }
                    }
                    iVar2 = this.f598k;
                    if (iVar2 != null) {
                        str3 = iVar2.f603b;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        httpURLConnectionA.setRequestProperty("OneSignal-RYW-Token", iVar2.f603b.toString());
                    }
                    iVar3 = this.f598k;
                    if (iVar3 != null) {
                        num = iVar3.f604c;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        httpURLConnectionA.setRequestProperty("Onesignal-Retry-Count", iVar3.f604c.toString());
                    }
                    iVar4 = this.f598k;
                    if (iVar4 != null) {
                        l9 = iVar4.f605d;
                    } else {
                        l9 = null;
                    }
                    if (l9 != null) {
                        httpURLConnectionA.setRequestProperty("OneSignal-Session-Duration", iVar4.f605d.toString());
                    }
                    iVar5 = this.f598k;
                    if (iVar5 != null) {
                        str4 = iVar5.f606e;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null) {
                        httpURLConnectionA.setRequestProperty("Authorization", "Bearer " + this.f598k.f606e);
                    }
                    a aVar = this.f593f;
                    String requestMethod = httpURLConnectionA.getRequestMethod();
                    URL url = httpURLConnectionA.getURL();
                    Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                    JSONObject jSONObject2 = this.f596i;
                    Map<String, List<String>> requestProperties = httpURLConnectionA.getRequestProperties();
                    Intrinsics.checkNotNullExpressionValue(requestProperties, "getRequestProperties(...)");
                    a.f(aVar, requestMethod, url, jSONObject2, requestProperties);
                    jSONObject = this.f596i;
                    if (jSONObject != null) {
                        p041c9.i.f16544a.getClass();
                        String strG = p041c9.i.g(jSONObject);
                        Charset charsetForName = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                        byte[] bytes = strG.getBytes(charsetForName);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        httpURLConnectionA.setFixedLengthStreamingMode(bytes.length);
                        httpURLConnectionA.getOutputStream().write(bytes);
                    }
                    responseCode = httpURLConnectionA.getResponseCode();
                    numH = a.h(this.f593f, httpURLConnectionA);
                    this.f593f.getClass();
                    headerField = httpURLConnectionA.getHeaderField("OneSignal-Retry-Limit");
                    if (headerField != null) {
                        S9.a.b("HttpClient: Response OneSignal-Retry-Limit: ".concat(headerField));
                        intOrNull = StringsKt.toIntOrNull(headerField);
                    } else {
                        intOrNull = null;
                    }
                    jA = this.f593f.f564d.a() + Math.min(TimeUnit.SECONDS.toMillis(numH != null ? numH.intValue() : 0), this.f593f.f563c.f().getMaxRetryAfter());
                    if (jA > this.f593f.f567g) {
                        this.f593f.f567g = jA;
                    }
                    str5 = "GET";
                    if (responseCode != 304) {
                        switch (responseCode) {
                            case MlKitException.CODE_SCANNER_UNAVAILABLE /* 200 */:
                            case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                            case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                                scanner = new Scanner(httpURLConnectionA.getInputStream(), "UTF-8");
                                if (scanner.useDelimiter("\\A").hasNext()) {
                                    next = scanner.next();
                                } else {
                                    next = "";
                                }
                                scanner.close();
                                StringBuilder sb2 = new StringBuilder("HttpClient: Got Response = ");
                                str9 = this.f597j;
                                if (str9 == null) {
                                    str9 = "GET";
                                }
                                sb2.append(str9);
                                sb2.append(' ');
                                sb2.append(httpURLConnectionA.getURL());
                                sb2.append(" - STATUS: ");
                                sb2.append(responseCode);
                                sb2.append(" - Body: ");
                                sb2.append(next);
                                S9.a.b(sb2.toString());
                                iVar7 = this.f598k;
                                if (iVar7 != null) {
                                    str10 = iVar7.f602a;
                                } else {
                                    str10 = null;
                                }
                                if (str10 != null) {
                                    S9.a.b("HttpClient: Got Response = Response has etag of " + headerField2 + " so caching the response.");
                                    this.f593f.f562b.f("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f598k.f602a, headerField2);
                                    this.f593f.f562b.f("OneSignal", "PREFS_OS_HTTP_CACHE_PREFIX_" + this.f598k.f602a, next);
                                }
                                this.f599l.f31220a = new A9.a(responseCode, next, null, numH, intOrNull, 4, null);
                                break;
                            default:
                                StringBuilder sb3 = new StringBuilder("HttpClient: Got Response = ");
                                str11 = this.f597j;
                                if (str11 == null) {
                                    str5 = str11;
                                }
                                sb3.append(str5);
                                sb3.append(' ');
                                sb3.append(httpURLConnectionA.getURL());
                                sb3.append(" - FAILED STATUS: ");
                                sb3.append(responseCode);
                                S9.a.b(sb3.toString());
                                errorStream = httpURLConnectionA.getErrorStream();
                                if (errorStream == null) {
                                    errorStream = httpURLConnectionA.getInputStream();
                                }
                                if (errorStream != null) {
                                    Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                                    if (scanner2.useDelimiter("\\A").hasNext()) {
                                    }
                                    scanner2.close();
                                    S9.a.i("HttpClient: Got Response = " + this.f597j + " - STATUS: " + responseCode + " - Body: " + next, null);
                                    str12 = next;
                                } else {
                                    S9.a.i("HttpClient: Got Response = " + this.f597j + " - STATUS: " + responseCode + " - No response body!", null);
                                    str12 = null;
                                }
                                this.f599l.f31220a = new A9.a(responseCode, str12, null, numH, intOrNull, 4, null);
                                break;
                        }
                    } else {
                        J9.a aVar2 = this.f593f.f562b;
                        StringBuilder sb4 = new StringBuilder("PREFS_OS_HTTP_CACHE_PREFIX_");
                        iVar6 = this.f598k;
                        if (iVar6 != null) {
                            str6 = iVar6.f602a;
                        } else {
                            str6 = null;
                        }
                        sb4.append(str6);
                        String strB2 = aVar2.b("OneSignal", sb4.toString(), null);
                        StringBuilder sb5 = new StringBuilder("HttpClient: Got Response = ");
                        str7 = this.f597j;
                        if (str7 == null) {
                            str8 = "GET";
                        } else {
                            str8 = str7;
                        }
                        sb5.append(str8);
                        sb5.append(' ');
                        sb5.append(httpURLConnectionA.getURL());
                        sb5.append(" - Using Cached response due to 304: ");
                        sb5.append(strB2);
                        S9.a.b(sb5.toString());
                        this.f599l.f31220a = new A9.a(responseCode, strB2, null, numH, intOrNull, 4, null);
                    }
                } catch (Throwable th) {
                    th = th;
                    i10 = -1;
                    if (!(th instanceof ConnectException) || (th instanceof UnknownHostException)) {
                        S9.a.d("HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName()), null);
                    } else {
                        S9.a.i("HttpClient: " + this.f597j + " Error thrown from network stack. ", th);
                    }
                    this.f599l.f31220a = new A9.a(i10, null, th, null, null, 24, null);
                    return Unit.f31176a;
                }
            } catch (Throwable th2) {
                th = th2;
                i10 = -1;
                httpURLConnectionA = null;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i12 = this.f588a;
            str = this.f591d;
            httpURLConnection = this.f590c;
            httpURLConnectionA = this.f589b;
            try {
                q.b(obj);
                id2 = obj;
                httpURLConnection.setRequestProperty(str, ((UUID) id2).toString());
                strA = this.f593f.f566f.a();
                if (strA.length() > 0) {
                    try {
                        httpURLConnectionA.setRequestProperty("OneSignal-Fid-Env", strA);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (this.f596i != null) {
                    httpURLConnectionA.setDoInput(true);
                }
                if (this.f597j != null) {
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                    httpURLConnectionA.setRequestMethod(this.f597j);
                    httpURLConnectionA.setDoOutput(true);
                }
                iVar = this.f598k;
                if (iVar != null) {
                    str2 = iVar.f602a;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    strB = this.f593f.f562b.b("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f598k.f602a, null);
                    if (strB != null) {
                        httpURLConnectionA.setRequestProperty("If-None-Match", strB);
                        S9.a.b("HttpClient: Adding header if-none-match: ".concat(strB));
                    }
                }
                iVar2 = this.f598k;
                if (iVar2 != null) {
                    str3 = iVar2.f603b;
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    httpURLConnectionA.setRequestProperty("OneSignal-RYW-Token", iVar2.f603b.toString());
                }
                iVar3 = this.f598k;
                if (iVar3 != null) {
                    num = iVar3.f604c;
                } else {
                    num = null;
                }
                if (num != null) {
                    httpURLConnectionA.setRequestProperty("Onesignal-Retry-Count", iVar3.f604c.toString());
                }
                iVar4 = this.f598k;
                if (iVar4 != null) {
                    l9 = iVar4.f605d;
                } else {
                    l9 = null;
                }
                if (l9 != null) {
                    httpURLConnectionA.setRequestProperty("OneSignal-Session-Duration", iVar4.f605d.toString());
                }
                iVar5 = this.f598k;
                if (iVar5 != null) {
                    str4 = iVar5.f606e;
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    httpURLConnectionA.setRequestProperty("Authorization", "Bearer " + this.f598k.f606e);
                }
                a aVar3 = this.f593f;
                String requestMethod2 = httpURLConnectionA.getRequestMethod();
                URL url2 = httpURLConnectionA.getURL();
                Intrinsics.checkNotNullExpressionValue(url2, "getURL(...)");
                JSONObject jSONObject3 = this.f596i;
                Map<String, List<String>> requestProperties2 = httpURLConnectionA.getRequestProperties();
                Intrinsics.checkNotNullExpressionValue(requestProperties2, "getRequestProperties(...)");
                a.f(aVar3, requestMethod2, url2, jSONObject3, requestProperties2);
                jSONObject = this.f596i;
                if (jSONObject != null) {
                    p041c9.i.f16544a.getClass();
                    String strG2 = p041c9.i.g(jSONObject);
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
                    byte[] bytes2 = strG2.getBytes(charsetForName2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    httpURLConnectionA.setFixedLengthStreamingMode(bytes2.length);
                    httpURLConnectionA.getOutputStream().write(bytes2);
                }
                responseCode = httpURLConnectionA.getResponseCode();
                numH = a.h(this.f593f, httpURLConnectionA);
                this.f593f.getClass();
                headerField = httpURLConnectionA.getHeaderField("OneSignal-Retry-Limit");
                if (headerField != null) {
                    S9.a.b("HttpClient: Response OneSignal-Retry-Limit: ".concat(headerField));
                    intOrNull = StringsKt.toIntOrNull(headerField);
                } else {
                    intOrNull = null;
                }
                jA = this.f593f.f564d.a() + Math.min(TimeUnit.SECONDS.toMillis(numH != null ? numH.intValue() : 0), this.f593f.f563c.f().getMaxRetryAfter());
                if (jA > this.f593f.f567g) {
                    this.f593f.f567g = jA;
                }
                str5 = "GET";
                if (responseCode != 304) {
                    switch (responseCode) {
                        case MlKitException.CODE_SCANNER_UNAVAILABLE /* 200 */:
                        case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                        case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                            scanner = new Scanner(httpURLConnectionA.getInputStream(), "UTF-8");
                            if (scanner.useDelimiter("\\A").hasNext()) {
                                next = scanner.next();
                            } else {
                                next = "";
                            }
                            scanner.close();
                            StringBuilder sb6 = new StringBuilder("HttpClient: Got Response = ");
                            str9 = this.f597j;
                            if (str9 == null) {
                                str9 = "GET";
                            }
                            sb6.append(str9);
                            sb6.append(' ');
                            sb6.append(httpURLConnectionA.getURL());
                            sb6.append(" - STATUS: ");
                            sb6.append(responseCode);
                            sb6.append(" - Body: ");
                            sb6.append(next);
                            S9.a.b(sb6.toString());
                            iVar7 = this.f598k;
                            if (iVar7 != null) {
                                str10 = iVar7.f602a;
                            } else {
                                str10 = null;
                            }
                            if (str10 != null && (headerField2 = httpURLConnectionA.getHeaderField("etag")) != null) {
                                S9.a.b("HttpClient: Got Response = Response has etag of " + headerField2 + " so caching the response.");
                                this.f593f.f562b.f("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f598k.f602a, headerField2);
                                this.f593f.f562b.f("OneSignal", "PREFS_OS_HTTP_CACHE_PREFIX_" + this.f598k.f602a, next);
                            }
                            this.f599l.f31220a = new A9.a(responseCode, next, null, numH, intOrNull, 4, null);
                            break;
                        default:
                            StringBuilder sb7 = new StringBuilder("HttpClient: Got Response = ");
                            str11 = this.f597j;
                            if (str11 == null) {
                                str5 = str11;
                            }
                            sb7.append(str5);
                            sb7.append(' ');
                            sb7.append(httpURLConnectionA.getURL());
                            sb7.append(" - FAILED STATUS: ");
                            sb7.append(responseCode);
                            S9.a.b(sb7.toString());
                            errorStream = httpURLConnectionA.getErrorStream();
                            if (errorStream == null) {
                                errorStream = httpURLConnectionA.getInputStream();
                            }
                            if (errorStream != null) {
                                Scanner scanner3 = new Scanner(errorStream, "UTF-8");
                                String next2 = scanner3.useDelimiter("\\A").hasNext() ? scanner3.next() : "";
                                scanner3.close();
                                S9.a.i("HttpClient: Got Response = " + this.f597j + " - STATUS: " + responseCode + " - Body: " + next2, null);
                                str12 = next2;
                            } else {
                                S9.a.i("HttpClient: Got Response = " + this.f597j + " - STATUS: " + responseCode + " - No response body!", null);
                                str12 = null;
                            }
                            this.f599l.f31220a = new A9.a(responseCode, str12, null, numH, intOrNull, 4, null);
                            break;
                    }
                } else {
                    J9.a aVar4 = this.f593f.f562b;
                    StringBuilder sb8 = new StringBuilder("PREFS_OS_HTTP_CACHE_PREFIX_");
                    iVar6 = this.f598k;
                    if (iVar6 != null) {
                        str6 = iVar6.f602a;
                    } else {
                        str6 = null;
                    }
                    sb8.append(str6);
                    String strB3 = aVar4.b("OneSignal", sb8.toString(), null);
                    StringBuilder sb9 = new StringBuilder("HttpClient: Got Response = ");
                    str7 = this.f597j;
                    if (str7 == null) {
                        str8 = "GET";
                    } else {
                        str8 = str7;
                    }
                    sb9.append(str8);
                    sb9.append(' ');
                    sb9.append(httpURLConnectionA.getURL());
                    sb9.append(" - Using Cached response due to 304: ");
                    sb9.append(strB3);
                    S9.a.b(sb9.toString());
                    this.f599l.f31220a = new A9.a(responseCode, strB3, null, numH, intOrNull, 4, null);
                }
            } catch (Throwable th3) {
                th = th3;
                i10 = i12;
                try {
                    if (th instanceof ConnectException) {
                        S9.a.d("HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName()), null);
                    } else {
                        S9.a.d("HttpClient: Could not send last request, device is offline. Throwable: ".concat(th.getClass().getName()), null);
                    }
                    this.f599l.f31220a = new A9.a(i10, null, th, null, null, 24, null);
                    return Unit.f31176a;
                } finally {
                    if (httpURLConnectionA != null) {
                        httpURLConnectionA.disconnect();
                    }
                }
            }
        }
        return Unit.f31176a;
    }
}
