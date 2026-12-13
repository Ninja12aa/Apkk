package B6;

import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.media.AudioManager;
import android.os.Build;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a implements p {

    /* renamed from: b, reason: collision with root package name */
    public static e f439b;

    /* renamed from: a, reason: collision with root package name */
    public r f440a;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        float streamVolumeDb;
        int allowedCapturePolicy;
        k.f(call, "call");
        try {
            Object obj = call.f8215b;
            k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            String str = call.f8214a;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1758921066:
                        if (!str.equals("getCommunicationDevice")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 31) {
                                throw new b(31);
                            }
                            e eVar = f439b;
                            k.c(eVar);
                            ((i) qVar).c(eVar.e());
                            return;
                        }
                    case -1698305881:
                        if (!str.equals("getDevices")) {
                            break;
                        } else {
                            e eVar2 = f439b;
                            k.c(eVar2);
                            Object obj2 = list.get(0);
                            k.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                            ((i) qVar).c(eVar2.f(((Integer) obj2).intValue()));
                            return;
                        }
                    case -1679670739:
                        if (!str.equals("isMicrophoneMute")) {
                            break;
                        } else {
                            e eVar3 = f439b;
                            k.c(eVar3);
                            ((i) qVar).c(eVar3.m());
                            return;
                        }
                    case -1582239800:
                        if (!str.equals("getStreamMaxVolume")) {
                            break;
                        } else {
                            e eVar4 = f439b;
                            k.c(eVar4);
                            Object obj3 = list.get(0);
                            k.d(obj3, "null cannot be cast to non-null type kotlin.Int");
                            ((i) qVar).c(eVar4.h(((Integer) obj3).intValue()));
                            return;
                        }
                    case -1562927400:
                        if (!str.equals("isSpeakerphoneOn")) {
                            break;
                        } else {
                            e eVar5 = f439b;
                            k.c(eVar5);
                            ((i) qVar).c(eVar5.n());
                            return;
                        }
                    case -1524320654:
                        if (!str.equals("isHapticPlaybackSupported")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 29) {
                                throw new b(29);
                            }
                            k.c(f439b);
                            ((i) qVar).c(e.l());
                            return;
                        }
                    case -1504647535:
                        if (!str.equals("requestAudioFocus")) {
                            break;
                        } else {
                            e eVar6 = f439b;
                            k.c(eVar6);
                            ((i) qVar).c(Boolean.valueOf(eVar6.p(list)));
                            return;
                        }
                    case -1413157019:
                        if (!str.equals("setMicrophoneMute")) {
                            break;
                        } else {
                            e eVar7 = f439b;
                            k.c(eVar7);
                            Object obj4 = list.get(0);
                            k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            eVar7.t(((Boolean) obj4).booleanValue());
                            ((i) qVar).c(null);
                            return;
                        }
                    case -1296413680:
                        if (!str.equals("setSpeakerphoneOn")) {
                            break;
                        } else {
                            e eVar8 = f439b;
                            k.c(eVar8);
                            Object obj5 = list.get(0);
                            k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            eVar8.u(((Boolean) obj5).booleanValue());
                            ((i) qVar).c(null);
                            return;
                        }
                    case -1285190630:
                        if (!str.equals("isBluetoothScoOn")) {
                            break;
                        } else {
                            e eVar9 = f439b;
                            k.c(eVar9);
                            ((i) qVar).c(eVar9.k());
                            return;
                        }
                    case -1197068311:
                        if (!str.equals("adjustStreamVolume")) {
                            break;
                        } else {
                            e eVar10 = f439b;
                            k.c(eVar10);
                            Object obj6 = list.get(0);
                            k.d(obj6, "null cannot be cast to non-null type kotlin.Int");
                            int intValue = ((Integer) obj6).intValue();
                            Object obj7 = list.get(1);
                            k.d(obj7, "null cannot be cast to non-null type kotlin.Int");
                            int intValue2 = ((Integer) obj7).intValue();
                            Object obj8 = list.get(2);
                            k.d(obj8, "null cannot be cast to non-null type kotlin.Int");
                            eVar10.b(intValue, intValue2, ((Integer) obj8).intValue());
                            ((i) qVar).c(null);
                            return;
                        }
                    case -1091382445:
                        if (!str.equals("getMicrophones")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 28) {
                                throw new b(28);
                            }
                            e eVar11 = f439b;
                            k.c(eVar11);
                            ((i) qVar).c(eVar11.g());
                            return;
                        }
                    case -1079290158:
                        if (!str.equals("setAllowedCapturePolicy")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 29) {
                                throw new b(29);
                            }
                            e eVar12 = f439b;
                            k.c(eVar12);
                            Object obj9 = list.get(0);
                            k.d(obj9, "null cannot be cast to non-null type kotlin.Int");
                            eVar12.q(((Integer) obj9).intValue());
                            ((i) qVar).c(null);
                            return;
                        }
                    case -1018676910:
                        if (!str.equals("setBluetoothScoOn")) {
                            break;
                        } else {
                            e eVar13 = f439b;
                            k.c(eVar13);
                            Object obj10 = list.get(0);
                            k.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            eVar13.r(((Boolean) obj10).booleanValue());
                            ((i) qVar).c(null);
                            return;
                        }
                    case -809761226:
                        if (!str.equals("getStreamMinVolume")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 28) {
                                throw new b(28);
                            }
                            e eVar14 = f439b;
                            k.c(eVar14);
                            Object obj11 = list.get(0);
                            k.d(obj11, "null cannot be cast to non-null type kotlin.Int");
                            ((i) qVar).c(eVar14.i(((Integer) obj11).intValue()));
                            return;
                        }
                    case -763512583:
                        if (!str.equals("loadSoundEffects")) {
                            break;
                        } else {
                            e eVar15 = f439b;
                            k.c(eVar15);
                            eVar15.o();
                            ((i) qVar).c(null);
                            return;
                        }
                    case -694417919:
                        if (!str.equals("isMusicActive")) {
                            break;
                        } else {
                            e eVar16 = f439b;
                            k.c(eVar16);
                            AudioManager audioManager = eVar16.f450f;
                            k.c(audioManager);
                            ((i) qVar).c(Boolean.valueOf(audioManager.isMusicActive()));
                            return;
                        }
                    case -580980717:
                        if (!str.equals("startBluetoothSco")) {
                            break;
                        } else {
                            e eVar17 = f439b;
                            k.c(eVar17);
                            AudioManager audioManager2 = eVar17.f450f;
                            k.c(audioManager2);
                            audioManager2.startBluetoothSco();
                            ((i) qVar).c(null);
                            return;
                        }
                    case -445792758:
                        if (!str.equals("setCommunicationDevice")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 31) {
                                throw new b(31);
                            }
                            e eVar18 = f439b;
                            k.c(eVar18);
                            Object obj12 = list.get(0);
                            k.d(obj12, "null cannot be cast to non-null type kotlin.Int");
                            ((i) qVar).c(Boolean.valueOf(eVar18.s(((Integer) obj12).intValue())));
                            return;
                        }
                    case -380792370:
                        if (!str.equals("getStreamVolumeDb")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 28) {
                                throw new b(28);
                            }
                            e eVar19 = f439b;
                            k.c(eVar19);
                            Object obj13 = list.get(0);
                            k.d(obj13, "null cannot be cast to non-null type kotlin.Int");
                            int intValue3 = ((Integer) obj13).intValue();
                            Object obj14 = list.get(1);
                            k.d(obj14, "null cannot be cast to non-null type kotlin.Int");
                            int intValue4 = ((Integer) obj14).intValue();
                            Object obj15 = list.get(2);
                            k.d(obj15, "null cannot be cast to non-null type kotlin.Int");
                            int intValue5 = ((Integer) obj15).intValue();
                            AudioManager audioManager3 = eVar19.f450f;
                            k.c(audioManager3);
                            streamVolumeDb = audioManager3.getStreamVolumeDb(intValue3, intValue4, intValue5);
                            ((i) qVar).c(Float.valueOf(streamVolumeDb));
                            return;
                        }
                    case -75324903:
                        if (!str.equals("getMode")) {
                            break;
                        } else {
                            e eVar20 = f439b;
                            k.c(eVar20);
                            AudioManager audioManager4 = eVar20.f450f;
                            k.c(audioManager4);
                            ((i) qVar).c(Integer.valueOf(audioManager4.getMode()));
                            return;
                        }
                    case 152385829:
                        if (!str.equals("dispatchMediaKeyEvent")) {
                            break;
                        } else {
                            e eVar21 = f439b;
                            k.c(eVar21);
                            Object obj16 = list.get(0);
                            k.d(obj16, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            eVar21.c((Map) obj16);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 160987616:
                        if (!str.equals("getParameters")) {
                            break;
                        } else {
                            e eVar22 = f439b;
                            k.c(eVar22);
                            String str2 = (String) list.get(0);
                            AudioManager audioManager5 = eVar22.f450f;
                            k.c(audioManager5);
                            String parameters = audioManager5.getParameters(str2);
                            k.e(parameters, "getParameters(...)");
                            ((i) qVar).c(parameters);
                            return;
                        }
                    case 186762163:
                        if (!str.equals("stopBluetoothSco")) {
                            break;
                        } else {
                            e eVar23 = f439b;
                            k.c(eVar23);
                            AudioManager audioManager6 = eVar23.f450f;
                            k.c(audioManager6);
                            audioManager6.stopBluetoothSco();
                            ((i) qVar).c(null);
                            return;
                        }
                    case 276698416:
                        if (!str.equals("getStreamVolume")) {
                            break;
                        } else {
                            e eVar24 = f439b;
                            k.c(eVar24);
                            Object obj17 = list.get(0);
                            k.d(obj17, "null cannot be cast to non-null type kotlin.Int");
                            int intValue6 = ((Integer) obj17).intValue();
                            AudioManager audioManager7 = eVar24.f450f;
                            k.c(audioManager7);
                            ((i) qVar).c(Integer.valueOf(audioManager7.getStreamVolume(intValue6)));
                            return;
                        }
                    case 469094495:
                        if (!str.equals("isBluetoothScoAvailableOffCall")) {
                            break;
                        } else {
                            e eVar25 = f439b;
                            k.c(eVar25);
                            AudioManager audioManager8 = eVar25.f450f;
                            k.c(audioManager8);
                            ((i) qVar).c(Boolean.valueOf(audioManager8.isBluetoothScoAvailableOffCall()));
                            return;
                        }
                    case 623794710:
                        if (!str.equals("getRingerMode")) {
                            break;
                        } else {
                            e eVar26 = f439b;
                            k.c(eVar26);
                            AudioManager audioManager9 = eVar26.f450f;
                            k.c(audioManager9);
                            ((i) qVar).c(Integer.valueOf(audioManager9.getRingerMode()));
                            return;
                        }
                    case 935118828:
                        if (!str.equals("setParameters")) {
                            break;
                        } else {
                            e eVar27 = f439b;
                            k.c(eVar27);
                            String str3 = (String) list.get(0);
                            AudioManager audioManager10 = eVar27.f450f;
                            k.c(audioManager10);
                            audioManager10.setParameters(str3);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 954131337:
                        if (!str.equals("adjustVolume")) {
                            break;
                        } else {
                            e eVar28 = f439b;
                            k.c(eVar28);
                            Object obj18 = list.get(0);
                            k.d(obj18, "null cannot be cast to non-null type kotlin.Int");
                            int intValue7 = ((Integer) obj18).intValue();
                            Object obj19 = list.get(1);
                            k.d(obj19, "null cannot be cast to non-null type kotlin.Int");
                            int intValue8 = ((Integer) obj19).intValue();
                            AudioManager audioManager11 = eVar28.f450f;
                            k.c(audioManager11);
                            audioManager11.adjustVolume(intValue7, intValue8);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 976310915:
                        if (!str.equals("isStreamMute")) {
                            break;
                        } else {
                            e eVar29 = f439b;
                            k.c(eVar29);
                            Object obj20 = list.get(0);
                            k.d(obj20, "null cannot be cast to non-null type kotlin.Int");
                            int intValue9 = ((Integer) obj20).intValue();
                            AudioManager audioManager12 = eVar29.f450f;
                            k.c(audioManager12);
                            ((i) qVar).c(Boolean.valueOf(audioManager12.isStreamMute(intValue9)));
                            return;
                        }
                    case 1084758859:
                        if (!str.equals("getProperty")) {
                            break;
                        } else {
                            e eVar30 = f439b;
                            k.c(eVar30);
                            String str4 = (String) list.get(0);
                            AudioManager audioManager13 = eVar30.f450f;
                            k.c(audioManager13);
                            String property = audioManager13.getProperty(str4);
                            k.e(property, "getProperty(...)");
                            ((i) qVar).c(property);
                            return;
                        }
                    case 1163405254:
                        if (!str.equals("getAllowedCapturePolicy")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 29) {
                                throw new b(29);
                            }
                            e eVar31 = f439b;
                            k.c(eVar31);
                            AudioManager audioManager14 = eVar31.f450f;
                            k.c(audioManager14);
                            allowedCapturePolicy = audioManager14.getAllowedCapturePolicy();
                            ((i) qVar).c(Integer.valueOf(allowedCapturePolicy));
                            return;
                        }
                    case 1187450940:
                        if (!str.equals("setStreamVolume")) {
                            break;
                        } else {
                            e eVar32 = f439b;
                            k.c(eVar32);
                            Object obj21 = list.get(0);
                            k.d(obj21, "null cannot be cast to non-null type kotlin.Int");
                            int intValue10 = ((Integer) obj21).intValue();
                            Object obj22 = list.get(1);
                            k.d(obj22, "null cannot be cast to non-null type kotlin.Int");
                            int intValue11 = ((Integer) obj22).intValue();
                            Object obj23 = list.get(2);
                            k.d(obj23, "null cannot be cast to non-null type kotlin.Int");
                            int intValue12 = ((Integer) obj23).intValue();
                            AudioManager audioManager15 = eVar32.f450f;
                            k.c(audioManager15);
                            audioManager15.setStreamVolume(intValue10, intValue11, intValue12);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1241312831:
                        if (!str.equals("clearCommunicationDevice")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 31) {
                                throw new b(31);
                            }
                            e eVar33 = f439b;
                            k.c(eVar33);
                            AudioManager audioManager16 = eVar33.f450f;
                            k.c(audioManager16);
                            audioManager16.clearCommunicationDevice();
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1258134830:
                        if (!str.equals("adjustSuggestedStreamVolume")) {
                            break;
                        } else {
                            e eVar34 = f439b;
                            k.c(eVar34);
                            Object obj24 = list.get(0);
                            k.d(obj24, "null cannot be cast to non-null type kotlin.Int");
                            int intValue13 = ((Integer) obj24).intValue();
                            Object obj25 = list.get(1);
                            k.d(obj25, "null cannot be cast to non-null type kotlin.Int");
                            int intValue14 = ((Integer) obj25).intValue();
                            Object obj26 = list.get(2);
                            k.d(obj26, "null cannot be cast to non-null type kotlin.Int");
                            int intValue15 = ((Integer) obj26).intValue();
                            AudioManager audioManager17 = eVar34.f450f;
                            k.c(audioManager17);
                            audioManager17.adjustSuggestedStreamVolume(intValue13, intValue14, intValue15);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1357290231:
                        if (!str.equals("abandonAudioFocus")) {
                            break;
                        } else {
                            e eVar35 = f439b;
                            k.c(eVar35);
                            ((i) qVar).c(Boolean.valueOf(eVar35.a()));
                            return;
                        }
                    case 1378317714:
                        if (!str.equals("unloadSoundEffects")) {
                            break;
                        } else {
                            e eVar36 = f439b;
                            k.c(eVar36);
                            AudioManager audioManager18 = eVar36.f450f;
                            k.c(audioManager18);
                            audioManager18.unloadSoundEffects();
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1397925922:
                        if (!str.equals("setRingerMode")) {
                            break;
                        } else {
                            e eVar37 = f439b;
                            k.c(eVar37);
                            Object obj27 = list.get(0);
                            k.d(obj27, "null cannot be cast to non-null type kotlin.Int");
                            int intValue16 = ((Integer) obj27).intValue();
                            AudioManager audioManager19 = eVar37.f450f;
                            k.c(audioManager19);
                            audioManager19.setRingerMode(intValue16);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1504508844:
                        if (!str.equals("playSoundEffect")) {
                            break;
                        } else {
                            e eVar38 = f439b;
                            k.c(eVar38);
                            Object obj28 = list.get(0);
                            k.d(obj28, "null cannot be cast to non-null type kotlin.Int");
                            int intValue17 = ((Integer) obj28).intValue();
                            Double d4 = (Double) list.get(1);
                            if (d4 != null) {
                                AudioManager audioManager20 = eVar38.f450f;
                                k.c(audioManager20);
                                audioManager20.playSoundEffect(intValue17, (float) d4.doubleValue());
                            } else {
                                AudioManager audioManager21 = eVar38.f450f;
                                k.c(audioManager21);
                                audioManager21.playSoundEffect(intValue17);
                            }
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1570996442:
                        if (!str.equals("getAvailableCommunicationDevices")) {
                            break;
                        } else {
                            if (Build.VERSION.SDK_INT < 31) {
                                throw new b(31);
                            }
                            e eVar39 = f439b;
                            k.c(eVar39);
                            ((i) qVar).c(eVar39.d());
                            return;
                        }
                    case 1984784677:
                        if (!str.equals("setMode")) {
                            break;
                        } else {
                            e eVar40 = f439b;
                            k.c(eVar40);
                            Object obj29 = list.get(0);
                            k.d(obj29, "null cannot be cast to non-null type kotlin.Int");
                            int intValue18 = ((Integer) obj29).intValue();
                            AudioManager audioManager22 = eVar40.f450f;
                            k.c(audioManager22);
                            audioManager22.setMode(intValue18);
                            ((i) qVar).c(null);
                            return;
                        }
                    case 1986792688:
                        if (!str.equals("isVolumeFixed")) {
                            break;
                        } else {
                            e eVar41 = f439b;
                            k.c(eVar41);
                            AudioManager audioManager23 = eVar41.f450f;
                            k.c(audioManager23);
                            ((i) qVar).c(Boolean.valueOf(audioManager23.isVolumeFixed()));
                            return;
                        }
                    case 2093966320:
                        if (!str.equals("generateAudioSessionId")) {
                            break;
                        } else {
                            e eVar42 = f439b;
                            k.c(eVar42);
                            AudioManager audioManager24 = eVar42.f450f;
                            k.c(audioManager24);
                            ((i) qVar).c(Integer.valueOf(audioManager24.generateAudioSessionId()));
                            return;
                        }
                }
            }
            ((i) qVar).b();
        } catch (Exception e9) {
            e9.printStackTrace();
            ((i) qVar).a(null, "Error: " + e9, null);
        }
    }
}
