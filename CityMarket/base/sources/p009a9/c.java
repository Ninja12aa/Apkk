package p009a9;

import Ae.b;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.X;

/* JADX INFO: compiled from: FilePickerDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 K2\u00020\u0001:\u0001KB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u00105\u001a\u0002062\b\u0010)\u001a\u0004\u0018\u00010*J\"\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u001a\u0010<\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u0012\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u001a\u0010@\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0002J\u000e\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u0005J\u0010\u0010C\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u00010DJ\u0018\u0010E\u001a\u0002062\u0006\u0010F\u001a\u00020\u00172\b\u0010G\u001a\u0004\u0018\u00010\u0017J\u0010\u0010H\u001a\u0002062\u0006\u0010I\u001a\u00020\u000fH\u0002J\b\u0010J\u001a\u000206H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006L"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FilePickerDelegate;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "activity", "Landroid/app/Activity;", "pendingResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "<init>", "(Landroid/app/Activity;Lio/flutter/plugin/common/MethodChannel$Result;)V", "getActivity", "()Landroid/app/Activity;", "getPendingResult", "()Lio/flutter/plugin/common/MethodChannel$Result;", "setPendingResult", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "isMultipleSelection", "", "()Z", "setMultipleSelection", "(Z)V", "loadDataToMemory", "getLoadDataToMemory", "setLoadDataToMemory", S0.f24292a, "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "compressionQuality", "", "getCompressionQuality", "()I", "setCompressionQuality", "(I)V", "allowedExtensions", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAllowedExtensions", "()Ljava/util/ArrayList;", "setAllowedExtensions", "(Ljava/util/ArrayList;)V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "bytes", "", "getBytes", "()[B", "setBytes", "([B)V", "setEventHandler", "", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "handleSaveFileResult", "saveFile", "uri", "Landroid/net/Uri;", "handleFilePickerResult", "setPendingMethodCallResult", "result", "finishWithSuccess", "", "finishWithError", "errorCode", "errorMessage", "dispatchEventStatus", "status", "clearPendingResult", "Companion", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class c implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f10615j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f10616k = (d.class.hashCode() + 43) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f10617l = (d.class.hashCode() + 83) & Settings.DEFAULT_INITIAL_WINDOW_SIZE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f10618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public MethodChannel.Result f10619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f10622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ArrayList<String> f10624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public EventChannel.EventSink f10625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public byte[] f10626i;

    /* JADX INFO: compiled from: FilePickerDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/FilePickerDelegate$Companion;", "", "<init>", "()V", "TAG", "", "REQUEST_CODE", "", "getREQUEST_CODE", "()I", "SAVE_FILE_CODE", "getSAVE_FILE_CODE", "finishWithAlreadyActiveError", "", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull Activity activity, @Nullable MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10618a = activity;
        this.f10619b = result;
    }

    public /* synthetic */ c(Activity activity, MethodChannel.Result result, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i10 & 2) != 0 ? null : result);
    }

    public final void a(boolean z10) {
        if (this.f10625h == null || Intrinsics.a(this.f10622e, "dir")) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new b(this, z10, 0));
    }

    public final void b(@NotNull String errorCode, @Nullable String str) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        a(false);
        MethodChannel.Result result = this.f10619b;
        if (result != null) {
            result.error(errorCode, str, null);
        }
        this.f10619b = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    /* JADX WARN: Code duplicated, block: B:16:0x001e  */
    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.flutter.plugin.common.MethodChannel$Result] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c(@Nullable Serializable serializable) {
        ArrayList arrayList;
        ?? arrayList2;
        p009a9.a aVar;
        HashMap map;
        a(false);
        ?? r10 = this.f10619b;
        if (r10 != 0) {
            if (serializable == null) {
                if (serializable instanceof ArrayList) {
                    arrayList = (ArrayList) serializable;
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (obj instanceof p009a9.a) {
                            aVar = (p009a9.a) obj;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            Pair[] pairs = {new Pair("path", aVar.f10603a), new Pair(Constants.NAME, aVar.f10604b), new Pair("size", Long.valueOf(aVar.f10606d)), new Pair("bytes", aVar.f10607e), new Pair(io.flutter.plugins.firebase.crashlytics.Constants.IDENTIFIER, String.valueOf(aVar.f10605c))};
                            Intrinsics.checkNotNullParameter(pairs, "pairs");
                            map = new HashMap(H.c(5));
                            I.l(map, pairs);
                        } else {
                            map = null;
                        }
                        if (map != null) {
                            arrayList2.add(map);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
            } else {
                arrayList2 = serializable instanceof String ? serializable : 0;
                if (arrayList2 == 0) {
                    if (serializable instanceof ArrayList) {
                        arrayList = (ArrayList) serializable;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        arrayList2 = new ArrayList();
                        while (r11.hasNext()) {
                            if (obj instanceof p009a9.a) {
                                aVar = (p009a9.a) obj;
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                Pair[] pairs2 = {new Pair("path", aVar.f10603a), new Pair(Constants.NAME, aVar.f10604b), new Pair("size", Long.valueOf(aVar.f10606d)), new Pair("bytes", aVar.f10607e), new Pair(io.flutter.plugins.firebase.crashlytics.Constants.IDENTIFIER, String.valueOf(aVar.f10605c))};
                                Intrinsics.checkNotNullParameter(pairs2, "pairs");
                                map = new HashMap(H.c(5));
                                I.l(map, pairs2);
                            } else {
                                map = null;
                            }
                            if (map != null) {
                                arrayList2.add(map);
                            }
                        }
                    } else {
                        arrayList2 = 0;
                    }
                }
            }
            r10.success(arrayList2);
            this.f10619b = null;
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        boolean z10 = true;
        if (requestCode == f10617l) {
            if (resultCode != -1) {
                if (resultCode != 0) {
                    return false;
                }
                c(null);
                return false;
            }
            Uri uri = data != null ? data.getData() : null;
            if (uri == null) {
                return false;
            }
            a(true);
            try {
                f fVar = f.f10638a;
                Activity context = this.f10618a;
                byte[] bArr = this.f10626i;
                fVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
                if (outputStreamOpenOutputStream != null) {
                    if (bArr != null) {
                        try {
                            outputStreamOpenOutputStream.write(bArr);
                            Unit unit = Unit.f31176a;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                p156jd.c.a(outputStreamOpenOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    p156jd.c.a(outputStreamOpenOutputStream, null);
                }
                c(uri.getPath());
            } catch (IOException e10) {
                Log.e("FilePickerDelegate", "Error while saving file", e10);
                b("Error while saving file", e10.getMessage());
                z10 = false;
            }
        } else {
            if (requestCode != f10616k) {
                b("unknown_activity", "Unknown activity error, please file an issue.");
                return false;
            }
            if (resultCode == -1) {
                a(true);
                f fVar2 = f.f10638a;
                int i10 = this.f10623f;
                boolean z11 = this.f10621d;
                String str = this.f10622e;
                if (str == null) {
                    str = "";
                }
                String type = str;
                fVar2.getClass();
                Intrinsics.checkNotNullParameter(this, "<this>");
                Activity activity = this.f10618a;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(type, "type");
                b bVar = X.f36277a;
                C3279g.e(p316te.H.a(Ae.a.f186c), null, null, new g(data, this, activity, i10, z11, type, null), 3);
            } else if (resultCode != 0) {
                z10 = false;
            } else {
                c(null);
            }
        }
        return z10;
    }
}
