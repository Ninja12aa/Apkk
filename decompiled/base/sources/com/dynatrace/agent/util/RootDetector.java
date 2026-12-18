package com.dynatrace.agent.util;

import android.content.Context;
import android.content.pm.PackageManager;
import com.dynatrace.agent.common.connectivity.LocalBuild;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: RootDetector.kt */
/* loaded from: classes.dex */
public final class RootDetector {
    private static Boolean cachedIsRooted;
    public static final RootDetector INSTANCE = new RootDetector();
    private static final String LOG_TAG = Global.LOG_PREFIX + "RootDetector";
    private static final List knownRootAppsPackages = CollectionsKt.listOf((Object[]) new String[]{"com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root", "com.smedialink.oneclickroot", "com.zhiqupk.root.global", "com.alephzain.framaroot"});
    private static final List knownDangerousAppsPackages = CollectionsKt.listOf((Object[]) new String[]{"com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "com.android.vending.billing.InAppBillingService.COIN", "com.android.vending.billing.InAppBillingService.LUCK", "com.chelpus.luckypatcher", "com.blackmartalpha", "org.blackmart.market", "com.allinone.free", "com.repodroid.app", "org.creeplays.hack", "com.baseappfull.fwd", "com.zmapp", "com.dv.marketmod.installer", "org.mobilism.android", "com.android.wp.net.log", "com.android.camera.update", "cc.madkite.freedom", "com.solohsu.android.edxp.manager", "org.meowcat.edxposed.manager", "com.xmodgame", "com.cih.game_cih", "com.charles.lpoqasert", "catch_.me_.if_.you_.can_"});
    private static final List knownRootCloakingPackages = CollectionsKt.listOf((Object[]) new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "de.robv.android.xposed.installer", "com.saurik.substrate", "com.zachspong.temprootremovejb", "com.amphoras.hidemyroot", "com.amphoras.hidemyrootadfree", "com.formyhm.hiderootPremium", "com.formyhm.hideroot"});
    private static final List suPaths = CollectionsKt.listOf((Object[]) new String[]{"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"});

    private RootDetector() {
    }

    public final boolean isDeviceRooted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (cachedIsRooted == null) {
            cachedIsRooted = Boolean.valueOf(isDeviceRootedInternal(context));
        }
        Boolean bool = cachedIsRooted;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final boolean isDeviceRootedInternal(Context context) {
        if (!checkTestKeys$com_dynatrace_agent_release() && !checkPotentialRootApps$com_dynatrace_agent_release(context)) {
            List determineBinaryPaths$com_dynatrace_agent_release = determineBinaryPaths$com_dynatrace_agent_release();
            if (checkBinary(determineBinaryPaths$com_dynatrace_agent_release, "su") || checkBinary(determineBinaryPaths$com_dynatrace_agent_release, "busybox") || checkBinary(determineBinaryPaths$com_dynatrace_agent_release, "magisk")) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOG_TAG, "suspicious file detected");
                }
            } else {
                if (!checkSuExists()) {
                    return false;
                }
                if (Global.DEBUG) {
                    Utility.zlogD(LOG_TAG, "su command detected");
                }
                return true;
            }
        }
        return true;
    }

    public final List determineBinaryPaths$com_dynatrace_agent_release() {
        List mutableList = CollectionsKt.toMutableList((Collection) suPaths);
        String str = System.getenv("PATH");
        if (str == null || str.length() == 0) {
            return mutableList;
        }
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{":"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) obj2;
            if (!StringsKt.endsWith$default(str2, "/", false, 2, (Object) null)) {
                str2 = str2 + '/';
            }
            if (!mutableList.contains(str2)) {
                mutableList.add(str2);
            }
        }
        return mutableList;
    }

    public final boolean checkTestKeys$com_dynatrace_agent_release() {
        String testTags = LocalBuild.INSTANCE.getTestTags();
        boolean contains$default = testTags != null ? StringsKt.contains$default((CharSequence) testTags, (CharSequence) "test-keys", false, 2, (Object) null) : false;
        if (contains$default && Global.DEBUG) {
            Utility.zlogD(LOG_TAG, "test-keys detected");
        }
        return contains$default;
    }

    public final boolean checkPotentialRootApps$com_dynatrace_agent_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isAnyPackageFromListInstalled(knownRootAppsPackages, context) || isAnyPackageFromListInstalled(knownRootCloakingPackages, context) || isAnyPackageFromListInstalled(knownDangerousAppsPackages, context);
    }

    private final boolean isAnyPackageFromListInstalled(List list, Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                if (Global.DEBUG) {
                    Utility.zlogD(LOG_TAG, "detected package: " + str);
                }
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    private final boolean checkSuExists() {
        Process exec;
        Process process = null;
        try {
            exec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            Intrinsics.checkNotNull(exec);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean z = new BufferedReader(new InputStreamReader(exec.getInputStream())).readLine() != null;
            exec.destroy();
            return z;
        } catch (Exception unused2) {
            process = exec;
            if (process != null) {
                process.destroy();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            process = exec;
            if (process != null) {
                process.destroy();
            }
            throw th;
        }
    }

    private final boolean checkBinary(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = new File((String) it.next(), str);
            if (file.exists()) {
                if (!Global.DEBUG) {
                    return true;
                }
                Utility.zlogD(LOG_TAG, "file detected: " + file);
                return true;
            }
        }
        return false;
    }
}
