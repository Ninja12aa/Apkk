package com.medallia.digital.medallia_digital;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Result;
import kotlin.l;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaFormCallback;", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "messageChannelSuffix", "", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "codeFormDidReady", "", "argumentsArg", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "formDidSubmit", "formDidDismiss", "formDidClose", "formDidDisplay", "formDidBlockExternalUrl", "formDidLinkSelect", "formDidThankYouPrompt", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaFormCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final l<platform_channelsPigeonCodec> codec$delegate = m.b(new Je.l(6));

    @NotNull
    private final BinaryMessenger binaryMessenger;

    @NotNull
    private final String messageChannelSuffix;

    /* JADX INFO: compiled from: platform_channels.g.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaFormCallback$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) MedalliaFormCallback.codec$delegate.getValue();
        }
    }

    public MedalliaFormCallback(@NotNull BinaryMessenger binaryMessenger, @NotNull String messageChannelSuffix) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    public /* synthetic */ MedalliaFormCallback(BinaryMessenger binaryMessenger, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(binaryMessenger, (i10 & 2) != 0 ? "" : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void codeFormDidReady$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final platform_channelsPigeonCodec codec_delegate$lambda$0() {
        return new platform_channelsPigeonCodec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidBlockExternalUrl$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidClose$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidDismiss$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidDisplay$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidLinkSelect$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidSubmit$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void formDidThankYouPrompt$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            function1.invoke(Result.a(q.a(Platform_channels_gKt.createConnectionError(str))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.a(q.a(new FlutterError((String) obj2, (String) obj3, (String) list.get(2)))));
    }

    public final void codeFormDidReady(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.codeFormDidReady", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new i(callback, strK, 2));
    }

    public final void formDidBlockExternalUrl(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidBlockExternalUrl", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new h(callback, strK, 0));
    }

    public final void formDidClose(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidClose", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new a(callback, strK, 2));
    }

    public final void formDidDismiss(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidDismiss", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new h(callback, strK, 1));
    }

    public final void formDidDisplay(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidDisplay", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new a(callback, strK, 4));
    }

    public final void formDidLinkSelect(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidLinkSelect", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new i(callback, strK, 0));
    }

    public final void formDidSubmit(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidSubmit", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new a(callback, strK, 3));
    }

    public final void formDidThankYouPrompt(@NotNull Object argumentsArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(argumentsArg, "argumentsArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strK = B.l.k("dev.flutter.pigeon.medallia_digital_flutter.MedalliaFormCallback.formDidThankYouPrompt", this.messageChannelSuffix.length() > 0 ? B.l.k(".", this.messageChannelSuffix) : "");
        new BasicMessageChannel(this.binaryMessenger, strK, INSTANCE.getCodec()).send(C2979o.c(argumentsArg), new i(callback, strK, 1));
    }
}
