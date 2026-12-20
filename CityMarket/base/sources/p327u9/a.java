package p327u9;

import com.onesignal.common.threading.F;
import org.jetbrains.annotations.NotNull;
import p077ed.i;
import p136i9.e;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p247p9.c;

/* JADX INFO: compiled from: ConfigModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\fB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lu9/a;", "LM9/b;", "Li9/e;", "Lt9/a;", "Lt9/b;", "_configModelStore", "Lp9/c;", "_paramsBackendService", "LYb/b;", "_subscriptionManager", "<init>", "(Lt9/b;Lp9/c;LYb/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements M9.b, e<p311t9.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p311t9.b f36533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f36534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Yb.b f36535c;

    /* JADX INFO: renamed from: u9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConfigModelStoreListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lu9/a$a;", "", "<init>", "()V", "", "INCREASE_BETWEEN_RETRIES", "I", "MAX_WAIT_BETWEEN_RETRIES", "MIN_WAIT_BETWEEN_RETRIES", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0473a {
        private C0473a() {
        }

        public /* synthetic */ C0473a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ConfigModelStoreListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1", f = "ConfigModelStoreListener.kt", l = {71, 132}, m = "invokeSuspend")
    public static final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f36539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ a f36540e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, a aVar, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f36539d = str;
            this.f36540e = aVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new b(this.f36539d, this.f36540e, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:115:0x02ff  */
        /* JADX WARN: Code duplicated, block: B:117:0x0310  */
        /* JADX WARN: Code duplicated, block: B:119:0x0319  */
        /* JADX WARN: Code duplicated, block: B:122:0x0340 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:123:0x0341  */
        /* JADX WARN: Code duplicated, block: B:126:0x0349  */
        /* JADX WARN: Code duplicated, block: B:128:0x034c  */
        /* JADX WARN: Code duplicated, block: B:18:0x006d  */
        /* JADX WARN: Code duplicated, block: B:21:0x007a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00b8 A[Catch: a -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #1 {a -> 0x0039, blocks: (B:16:0x0057, B:19:0x006e, B:22:0x007b, B:24:0x0086, B:27:0x00b8, B:10:0x0033), top: B:131:0x0033 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:34:0x0102 A[Catch: a -> 0x0107, TryCatch #0 {a -> 0x0107, blocks: (B:32:0x00dd, B:34:0x0102, B:38:0x010b, B:44:0x012a, B:49:0x0137, B:51:0x0140, B:53:0x0157, B:55:0x015b, B:56:0x016b, B:58:0x016f, B:59:0x017f, B:61:0x0183, B:62:0x0193, B:64:0x0197, B:65:0x01a7, B:67:0x01ab, B:68:0x01bb, B:70:0x01bf, B:71:0x01cf, B:73:0x01d3, B:74:0x01e3, B:76:0x01e7, B:77:0x01ec, B:79:0x01f0, B:80:0x01f9, B:82:0x01fd, B:83:0x020d, B:85:0x0211, B:86:0x0221, B:88:0x0225, B:89:0x0235, B:91:0x0239, B:92:0x0249, B:94:0x024d, B:95:0x0263, B:97:0x0267, B:98:0x027d, B:100:0x0281, B:101:0x0297, B:103:0x029f, B:45:0x012d, B:46:0x0132, B:47:0x0133), top: B:129:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:37:0x010a  */
        /* JADX WARN: Code duplicated, block: B:40:0x0124  */
        /* JADX WARN: Code duplicated, block: B:42:0x0127  */
        /* JADX WARN: Code duplicated, block: B:44:0x012a A[Catch: a -> 0x0107, TryCatch #0 {a -> 0x0107, blocks: (B:32:0x00dd, B:34:0x0102, B:38:0x010b, B:44:0x012a, B:49:0x0137, B:51:0x0140, B:53:0x0157, B:55:0x015b, B:56:0x016b, B:58:0x016f, B:59:0x017f, B:61:0x0183, B:62:0x0193, B:64:0x0197, B:65:0x01a7, B:67:0x01ab, B:68:0x01bb, B:70:0x01bf, B:71:0x01cf, B:73:0x01d3, B:74:0x01e3, B:76:0x01e7, B:77:0x01ec, B:79:0x01f0, B:80:0x01f9, B:82:0x01fd, B:83:0x020d, B:85:0x0211, B:86:0x0221, B:88:0x0225, B:89:0x0235, B:91:0x0239, B:92:0x0249, B:94:0x024d, B:95:0x0263, B:97:0x0267, B:98:0x027d, B:100:0x0281, B:101:0x0297, B:103:0x029f, B:45:0x012d, B:46:0x0132, B:47:0x0133), top: B:129:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:45:0x012d A[Catch: a -> 0x0107, TryCatch #0 {a -> 0x0107, blocks: (B:32:0x00dd, B:34:0x0102, B:38:0x010b, B:44:0x012a, B:49:0x0137, B:51:0x0140, B:53:0x0157, B:55:0x015b, B:56:0x016b, B:58:0x016f, B:59:0x017f, B:61:0x0183, B:62:0x0193, B:64:0x0197, B:65:0x01a7, B:67:0x01ab, B:68:0x01bb, B:70:0x01bf, B:71:0x01cf, B:73:0x01d3, B:74:0x01e3, B:76:0x01e7, B:77:0x01ec, B:79:0x01f0, B:80:0x01f9, B:82:0x01fd, B:83:0x020d, B:85:0x0211, B:86:0x0221, B:88:0x0225, B:89:0x0235, B:91:0x0239, B:92:0x0249, B:94:0x024d, B:95:0x0263, B:97:0x0267, B:98:0x027d, B:100:0x0281, B:101:0x0297, B:103:0x029f, B:45:0x012d, B:46:0x0132, B:47:0x0133), top: B:129:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0133 A[Catch: a -> 0x0107, TryCatch #0 {a -> 0x0107, blocks: (B:32:0x00dd, B:34:0x0102, B:38:0x010b, B:44:0x012a, B:49:0x0137, B:51:0x0140, B:53:0x0157, B:55:0x015b, B:56:0x016b, B:58:0x016f, B:59:0x017f, B:61:0x0183, B:62:0x0193, B:64:0x0197, B:65:0x01a7, B:67:0x01ab, B:68:0x01bb, B:70:0x01bf, B:71:0x01cf, B:73:0x01d3, B:74:0x01e3, B:76:0x01e7, B:77:0x01ec, B:79:0x01f0, B:80:0x01f9, B:82:0x01fd, B:83:0x020d, B:85:0x0211, B:86:0x0221, B:88:0x0225, B:89:0x0235, B:91:0x0239, B:92:0x0249, B:94:0x024d, B:95:0x0263, B:97:0x0267, B:98:0x027d, B:100:0x0281, B:101:0x0297, B:103:0x029f, B:45:0x012d, B:46:0x0132, B:47:0x0133), top: B:129:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0136  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02ee -> B:125:0x0347). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0341 -> B:124:0x0344). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p077ed.a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 852
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: u9.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        new C0473a(null);
    }

    public a(@NotNull p311t9.b _configModelStore, @NotNull c _paramsBackendService, @NotNull Yb.b _subscriptionManager) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_paramsBackendService, "_paramsBackendService");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        this.f36533a = _configModelStore;
        this.f36534b = _paramsBackendService;
        this.f36535c = _subscriptionManager;
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(args.f28817c, "appId")) {
            b();
        }
    }

    public final void b() {
        String appId = this.f36533a.f().getAppId();
        if (appId.length() == 0) {
            return;
        }
        F.g(new b(appId, this, null));
    }

    @Override // p136i9.e
    public final void j(g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            b();
        }
    }

    @Override // M9.b
    public final void start() {
        this.f36533a.q(this);
        b();
    }
}
