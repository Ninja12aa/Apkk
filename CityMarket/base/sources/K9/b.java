package K9;

import org.jetbrains.annotations.NotNull;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PreferencesService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.internal.preferences.impl.PreferencesService$doWorkAsync$1", f = "PreferencesService.kt", l = {232, 236}, m = "invokeSuspend")
public final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f4296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(1, bVar);
        this.f4296c = aVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new b(this.f4296c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0046 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:7:0x000e, B:17:0x0034, B:18:0x0040, B:20:0x0046, B:21:0x005d, B:26:0x006c, B:28:0x006f, B:30:0x0075, B:31:0x007e, B:32:0x0086, B:34:0x008c, B:35:0x0095, B:36:0x0099, B:60:0x00fd, B:61:0x00fe, B:62:0x0103, B:63:0x0104, B:64:0x0105, B:73:0x0127, B:14:0x001f, B:37:0x009a, B:38:0x00a2, B:40:0x00a8, B:42:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00cc, B:50:0x00d0, B:51:0x00da, B:53:0x00de, B:54:0x00e8, B:56:0x00ec, B:58:0x00f4, B:59:0x00f8), top: B:77:0x0006, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:7:0x000e, B:17:0x0034, B:18:0x0040, B:20:0x0046, B:21:0x005d, B:26:0x006c, B:28:0x006f, B:30:0x0075, B:31:0x007e, B:32:0x0086, B:34:0x008c, B:35:0x0095, B:36:0x0099, B:60:0x00fd, B:61:0x00fe, B:62:0x0103, B:63:0x0104, B:64:0x0105, B:73:0x0127, B:14:0x001f, B:37:0x009a, B:38:0x00a2, B:40:0x00a8, B:42:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00cc, B:50:0x00d0, B:51:0x00da, B:53:0x00de, B:54:0x00e8, B:56:0x00ec, B:58:0x00f4, B:59:0x00f8), top: B:77:0x0006, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:7:0x000e, B:17:0x0034, B:18:0x0040, B:20:0x0046, B:21:0x005d, B:26:0x006c, B:28:0x006f, B:30:0x0075, B:31:0x007e, B:32:0x0086, B:34:0x008c, B:35:0x0095, B:36:0x0099, B:60:0x00fd, B:61:0x00fe, B:62:0x0103, B:63:0x0104, B:64:0x0105, B:73:0x0127, B:14:0x001f, B:37:0x009a, B:38:0x00a2, B:40:0x00a8, B:42:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00cc, B:50:0x00d0, B:51:0x00da, B:53:0x00de, B:54:0x00e8, B:56:0x00ec, B:58:0x00f4, B:59:0x00f8), top: B:77:0x0006, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: all -> 0x00bc, TryCatch #3 {all -> 0x00bc, blocks: (B:37:0x009a, B:38:0x00a2, B:40:0x00a8, B:42:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00cc, B:50:0x00d0, B:51:0x00da, B:53:0x00de, B:54:0x00e8, B:56:0x00ec, B:58:0x00f4, B:59:0x00f8), top: B:83:0x009a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0126 A[EDGE_INSN: B:86:0x0126->B:72:0x0126 BREAK  A[LOOP:0: B:17:0x0034->B:85:0x0034], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00da A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0135 -> B:17:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:98:0x00cc
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K9.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
