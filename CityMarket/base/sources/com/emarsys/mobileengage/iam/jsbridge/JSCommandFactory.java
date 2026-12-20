package com.emarsys.mobileengage.iam.jsbridge;

import A3.f;
import C2.c;
import C2.d;
import C6.h;
import android.content.ClipboardManager;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p020b4.e;
import p084f4.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSCommandFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u00011B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000f\u0012@\u0010\u0010\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011j\u0004\u0018\u0001`\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJF\u0010-\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000e0\u0011j\u0002`.2\u0006\u0010/\u001a\u000200H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0092\u0004¢\u0006\u0002\n\u0000R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0004\u0018\u0001`\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"RT\u0010\u0010\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011j\u0004\u0018\u0001`\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010\u0019\u001a\u00020\u001aX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;", "", "currentActivityProvider", "Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "inAppInternal", "Lcom/emarsys/mobileengage/iam/InAppInternal;", "buttonClickedRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "onCloseTriggered", "Lkotlin/Function0;", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "onAppEventTriggered", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "clipboardManager", "Landroid/content/ClipboardManager;", "<init>", "(Lcom/emarsys/core/provider/activity/CurrentActivityProvider;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/iam/InAppInternal;Lcom/emarsys/core/database/repository/Repository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Landroid/content/ClipboardManager;)V", "getOnCloseTriggered", "()Lkotlin/jvm/functions/Function0;", "setOnCloseTriggered", "(Lkotlin/jvm/functions/Function0;)V", "getOnAppEventTriggered", "()Lkotlin/jvm/functions/Function2;", "setOnAppEventTriggered", "(Lkotlin/jvm/functions/Function2;)V", "inAppMetaData", "Lcom/emarsys/mobileengage/iam/model/InAppMetaData;", "getInAppMetaData", "()Lcom/emarsys/mobileengage/iam/model/InAppMetaData;", "setInAppMetaData", "(Lcom/emarsys/mobileengage/iam/model/InAppMetaData;)V", "create", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommand;", "command", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory$CommandType;", "CommandType", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class JSCommandFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N2.a f17008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J2.a f17009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f17010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c<p099g4.a, d> f17011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Function0<Unit> f17012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Function2<? super String, ? super JSONObject, Unit> f17013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Q2.a f17014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ClipboardManager f17015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public b f17016i;

    /* JADX INFO: compiled from: JSCommandFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory$CommandType;", "", "<init>", "(Ljava/lang/String;I)V", "ON_APP_EVENT", "ON_BUTTON_CLICKED", "ON_CLOSE", "ON_ME_EVENT", "ON_OPEN_EXTERNAL_URL", "ON_COPY_TO_CLIPBOARD", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CommandType {
        ON_APP_EVENT,
        ON_BUTTON_CLICKED,
        ON_CLOSE,
        ON_ME_EVENT,
        ON_OPEN_EXTERNAL_URL,
        ON_COPY_TO_CLIPBOARD;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<CommandType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: JSCommandFactory.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17017a;

        static {
            int[] iArr = new int[CommandType.values().length];
            try {
                iArr[CommandType.ON_APP_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CommandType.ON_CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CommandType.ON_BUTTON_CLICKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CommandType.ON_OPEN_EXTERNAL_URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CommandType.ON_ME_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CommandType.ON_COPY_TO_CLIPBOARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f17017a = iArr;
        }
    }

    public JSCommandFactory(@NotNull N2.a currentActivityProvider, @NotNull J2.a concurrentHandlerHolder, @NotNull e inAppInternal, @NotNull c<p099g4.a, d> buttonClickedRepository, @Nullable Function0<Unit> function0, @Nullable Function2<? super String, ? super JSONObject, Unit> function2, @NotNull Q2.a timestampProvider, @NotNull ClipboardManager clipboardManager) {
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(inAppInternal, "inAppInternal");
        Intrinsics.checkNotNullParameter(buttonClickedRepository, "buttonClickedRepository");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(clipboardManager, "clipboardManager");
        this.f17008a = currentActivityProvider;
        this.f17009b = concurrentHandlerHolder;
        this.f17010c = inAppInternal;
        this.f17011d = buttonClickedRepository;
        this.f17012e = function0;
        this.f17013f = function2;
        this.f17014g = timestampProvider;
        this.f17015h = clipboardManager;
    }

    @NotNull
    public final Function2<String, JSONObject, Unit> a(@NotNull CommandType command) {
        Intrinsics.checkNotNullParameter(command, "command");
        switch (a.f17017a[command.ordinal()]) {
            case 1:
                final int i10 = 0;
                return new Function2(this) { // from class: e4.e

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ JSCommandFactory f26674b;

                    {
                        this.f26674b = this;
                    }

                    @Override // p174kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str = (String) obj;
                        JSONObject json = (JSONObject) obj2;
                        switch (i10) {
                            case 0:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory = this.f26674b;
                                jSCommandFactory.f17009b.b(new f(jSCommandFactory, str, json));
                                break;
                            case 1:
                                Intrinsics.checkNotNullParameter(json, "<unused var>");
                                JSCommandFactory jSCommandFactory2 = this.f26674b;
                                jSCommandFactory2.f17009b.b(new h(jSCommandFactory2, 20));
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory3 = this.f26674b;
                                jSCommandFactory3.f17009b.f3391a.a(new f(json, jSCommandFactory3, str));
                                break;
                        }
                        return Unit.f31176a;
                    }
                };
            case 2:
                final int i11 = 1;
                return new Function2(this) { // from class: e4.e

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ JSCommandFactory f26674b;

                    {
                        this.f26674b = this;
                    }

                    @Override // p174kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str = (String) obj;
                        JSONObject json = (JSONObject) obj2;
                        switch (i11) {
                            case 0:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory = this.f26674b;
                                jSCommandFactory.f17009b.b(new f(jSCommandFactory, str, json));
                                break;
                            case 1:
                                Intrinsics.checkNotNullParameter(json, "<unused var>");
                                JSCommandFactory jSCommandFactory2 = this.f26674b;
                                jSCommandFactory2.f17009b.b(new h(jSCommandFactory2, 20));
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory3 = this.f26674b;
                                jSCommandFactory3.f17009b.f3391a.a(new f(json, jSCommandFactory3, str));
                                break;
                        }
                        return Unit.f31176a;
                    }
                };
            case 3:
                final int i12 = 0;
                return new Function2(this) { // from class: e4.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ JSCommandFactory f26680b;

                    {
                        this.f26680b = this;
                    }

                    @Override // p174kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str = (String) obj;
                        JSONObject json = (JSONObject) obj2;
                        switch (i12) {
                            case 0:
                                Intrinsics.checkNotNullParameter(json, "<unused var>");
                                JSCommandFactory jSCommandFactory = this.f26680b;
                                if (jSCommandFactory.f17016i != null && str != null) {
                                    jSCommandFactory.f17009b.f3391a.a(new A(4, jSCommandFactory, str));
                                }
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory2 = this.f26680b;
                                jSCommandFactory2.f17009b.f3391a.a(new f(28, json, jSCommandFactory2));
                                break;
                        }
                        return Unit.f31176a;
                    }
                };
            case 4:
                return new p068e4.c(this, 1);
            case 5:
                final int i13 = 2;
                return new Function2(this) { // from class: e4.e

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ JSCommandFactory f26674b;

                    {
                        this.f26674b = this;
                    }

                    @Override // p174kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str = (String) obj;
                        JSONObject json = (JSONObject) obj2;
                        switch (i13) {
                            case 0:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory = this.f26674b;
                                jSCommandFactory.f17009b.b(new f(jSCommandFactory, str, json));
                                break;
                            case 1:
                                Intrinsics.checkNotNullParameter(json, "<unused var>");
                                JSCommandFactory jSCommandFactory2 = this.f26674b;
                                jSCommandFactory2.f17009b.b(new h(jSCommandFactory2, 20));
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory3 = this.f26674b;
                                jSCommandFactory3.f17009b.f3391a.a(new f(json, jSCommandFactory3, str));
                                break;
                        }
                        return Unit.f31176a;
                    }
                };
            case 6:
                final int i14 = 1;
                return new Function2(this) { // from class: e4.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ JSCommandFactory f26680b;

                    {
                        this.f26680b = this;
                    }

                    @Override // p174kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str = (String) obj;
                        JSONObject json = (JSONObject) obj2;
                        switch (i14) {
                            case 0:
                                Intrinsics.checkNotNullParameter(json, "<unused var>");
                                JSCommandFactory jSCommandFactory = this.f26680b;
                                if (jSCommandFactory.f17016i != null && str != null) {
                                    jSCommandFactory.f17009b.f3391a.a(new A(4, jSCommandFactory, str));
                                }
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(json, "json");
                                JSCommandFactory jSCommandFactory2 = this.f26680b;
                                jSCommandFactory2.f17009b.f3391a.a(new f(28, json, jSCommandFactory2));
                                break;
                        }
                        return Unit.f31176a;
                    }
                };
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
