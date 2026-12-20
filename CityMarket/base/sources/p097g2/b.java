package p097g2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.api.entity.core.CommonCode;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00102\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rJ\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\tH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/csdcorp/speech_to_text/LanguageDetailsChecker;", "Landroid/content/BroadcastReceiver;", "flutterResult", "Lio/flutter/plugin/common/MethodChannel$Result;", "logging", "", "<init>", "(Lio/flutter/plugin/common/MethodChannel$Result;Z)V", "logTag", "", "result", "debugLogging", "supportedLanguages", "", "languagePreference", "onReceive", "", "context", "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "createResponse", "buildIdNameForLocale", "locale", "Ljava/util/Locale;", "debugLog", "msg", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f27438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final MethodChannel.Result f27439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27440c;

    public b(@NotNull MethodChannel.Result flutterResult, boolean z10) {
        Intrinsics.checkNotNullParameter(flutterResult, "flutterResult");
        this.f27438a = "SpeechToTextPlugin";
        this.f27439b = flutterResult;
        this.f27440c = z10;
    }

    public static String a(Locale locale) {
        String displayName = locale.getDisplayName();
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        String strN = n.n(displayName, ':', ' ');
        return locale.getLanguage() + BundleUtil.UNDERLINE_TAG + locale.getCountry() + ":" + strN;
    }

    public final void b(@Nullable List<String> list) {
        Locale locale = Locale.getDefault();
        ArrayList arrayList = new ArrayList();
        Intrinsics.c(locale);
        arrayList.add(a(locale));
        if (list != null) {
            for (String str : list) {
                if (!Intrinsics.a(locale.toLanguageTag(), str)) {
                    Locale localeForLanguageTag = Locale.forLanguageTag(str);
                    Intrinsics.c(localeForLanguageTag);
                    arrayList.add(a(localeForLanguageTag));
                }
            }
        }
        this.f27439b.success(arrayList);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = this.f27438a;
        boolean z10 = this.f27440c;
        if (z10) {
            Log.d(str, "Received extra language broadcast");
        }
        Bundle resultExtras = getResultExtras(true);
        if (resultExtras.containsKey("android.speech.extra.LANGUAGE_PREFERENCE")) {
            resultExtras.getString("android.speech.extra.LANGUAGE_PREFERENCE");
        }
        if (resultExtras.containsKey("android.speech.extra.SUPPORTED_LANGUAGES")) {
            if (z10) {
                Log.d(str, "Extra supported languages");
            }
            b(resultExtras.getStringArrayList("android.speech.extra.SUPPORTED_LANGUAGES"));
        } else {
            if (z10) {
                Log.d(str, "No extra supported languages");
            }
            b(new ArrayList());
        }
    }
}
