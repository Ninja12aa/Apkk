package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.location.LocationRequest;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class AFa1xSDK {
    private static char AFInAppEventParameterName = 0;
    private static char AFInAppEventType = 0;
    private static char AFKeystoreWrapper = 0;
    private static int AFLogger = 1;
    private static int afRDLog;
    private static long valueOf;
    private static char values;

    public static class AFa1zSDK extends HashMap<String, Object> {
        private static int AFInAppEventParameterName = 0;
        private static int AFInAppEventType = 0;
        private static short[] AFLogger = null;
        private static int afDebugLog = 0;
        private static int afErrorLog = 0;
        private static byte[] afInfoLog = null;
        private static int afRDLog = 1;
        private static int valueOf;
        private final Context AFKeystoreWrapper;
        private final Map<String, Object> values;

        /* renamed from: com.appsflyer.internal.AFa1xSDK$AFa1zSDK$AFa1zSDK, reason: collision with other inner class name */
        static class C0109AFa1zSDK {
            private static int AFInAppEventType = 0;
            private static int AFKeystoreWrapper = 1;
            private static char[] valueOf = {PolyshapeWriter.KEY_POINT};
            private static long values = 6978945316492826989L;

            C0109AFa1zSDK() {
            }

            static String AFInAppEventType(String str) {
                int i10 = AFKeystoreWrapper + 19;
                AFInAppEventType = i10 % 128;
                int i11 = i10 % 2;
                byte[] valueOf2 = valueOf(str);
                if (i11 == 0) {
                    return values(AFInAppEventType(valueOf2));
                }
                values(AFInAppEventType(valueOf2));
                throw null;
            }

            private static void AFKeystoreWrapper(int i10, char c10, int i11, Object[] objArr) {
                String str;
                synchronized (AFf1uSDK.AFKeystoreWrapper) {
                    try {
                        char[] cArr = new char[i10];
                        AFf1uSDK.AFInAppEventParameterName = 0;
                        while (true) {
                            int i12 = AFf1uSDK.AFInAppEventParameterName;
                            if (i12 < i10) {
                                cArr[i12] = (char) ((valueOf[i11 + i12] ^ (i12 * values)) ^ c10);
                                AFf1uSDK.AFInAppEventParameterName = i12 + 1;
                            } else {
                                str = new String(cArr);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                objArr[0] = str;
            }

            private static byte[] valueOf(String str) {
                int i10 = AFKeystoreWrapper + 37;
                AFInAppEventType = i10 % 128;
                int i11 = i10 % 2;
                byte[] bytes = str.getBytes();
                int i12 = AFInAppEventType + 3;
                AFKeystoreWrapper = i12 % 128;
                if (i12 % 2 != 0) {
                    return bytes;
                }
                throw null;
            }

            private static String values(byte[] bArr) {
                StringBuilder sb2 = new StringBuilder();
                int length = bArr.length;
                int i10 = 0;
                while (i10 < length) {
                    String hexString = Integer.toHexString(bArr[i10]);
                    if (hexString.length() == 1) {
                        StringBuilder sb3 = new StringBuilder();
                        Object[] objArr = new Object[1];
                        AFKeystoreWrapper(1 - KeyEvent.getDeadChar(0, 0), (char) Color.alpha(0), View.MeasureSpec.makeMeasureSpec(0, 0), objArr);
                        sb3.append(((String) objArr[0]).intern());
                        sb3.append(hexString);
                        hexString = sb3.toString();
                    }
                    sb2.append(hexString);
                    i10++;
                    int i11 = AFInAppEventType + 113;
                    AFKeystoreWrapper = i11 % 128;
                    int i12 = i11 % 2;
                }
                String obj = sb2.toString();
                int i13 = AFKeystoreWrapper + 25;
                AFInAppEventType = i13 % 128;
                if (i13 % 2 == 0) {
                    return obj;
                }
                throw null;
            }

            private static byte[] AFInAppEventType(byte[] bArr) {
                int i10 = AFInAppEventType + 87;
                AFKeystoreWrapper = i10 % 128;
                int i11 = i10 % 2 == 0 ? 1 : 0;
                while (i11 < bArr.length) {
                    bArr[i11] = (byte) (bArr[i11] ^ ((i11 % 2) + 42));
                    i11++;
                    int i12 = AFInAppEventType + 43;
                    AFKeystoreWrapper = i12 % 128;
                    int i13 = i12 % 2;
                }
                int i14 = AFInAppEventType + 63;
                AFKeystoreWrapper = i14 % 128;
                if (i14 % 2 != 0) {
                    return bArr;
                }
                throw null;
            }
        }

        static {
            valueOf();
            SystemClock.currentThreadTimeMillis();
            ViewConfiguration.getTapTimeout();
            Drawable.resolveOpacity(0, 0);
            ViewConfiguration.getJumpTapTimeout();
            Color.green(0);
            KeyEvent.getMaxKeyCode();
            Process.getGidForName("");
            TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0);
            AndroidCharacter.getMirror(PolyshapeWriter.KEY_POINT);
            View.combineMeasuredStates(0, 0);
            ViewConfiguration.getKeyRepeatTimeout();
            Process.getElapsedCpuTime();
            SystemClock.elapsedRealtime();
            TextUtils.getCapsMode("", 0, 0);
            ViewConfiguration.getEdgeSlop();
            TextUtils.getCapsMode("", 0, 0);
            View.MeasureSpec.getSize(0);
            Color.blue(0);
            Color.red(0);
            ViewConfiguration.getFadingEdgeLength();
            ViewConfiguration.getJumpTapTimeout();
            AudioTrack.getMinVolume();
            View.resolveSize(0, 0);
            Process.getThreadPriority(0);
            ViewConfiguration.getKeyRepeatDelay();
            TypedValue.complexToFloat(0);
            ViewConfiguration.getTapTimeout();
            ViewConfiguration.getScrollBarSize();
            Process.myPid();
            TextUtils.getCapsMode("", 0, 0);
            Drawable.resolveOpacity(0, 0);
            TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0);
            TextUtils.getOffsetAfter("", 0);
            int i10 = afRDLog + 35;
            afDebugLog = i10 % 128;
            int i11 = i10 % 2;
        }

        public AFa1zSDK(Map<String, Object> map, Context context) {
            this.values = map;
            this.AFKeystoreWrapper = context;
            put(AFInAppEventParameterName(), AFInAppEventType());
        }

        private String AFInAppEventParameterName() {
            int i10 = afDebugLog + 81;
            afRDLog = i10 % 128;
            int i11 = i10 % 2;
            try {
                String num = Integer.toString(Build.VERSION.SDK_INT);
                Map<String, Object> map = this.values;
                Object[] objArr = new Object[1];
                AFKeystoreWrapper((byte) (112 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 1243201807 - (Process.myTid() >> 22), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 68, (-2109977116) + Color.argb(0, 0, 0, 0), (short) TextUtils.getOffsetBefore("", 0), objArr);
                String obj = map.get(((String) objArr[0]).intern()).toString();
                Map<String, Object> map2 = this.values;
                Object[] objArr2 = new Object[1];
                AFKeystoreWrapper((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) - 3), 1243201817 - ((byte) KeyEvent.getModifierMetaStateMask()), (-74) - TextUtils.getOffsetAfter("", 0), (-2109977115) - View.resolveSizeAndState(0, 0, 0), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), objArr2);
                String obj2 = map2.get(((String) objArr2[0]).intern()).toString();
                if (obj2 == null) {
                    int i12 = afRDLog + 1;
                    afDebugLog = i12 % 128;
                    int i13 = i12 % 2;
                    Object[] objArr3 = new Object[1];
                    AFKeystoreWrapper((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 51), 1243201822 + (ViewConfiguration.getEdgeSlop() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) - 71, (-2109977136) - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), objArr3);
                    obj2 = ((String) objArr3[0]).intern();
                }
                StringBuilder sb2 = new StringBuilder(obj);
                sb2.reverse();
                StringBuilder values = values(num, obj2, sb2.toString());
                int length = values.length();
                if (length > 4) {
                    values.delete(4, length);
                } else {
                    while (length < 4) {
                        int i14 = afRDLog + 57;
                        afDebugLog = i14 % 128;
                        int i15 = i14 % 2;
                        length++;
                        values.append(PolyshapeWriter.KEY_LINE);
                    }
                }
                Object[] objArr4 = new Object[1];
                AFKeystoreWrapper((byte) ((-113) - TextUtils.indexOf("", "", 0, 0)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1243201829, (-76) - (ViewConfiguration.getTapTimeout() >> 16), (Process.myTid() >> 22) - 2109977106, (short) ((-1) - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0)), objArr4);
                values.insert(0, ((String) objArr4[0]).intern());
                return values.toString();
            } catch (Exception e10) {
                Object[] objArr5 = new Object[1];
                AFKeystoreWrapper((byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 22), 1243201831 - TextUtils.indexOf("", ""), (ViewConfiguration.getDoubleTapTimeout() >> 16) - 39, (-2109977180) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (short) (Process.myTid() >> 22), objArr5);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr6 = new Object[1];
                AFInAppEventParameterName(39 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 42, 262 - View.getDefaultSize(0, 0), false, "\u000e\u0007\u0006ￂ\t\u0007\u0010\u0007\u0014\u0003\u0016\u000b\u0010\tￂ\r\u0007\bￂ\r\u0007\u001bￂ\u0019\u000b\u0016\nￂ\u0007\u001a\u0005\u0007\u0012\u0016\u000b\u0011\u0010ￜￂ\b\u0003\u000b", objArr6);
                sb3.append(((String) objArr6[0]).intern());
                sb3.append(e10);
                AFLogger.afRDLog(sb3.toString());
                Object[] objArr7 = new Object[1];
                AFKeystoreWrapper((byte) (63 - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0, 0)), TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0) + 1243201871, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 73, (-2109977107) - ImageFormat.getBitsPerPixel(0), (short) ((-1) - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT)), objArr7);
                return ((String) objArr7[0]).intern();
            }
        }

        private String AFInAppEventType() {
            String obj;
            int i10;
            try {
                Map<String, Object> map = this.values;
                Object[] objArr = new Object[1];
                AFKeystoreWrapper((byte) (112 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1243201807 - (Process.myPid() >> 22), (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 67, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 2109977116, (short) KeyEvent.getDeadChar(0, 0), objArr);
                String obj2 = map.get(((String) objArr[0]).intern()).toString();
                Map<String, Object> map2 = this.values;
                Object[] objArr2 = new Object[1];
                AFInAppEventParameterName(TextUtils.getTrimmedLength("") + 8, 15 - (Process.myTid() >> 22), 271 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), false, "\u000f\b�\u0002\uffde\ufffb\u000e\uffff\u0000\u0003\f\r\u000e￦\ufffb", objArr2);
                String obj3 = map2.get(((String) objArr2[0]).intern()).toString();
                Object[] objArr3 = new Object[1];
                AFInAppEventParameterName(1 - (KeyEvent.getMaxKeyCode() >> 16), KeyEvent.getDeadChar(0, 0) + 5, 219 - View.combineMeasuredStates(0, 0), true, "\u0003\u0001\ufffb\u0006\ufffb", objArr3);
                String intern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                AFInAppEventParameterName(-TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), TextUtils.indexOf("", PolyshapeWriter.KEY_POINT) + 6, 237 - (ViewConfiguration.getTapTimeout() >> 16), false, "￥￨-\u001e￩", objArr4);
                String replaceAll = intern.replaceAll(((String) objArr4[0]).intern(), "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(obj2);
                sb2.append(obj3);
                sb2.append(replaceAll);
                String AFInAppEventParameterName2 = AFb1vSDK.AFInAppEventParameterName(sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append("");
                sb3.append(AFInAppEventParameterName2.substring(0, 16));
                obj = sb3.toString();
            } catch (Exception e10) {
                Object[] objArr5 = new Object[1];
                AFKeystoreWrapper((byte) (Color.red(0) + 61), 1243201876 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "") - 41, View.MeasureSpec.getMode(0) - 2109977110, (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
                StringBuilder sb4 = new StringBuilder();
                Object[] objArr6 = new Object[1];
                AFKeystoreWrapper((byte) (1 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1243201912, (-35) - TextUtils.getTrimmedLength(""), (-2109977111) - Gravity.getAbsoluteGravity(0, 0), (short) (ViewConfiguration.getLongPressTimeout() >> 16), objArr6);
                sb4.append(((String) objArr6[0]).intern());
                sb4.append(e10);
                AFLogger.afRDLog(sb4.toString());
                StringBuilder sb5 = new StringBuilder();
                sb5.append("");
                Object[] objArr7 = new Object[1];
                AFKeystoreWrapper((byte) (TextUtils.indexOf("", "") + 40), AndroidCharacter.getMirror(PolyshapeWriter.KEY_POINT) + 49524, (-62) - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0, 0), (-2109977115) - (ViewConfiguration.getLongPressTimeout() >> 16), (short) (ViewConfiguration.getLongPressTimeout() >> 16), objArr7);
                sb5.append(((String) objArr7[0]).intern());
                obj = sb5.toString();
            }
            String str = obj;
            try {
                Context context = this.AFKeystoreWrapper;
                Object[] objArr8 = new Object[1];
                AFKeystoreWrapper((byte) (61 - Color.green(0)), 1243201973 - (ViewConfiguration.getJumpTapTimeout() >> 16), Color.blue(0) - 42, (-2109977117) - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT), (short) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), objArr8);
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter(((String) objArr8[0]).intern()));
                int i11 = -2700;
                if (registerReceiver != null) {
                    int i12 = afDebugLog + 121;
                    afRDLog = i12 % 128;
                    int i13 = i12 % 2;
                    Object[] objArr9 = new Object[1];
                    AFKeystoreWrapper((byte) (78 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 1243202009 - (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) - 68, TextUtils.getOffsetAfter("", 0) - 2109977097, (short) TextUtils.getCapsMode("", 0, 0), objArr9);
                    i11 = registerReceiver.getIntExtra(((String) objArr9[0]).intern(), -2700);
                }
                String str2 = this.AFKeystoreWrapper.getApplicationInfo().nativeLibraryDir;
                if (str2 != null) {
                    int i14 = afRDLog + 67;
                    afDebugLog = i14 % 128;
                    int i15 = i14 % 2;
                    Object[] objArr10 = new Object[1];
                    AFInAppEventParameterName(KeyEvent.getDeadChar(0, 0) + 3, 3 - Color.argb(0, 0, 0, 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 244, true, "￪￬,", objArr10);
                    if (str2.contains(((String) objArr10[0]).intern())) {
                        int i16 = afRDLog + 55;
                        afDebugLog = i16 % 128;
                        int i17 = i16 % 2;
                        i10 = 1;
                        Context context2 = this.AFKeystoreWrapper;
                        Object[] objArr11 = new Object[1];
                        AFKeystoreWrapper((byte) (31 - (ViewConfiguration.getEdgeSlop() >> 16)), 1243202018 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0), (-73) - KeyEvent.keyCodeFromString(""), (-2109977098) - Drawable.resolveOpacity(0, 0), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), objArr11);
                        int size = ((SensorManager) context2.getSystemService(((String) objArr11[0]).intern())).getSensorList(-1).size();
                        StringBuilder sb6 = new StringBuilder();
                        Object[] objArr12 = new Object[1];
                        AFKeystoreWrapper((byte) ((KeyEvent.getMaxKeyCode() >> 16) + 64), 1243202023 - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 79, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 2109977116, (short) View.resolveSize(0, 0), objArr12);
                        sb6.append(((String) objArr12[0]).intern());
                        sb6.append(i11);
                        Object[] objArr13 = new Object[1];
                        AFInAppEventParameterName(2 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2, (ViewConfiguration.getTapTimeout() >> 16) + 247, true, ")ￗ", objArr13);
                        sb6.append(((String) objArr13[0]).intern());
                        sb6.append(i10);
                        Object[] objArr14 = new Object[1];
                        AFInAppEventParameterName(-ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2, 245 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), false, "'ￚ", objArr14);
                        sb6.append(((String) objArr14[0]).intern());
                        sb6.append(size);
                        Object[] objArr15 = new Object[1];
                        AFInAppEventParameterName(1 - Drawable.resolveOpacity(0, 0), 2 - TextUtils.getOffsetBefore("", 0), View.MeasureSpec.getMode(0) + 243, false, "%ￛ", objArr15);
                        sb6.append(((String) objArr15[0]).intern());
                        sb6.append(this.values.size());
                        String obj4 = sb6.toString();
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(str);
                        sb7.append(C0109AFa1zSDK.AFInAppEventType(obj4));
                        String obj5 = sb7.toString();
                        int i18 = afDebugLog + 67;
                        afRDLog = i18 % 128;
                        int i19 = i18 % 2;
                        return obj5;
                    }
                }
                int i20 = afRDLog + 11;
                afDebugLog = i20 % 128;
                int i21 = i20 % 2;
                i10 = 0;
                Context context22 = this.AFKeystoreWrapper;
                Object[] objArr112 = new Object[1];
                AFKeystoreWrapper((byte) (31 - (ViewConfiguration.getEdgeSlop() >> 16)), 1243202018 - TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0), (-73) - KeyEvent.keyCodeFromString(""), (-2109977098) - Drawable.resolveOpacity(0, 0), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), objArr112);
                int size2 = ((SensorManager) context22.getSystemService(((String) objArr112[0]).intern())).getSensorList(-1).size();
                StringBuilder sb62 = new StringBuilder();
                Object[] objArr122 = new Object[1];
                AFKeystoreWrapper((byte) ((KeyEvent.getMaxKeyCode() >> 16) + 64), 1243202023 - TextUtils.indexOf("", PolyshapeWriter.KEY_POINT), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 79, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 2109977116, (short) View.resolveSize(0, 0), objArr122);
                sb62.append(((String) objArr122[0]).intern());
                sb62.append(i11);
                Object[] objArr132 = new Object[1];
                AFInAppEventParameterName(2 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2, (ViewConfiguration.getTapTimeout() >> 16) + 247, true, ")ￗ", objArr132);
                sb62.append(((String) objArr132[0]).intern());
                sb62.append(i10);
                Object[] objArr142 = new Object[1];
                AFInAppEventParameterName(-ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2, 245 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), false, "'ￚ", objArr142);
                sb62.append(((String) objArr142[0]).intern());
                sb62.append(size2);
                Object[] objArr152 = new Object[1];
                AFInAppEventParameterName(1 - Drawable.resolveOpacity(0, 0), 2 - TextUtils.getOffsetBefore("", 0), View.MeasureSpec.getMode(0) + 243, false, "%ￛ", objArr152);
                sb62.append(((String) objArr152[0]).intern());
                sb62.append(this.values.size());
                String obj42 = sb62.toString();
                StringBuilder sb72 = new StringBuilder();
                sb72.append(str);
                sb72.append(C0109AFa1zSDK.AFInAppEventType(obj42));
                String obj52 = sb72.toString();
                int i182 = afDebugLog + 67;
                afRDLog = i182 % 128;
                int i192 = i182 % 2;
                return obj52;
            } catch (Exception e11) {
                Object[] objArr16 = new Object[1];
                AFKeystoreWrapper((byte) (91 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1243202024 - (ViewConfiguration.getWindowTouchSlop() >> 8), Color.alpha(0) - 63, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 2109977110, (short) (TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0) + 1), objArr16);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr16[0]).intern(), e11);
                StringBuilder sb8 = new StringBuilder();
                Object[] objArr17 = new Object[1];
                AFKeystoreWrapper((byte) (ExpandableListView.getPackedPositionGroup(0L) + 2), 1243201913 - TextUtils.indexOf("", "", 0), (-35) - View.resolveSizeAndState(0, 0, 0), TextUtils.indexOf("", PolyshapeWriter.KEY_POINT) - 2109977110, (short) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr17);
                sb8.append(((String) objArr17[0]).intern());
                sb8.append(e11);
                AFLogger.afRDLog(sb8.toString());
                StringBuilder sb9 = new StringBuilder();
                sb9.append(str);
                Object[] objArr18 = new Object[1];
                AFKeystoreWrapper((byte) ((-34) - (ViewConfiguration.getEdgeSlop() >> 16)), 1243202038 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 63, TextUtils.getOffsetBefore("", 0) - 2109977111, (short) Drawable.resolveOpacity(0, 0), objArr18);
                sb9.append(((String) objArr18[0]).intern());
                return sb9.toString();
            }
        }

        private static void AFKeystoreWrapper(byte b10, int i10, int i11, int i12, short s10, Object[] objArr) {
            String obj;
            synchronized (AFf1mSDK.AFKeystoreWrapper) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = AFInAppEventParameterName;
                    int i14 = i11 + i13;
                    int i15 = i14 == -1 ? 1 : 0;
                    if (i15 != 0) {
                        byte[] bArr = afInfoLog;
                        i14 = bArr != null ? (byte) (bArr[valueOf + i10] + i13) : (short) (AFLogger[valueOf + i10] + i13);
                    }
                    if (i14 > 0) {
                        AFf1mSDK.AFInAppEventParameterName = ((i10 + i14) - 2) + valueOf + i15;
                        char c10 = (char) (i12 + AFInAppEventType);
                        AFf1mSDK.valueOf = c10;
                        sb2.append(c10);
                        AFf1mSDK.values = AFf1mSDK.valueOf;
                        AFf1mSDK.AFInAppEventType = 1;
                        while (AFf1mSDK.AFInAppEventType < i14) {
                            byte[] bArr2 = afInfoLog;
                            if (bArr2 != null) {
                                int i16 = AFf1mSDK.AFInAppEventParameterName;
                                AFf1mSDK.AFInAppEventParameterName = i16 - 1;
                                AFf1mSDK.valueOf = (char) (AFf1mSDK.values + (((byte) (bArr2[i16] + s10)) ^ b10));
                            } else {
                                short[] sArr = AFLogger;
                                int i17 = AFf1mSDK.AFInAppEventParameterName;
                                AFf1mSDK.AFInAppEventParameterName = i17 - 1;
                                AFf1mSDK.valueOf = (char) (AFf1mSDK.values + (((short) (sArr[i17] + s10)) ^ b10));
                            }
                            sb2.append(AFf1mSDK.valueOf);
                            AFf1mSDK.values = AFf1mSDK.valueOf;
                            AFf1mSDK.AFInAppEventType++;
                        }
                    }
                    obj = sb2.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            objArr[0] = obj;
        }

        static void valueOf() {
            afInfoLog = new byte[]{108, 99, -126, 110, 97, -105, 107, -102, 122, -106, 106, Ascii.VT, -16, Ascii.DC2, -19, -62, 57, -37, 36, -41, 36, 53, -114, 117, Ascii.RS, -31, Ascii.CAN, -67, 77, -2, Ascii.DLE, -95, 80, -21, Ascii.DLE, -95, 83, 19, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.US, -7, 5, -25, Ascii.GS, -29, Ascii.DC4, -83, 86, Ascii.NAK, 19, -23, -30, 17, -84, 77, -2, -16, -13, 54, 8, -27, Ascii.DC4, -83, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, -109, 65, -70, -51, 52, 54, -42, 107, -121, 60, -57, 118, -124, -60, 56, -56, 46, -46, 48, -54, 52, -61, 122, -127, -62, -60, 62, 53, -58, 123, -122, -51, 52, 54, 54, Ascii.EM, -31, -33, 50, -61, -28, -50, -3, 4, -9, 6, 9, 0, -23, 17, 71, -70, -10, 9, -16, 85, -71, -14, Ascii.VT, 9, -23, 84, -72, 3, -8, 73, ByteSourceJsonBootstrapper.UTF8_BOM_2, -5, 7, -9, 17, -19, Ascii.SI, -11, Ascii.VT, -4, 69, -66, -3, -5, 1, 10, -7, 47, 41, -42, -28, Ascii.GS, -48, -3, Ascii.FS, -44, -41, 45, -29, 44, -44, 43, 41, -41, -62, -61, -60, 48, -60, 56, -39, 59, 58, 48, -52, 61, 46, -62, 41, -3, -62, 59, -56, 44, 63, Ascii.SO, -121, 59, 52, -52, 59, 56, 6, -9, -58, -57, -64, 51, -53, 48, -66, -80, 76, 94, -94, SignedBytes.MAX_POWER_OF_TWO, -72, 78, 69, -68, Ascii.FS, -29, Ascii.SUB, Ascii.SYN, -19, 88, -90, 91, 86, Ascii.RS, -32, -85, 82, 80, 80, Ascii.DEL, -121, -71, 84, -91, -46, 51, -46, -37, ByteSourceJsonBootstrapper.UTF8_BOM_1, -34, Ascii.FS, -31, Ascii.US, -31, Ascii.RS, -97, 97, -97, Ascii.DC4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            AFInAppEventParameterName = 79;
            valueOf = -1243201807;
            AFInAppEventType = 2109977213;
            afErrorLog = 168;
        }

        private static StringBuilder values(String... strArr) {
            int charAt;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 3; i10++) {
                arrayList.add(Integer.valueOf(strArr[i10].length()));
            }
            Collections.sort(arrayList);
            int intValue = ((Integer) arrayList.get(0)).intValue();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < intValue; i11++) {
                int i12 = afDebugLog + 9;
                afRDLog = i12 % 128;
                int i13 = i12 % 2;
                Integer num = null;
                for (int i14 = 0; i14 < 3; i14++) {
                    int i15 = afRDLog + 97;
                    afDebugLog = i15 % 128;
                    if (i15 % 2 != 0) {
                        charAt = strArr[i14].charAt(i11);
                        int i16 = 96 / 0;
                        if (num == null) {
                            num = Integer.valueOf(charAt);
                        }
                        charAt ^= num.intValue();
                        int i17 = afRDLog + 25;
                        afDebugLog = i17 % 128;
                        int i18 = i17 % 2;
                        num = Integer.valueOf(charAt);
                    } else {
                        charAt = strArr[i14].charAt(i11);
                        if (num == null) {
                            num = Integer.valueOf(charAt);
                        }
                        charAt ^= num.intValue();
                        int i172 = afRDLog + 25;
                        afDebugLog = i172 % 128;
                        int i182 = i172 % 2;
                        num = Integer.valueOf(charAt);
                    }
                }
                sb2.append(Integer.toHexString(num.intValue()));
            }
            return sb2;
        }

        private static void AFInAppEventParameterName(int i10, int i11, int i12, boolean z10, String str, Object[] objArr) {
            String str2;
            char[] cArr = str;
            if (str != null) {
                cArr = str.toCharArray();
            }
            char[] cArr2 = cArr;
            synchronized (AFf1oSDK.AFKeystoreWrapper) {
                try {
                    char[] cArr3 = new char[i11];
                    AFf1oSDK.values = 0;
                    while (true) {
                        int i13 = AFf1oSDK.values;
                        if (i13 >= i11) {
                            break;
                        }
                        AFf1oSDK.valueOf = cArr2[i13];
                        cArr3[AFf1oSDK.values] = (char) (AFf1oSDK.valueOf + i12);
                        int i14 = AFf1oSDK.values;
                        cArr3[i14] = (char) (cArr3[i14] - afErrorLog);
                        AFf1oSDK.values = i14 + 1;
                    }
                    if (i10 > 0) {
                        AFf1oSDK.AFInAppEventParameterName = i10;
                        char[] cArr4 = new char[i11];
                        System.arraycopy(cArr3, 0, cArr4, 0, i11);
                        int i15 = AFf1oSDK.AFInAppEventParameterName;
                        System.arraycopy(cArr4, 0, cArr3, i11 - i15, i15);
                        int i16 = AFf1oSDK.AFInAppEventParameterName;
                        System.arraycopy(cArr4, i16, cArr3, 0, i11 - i16);
                    }
                    if (z10) {
                        char[] cArr5 = new char[i11];
                        AFf1oSDK.values = 0;
                        while (true) {
                            int i17 = AFf1oSDK.values;
                            if (i17 >= i11) {
                                break;
                            }
                            cArr5[i17] = cArr3[(i11 - i17) - 1];
                            AFf1oSDK.values = i17 + 1;
                        }
                        cArr3 = cArr5;
                    }
                    str2 = new String(cArr3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            objArr[0] = str2;
        }
    }

    static {
        valueOf();
        TextUtils.indexOf("", "", 0, 0);
        TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT);
        ViewConfiguration.getPressedStateDuration();
        AndroidCharacter.getMirror(PolyshapeWriter.KEY_POINT);
        ExpandableListView.getPackedPositionForGroup(0);
        View.MeasureSpec.getMode(0);
        ViewConfiguration.getMaximumDrawingCacheSize();
        ExpandableListView.getPackedPositionChild(0L);
        SystemClock.uptimeMillis();
        int i10 = afRDLog + 75;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
    }

    private static void AFInAppEventParameterName(StringBuilder sb2) {
        Object obj;
        Object obj2;
        String intern;
        int i10;
        Object obj3;
        AFKeystoreWrapper("㕏繙鹻\uf8d6깮ጹ牝ᲀὣ\u0603\u0e6d㇗쇴쓿᳙줷ϛ\ud9bb犐꿩褄\u06dd塼뭚㭽䊚", 25 - KeyEvent.getDeadChar(0, 0), new Object[1]);
        if (!AFInAppEventType(((String) r3[0]).intern())) {
            Object[] objArr = new Object[1];
            values("ጧ", 61211 - TextUtils.getOffsetAfter("", 0), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            AFKeystoreWrapper("ৡ끩", 1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
            obj = objArr2[0];
        }
        sb2.append(((String) obj).intern());
        Object[] objArr3 = new Object[1];
        AFKeystoreWrapper("㕏繙鹻\uf8d6깮ጹ牝ᲀ槌\uf70d\ue777⭥㟣ᶇ皊ꡊ\ue7d9嘶渮锅叟힝㭽䊚", 23 - View.MeasureSpec.getSize(0), objArr3);
        if (!AFInAppEventType(((String) objArr3[0]).intern())) {
            Object[] objArr4 = new Object[1];
            values("ጧ", Color.argb(0, 0, 0, 0) + 61211, objArr4);
            obj2 = objArr4[0];
        } else {
            Object[] objArr5 = new Object[1];
            AFKeystoreWrapper("ৡ끩", 1 - TextUtils.getOffsetBefore("", 0), objArr5);
            obj2 = objArr5[0];
        }
        sb2.append(((String) obj2).intern());
        Object[] objArr6 = new Object[1];
        AFKeystoreWrapper("㕏繙鹻\uf8d6깮ጹ牝ᲀὣ\u0603ꭸꎸˎ劀ݮ潏仹斦徸ة", 20 - TextUtils.getOffsetBefore("", 0), objArr6);
        if (AFInAppEventType(((String) objArr6[0]).intern())) {
            Object[] objArr7 = new Object[1];
            AFKeystoreWrapper("ৡ끩", -TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0), objArr7);
            intern = ((String) objArr7[0]).intern();
            i10 = AFLogger + 25;
            afRDLog = i10 % 128;
        } else {
            Object[] objArr8 = new Object[1];
            values("ጧ", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 61210, objArr8);
            intern = ((String) objArr8[0]).intern();
            i10 = afRDLog + 9;
            AFLogger = i10 % 128;
        }
        int i11 = i10 % 2;
        sb2.append(intern);
        Object[] objArr9 = new Object[1];
        values("፶睸\udb71㽦荼\ue77b䭵꼾㍱靻ﭩ弲ꍎݨ歰", 25602 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr9);
        if (AFInAppEventType(((String) objArr9[0]).intern())) {
            Object[] objArr10 = new Object[1];
            AFKeystoreWrapper("ৡ끩", 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr10);
            obj3 = objArr10[0];
        } else {
            Object[] objArr11 = new Object[1];
            values("ጧ", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 61211, objArr11);
            obj3 = objArr11[0];
        }
        sb2.append(((String) obj3).intern());
    }

    private static String AFInAppEventType(Context context) {
        int i10 = AFLogger + 9;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            int i12 = AFLogger + 61;
            afRDLog = i12 % 128;
            int i13 = i12 % 2;
            return str;
        } catch (PackageManager.NameNotFoundException e10) {
            Object[] objArr = new Object[1];
            AFKeystoreWrapper("ꐥ闚衏\u17fc挷铒甲⎝悜쩲燬貘㕏繙뼿ꌏ㙑\ufb0c顷쉃ื☨顷쉃捨糖ຝ啴㱳⬕", 29 - ExpandableListView.getPackedPositionGroup(0L), objArr);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr[0]).intern(), e10);
            return null;
        }
    }

    private static String AFKeystoreWrapper(String str) {
        int i10 = afRDLog + 97;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
        String num = Integer.toString(Integer.parseInt(str, 2), 16);
        int i12 = afRDLog + LocationRequest.PRIORITY_NO_POWER;
        AFLogger = i12 % 128;
        if (i12 % 2 != 0) {
            return num;
        }
        throw null;
    }

    private static String valueOf(Context context, StringBuilder sb2) {
        Object obj;
        int i10;
        StringBuilder sb3 = new StringBuilder();
        String packageName = context.getPackageName();
        String valueOf2 = valueOf(packageName);
        Object[] objArr = new Object[1];
        AFKeystoreWrapper("ৡ끩", -ExpandableListView.getPackedPositionChild(0L), objArr);
        sb2.append(((String) objArr[0]).intern());
        sb3.append(valueOf2);
        if (values(context) == null) {
            Object[] objArr2 = new Object[1];
            values("ጧ", 61211 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr2);
            obj = objArr2[0];
        } else {
            Object[] objArr3 = new Object[1];
            AFKeystoreWrapper("ৡ끩", Color.red(0) + 1, objArr3);
            obj = objArr3[0];
        }
        sb2.append(((String) obj).intern());
        sb3.append(packageName);
        String AFInAppEventType2 = AFInAppEventType(context);
        if (AFInAppEventType2 == null) {
            int i11 = AFLogger + 93;
            afRDLog = i11 % 128;
            int i12 = i11 % 2;
            Object[] objArr4 = new Object[1];
            values("ጧ", MotionEvent.axisFromString("") + 61212, objArr4);
            sb2.append(((String) objArr4[0]).intern());
            sb3.append(packageName);
            i10 = AFLogger + 45;
            afRDLog = i10 % 128;
        } else {
            Object[] objArr5 = new Object[1];
            AFKeystoreWrapper("ৡ끩", (Process.myPid() >> 22) + 1, objArr5);
            sb2.append(((String) objArr5[0]).intern());
            sb3.append(AFInAppEventType2);
            i10 = afRDLog + 61;
            AFLogger = i10 % 128;
        }
        int i13 = i10 % 2;
        sb3.append(Boolean.TRUE.toString());
        return sb3.toString();
    }

    private static String values(Context context) {
        Properties properties = System.getProperties();
        AFKeystoreWrapper("蜱\u200a騝燆\ue5a7氖\uef59ᯍ\uf213ꖆ賰\uf688膸㓮", 14 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), new Object[1]);
        String str = null;
        if (!(!properties.containsKey(((String) r6[0]).intern()))) {
            try {
                String path = context.getCacheDir().getPath();
                Object[] objArr = new Object[1];
                values("ጸ\ue925\ue7d4ﶇ層\uf0e7", ExpandableListView.getPackedPositionChild(0L) + 64082, objArr);
                String replace = path.replace(((String) objArr[0]).intern(), "");
                Object[] objArr2 = new Object[1];
                AFKeystoreWrapper("파먄恑ﾐ汖ꉠ瑃ﷅ앾훀", ImageFormat.getBitsPerPixel(0) + 11, objArr2);
                Matcher matcher = Pattern.compile(((String) objArr2[0]).intern()).matcher(replace);
                if (matcher.find()) {
                    int i10 = afRDLog + 39;
                    AFLogger = i10 % 128;
                    int i11 = i10 % 2;
                    str = matcher.group(1);
                    int i12 = afRDLog + 79;
                    AFLogger = i12 % 128;
                    int i13 = i12 % 2;
                }
            } catch (Exception e10) {
                Object[] objArr3 = new Object[1];
                values("ፑ慙\uf720䗶\udbce⦘븭ప舀႐暦ﭷ䥗\udf54ⷦꎷㆄ虠ᐼ橊\uf8cb亭썩兆", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 29230, objArr3);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr3[0]).intern(), e10);
                AFb1nSDK AFInAppEventType2 = AFb1nSDK.AFInAppEventType();
                Object[] objArr4 = new Object[1];
                values("ፔ刚醸흛ᛨ喝鬼\udab9\u187a忢麆\udc25ϛ䅂胸잓ԩ", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 16740, objArr4);
                String intern = ((String) objArr4[0]).intern();
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr5 = new Object[1];
                values("ፑ尿웨팚롞蚄鏵磮䔠刔㢞\u05cbዧｸ쑮튓뿄萄鄴縦䒻凑㸑ୂဿﺳ쯠퀊뵋诈邸緺䨔坙㶑ઢ៲ﰯ쥛ퟀ벏", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 60106, objArr5);
                sb2.append(((String) objArr5[0]).intern());
                sb2.append(e10);
                AFInAppEventType2.AFKeystoreWrapper(intern, sb2.toString());
                return null;
            }
        }
        int i14 = afRDLog + 41;
        AFLogger = i14 % 128;
        int i15 = i14 % 2;
        return str;
    }

    private static boolean AFInAppEventType(String str) {
        int i10 = AFLogger + 13;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        try {
            Class.forName(str);
            int i12 = afRDLog + 3;
            AFLogger = i12 % 128;
            int i13 = i12 % 2;
            return true;
        } catch (ClassNotFoundException e10) {
            Object[] objArr = new Object[1];
            values("\u137e殷\ue2f2礂\uf03a佻잖廲햢ⱜꭇ≩몇ㆀ裻ܥ鹒ᕺ涥", Process.getGidForName("") + 30932, objArr);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr[0]).intern(), e10);
            return false;
        }
    }

    private static void AFKeystoreWrapper(String str, int i10, Object[] objArr) {
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1jSDK.AFKeystoreWrapper) {
            try {
                char[] cArr3 = new char[cArr2.length];
                AFf1jSDK.AFInAppEventType = 0;
                char[] cArr4 = new char[2];
                while (true) {
                    int i11 = AFf1jSDK.AFInAppEventType;
                    if (i11 < cArr2.length) {
                        cArr4[0] = cArr2[i11];
                        cArr4[1] = cArr2[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr4[1];
                            char c11 = cArr4[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + values)) ^ ((c11 >>> 5) + AFKeystoreWrapper)));
                            cArr4[1] = c12;
                            cArr4[0] = (char) (c11 - (((c12 >>> 5) + AFInAppEventParameterName) ^ ((c12 + i12) ^ ((c12 << 4) + AFInAppEventType))));
                            i12 -= 40503;
                        }
                        int i14 = AFf1jSDK.AFInAppEventType;
                        cArr3[i14] = cArr4[0];
                        cArr3[i14 + 1] = cArr4[1];
                        AFf1jSDK.AFInAppEventType = i14 + 2;
                    } else {
                        str2 = new String(cArr3, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }

    private static String valueOf(String str) {
        Object[] objArr = new Object[1];
        values("ጹ", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 44249, objArr);
        if (!str.contains(((String) objArr[0]).intern())) {
            int i10 = AFLogger;
            int i11 = i10 + 51;
            afRDLog = i11 % 128;
            int i12 = i11 % 2;
            int i13 = i10 + 3;
            afRDLog = i13 % 128;
            int i14 = i13 % 2;
            return str;
        }
        Object[] objArr2 = new Object[1];
        AFKeystoreWrapper("ᦵ馠", TextUtils.lastIndexOf("", PolyshapeWriter.KEY_POINT, 0, 0) + 3, objArr2);
        String[] split = str.split(((String) objArr2[0]).intern());
        int length = split.length;
        StringBuilder sb2 = new StringBuilder();
        int i15 = length - 1;
        sb2.append(split[i15]);
        Object[] objArr3 = new Object[1];
        values("ጹ", (ViewConfiguration.getTouchSlop() >> 8) + 44249, objArr3);
        sb2.append(((String) objArr3[0]).intern());
        int i16 = 1;
        while (i16 < i15) {
            int i17 = afRDLog + 71;
            AFLogger = i17 % 128;
            if (i17 % 2 == 0) {
                sb2.append(split[i16]);
                Object[] objArr4 = new Object[1];
                values("ጹ", 44250 % TextUtils.indexOf((CharSequence) "", 'C'), objArr4);
                sb2.append(((String) objArr4[0]).intern());
                i16 += 87;
            } else {
                sb2.append(split[i16]);
                Object[] objArr5 = new Object[1];
                values("ጹ", TextUtils.indexOf("", PolyshapeWriter.KEY_POINT) + 44250, objArr5);
                sb2.append(((String) objArr5[0]).intern());
                i16++;
            }
        }
        sb2.append(split[0]);
        return sb2.toString();
    }

    static String values(Context context, long j10) {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        Object[] objArr = new Object[1];
        AFKeystoreWrapper("㕏繙鹻\uf8d6깮ጹ牝ᲀ᳙줷笁囤⻳䂉륤㱾るי\uea08혰笁囤⻳䂉륤㱾焫뗢㕏繙挷铒꩞羉", Color.alpha(0) + 34, objArr);
        if (AFInAppEventType(((String) objArr[0]).intern())) {
            int i10 = AFLogger + 29;
            afRDLog = i10 % 128;
            int i11 = i10 % 2;
            Object[] objArr2 = new Object[1];
            AFKeystoreWrapper("ৡ끩", -TextUtils.indexOf("", PolyshapeWriter.KEY_POINT, 0), objArr2);
            obj = objArr2[0];
        } else {
            Object[] objArr3 = new Object[1];
            values("ጧ", (-16716005) - Color.rgb(0, 0, 0), objArr3);
            obj = objArr3[0];
        }
        sb3.append(((String) obj).intern());
        sb2.append(valueOf(context, sb3));
        try {
            long j11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
            Object[] objArr4 = new Object[1];
            values("፮沭\uece8氧\uec36涕\uedc8浯\ued6b溨\ueed6渾\uee7b澝\uefd0漉\uef54梾", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 32707, objArr4);
            sb2.append(new SimpleDateFormat(((String) objArr4[0]).intern(), Locale.US).format(new Date(j11)));
            int i12 = afRDLog + 31;
            AFLogger = i12 % 128;
            int i13 = i12 % 2;
            sb2.append(j10);
            AFInAppEventParameterName(sb4);
            return values(values(values(values(sb2.toString()), sb3.toString(), 17), sb4.toString(), 27), Long.valueOf(j10));
        } catch (PackageManager.NameNotFoundException e10) {
            Object[] objArr5 = new Object[1];
            values("፰➻竱贏쁛ᒟ⿂戃딌졳Რ垔橖봂\uf187ұ忪鈫ꔕ漣ೌ䜞驱굾\ue1a0㓃伓艀", (Process.myPid() >> 22) + 13513, objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
            Object[] objArr6 = new Object[1];
            AFKeystoreWrapper("彔⃰᱙\uf48a绣\ud89eć쀖訡痔䘔\udf4cꊁጯ䴞\u0ba5獰宸郳硄郳硄\ue05c\ue70b\uf38b楋ꣻ価驿쇸鍬ڂ", 32 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr6);
            return ((String) objArr6[0]).intern();
        }
    }

    static void valueOf() {
        values = (char) 10958;
        AFInAppEventParameterName = (char) 11895;
        AFKeystoreWrapper = (char) 65176;
        AFInAppEventType = (char) 39991;
        valueOf = -4757938789052771561L;
    }

    private static String values(String str) {
        int i10 = AFLogger + 13;
        afRDLog = i10 % 128;
        int i11 = i10 % 2;
        String AFKeystoreWrapper2 = AFb1vSDK.AFKeystoreWrapper(AFb1vSDK.AFInAppEventParameterName(str));
        int i12 = AFLogger + 15;
        afRDLog = i12 % 128;
        int i13 = i12 % 2;
        return AFKeystoreWrapper2;
    }

    private static String values(String str, Long l10) {
        if (str == null || l10 == null || str.length() != 32) {
            Object[] objArr = new Object[1];
            AFKeystoreWrapper("彔⃰᱙\uf48a绣\ud89eć쀖訡痔䘔\udf4cꊁጯ䴞\u0ba5獰宸郳硄郳硄\ue05c\ue70b\uf38b楋ꣻ価驿쇸鍬ڂ", 32 - Color.green(0), objArr);
            return ((String) objArr[0]).intern();
        }
        StringBuilder sb2 = new StringBuilder(str);
        String obj = l10.toString();
        int i10 = 0;
        for (int i11 = 0; i11 < obj.length(); i11++) {
            i10 += Character.getNumericValue(obj.charAt(i11));
        }
        String hexString = Integer.toHexString(i10);
        sb2.replace(7, hexString.length() + 7, hexString);
        long j10 = 0;
        int i12 = 0;
        while (i12 < sb2.length()) {
            j10 += Character.getNumericValue(sb2.charAt(i12));
            i12++;
            int i13 = afRDLog + 77;
            AFLogger = i13 % 128;
            int i14 = i13 % 2;
        }
        while (j10 > 100) {
            j10 %= 100;
            int i15 = AFLogger + 55;
            afRDLog = i15 % 128;
            int i16 = i15 % 2;
        }
        sb2.insert(23, (int) j10);
        if (j10 < 10) {
            Object[] objArr2 = new Object[1];
            values("ጧ", 61212 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr2);
            sb2.insert(23, ((String) objArr2[0]).intern());
        }
        String obj2 = sb2.toString();
        int i17 = AFLogger + 113;
        afRDLog = i17 % 128;
        int i18 = i17 % 2;
        return obj2;
    }

    private static String values(String str, String str2, int i10) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.setCharAt(i10, AFKeystoreWrapper(str2).charAt(0));
        String obj = sb2.toString();
        int i11 = afRDLog + 81;
        AFLogger = i11 % 128;
        int i12 = i11 % 2;
        return obj;
    }

    private static void values(String str, int i10, Object[] objArr) {
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1pSDK.values) {
            try {
                AFf1pSDK.AFKeystoreWrapper = i10;
                char[] cArr3 = new char[cArr2.length];
                AFf1pSDK.AFInAppEventType = 0;
                while (true) {
                    int i11 = AFf1pSDK.AFInAppEventType;
                    if (i11 < cArr2.length) {
                        cArr3[i11] = (char) ((cArr2[i11] ^ (AFf1pSDK.AFKeystoreWrapper * i11)) ^ valueOf);
                        AFf1pSDK.AFInAppEventType++;
                    } else {
                        str2 = new String(cArr3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }
}
