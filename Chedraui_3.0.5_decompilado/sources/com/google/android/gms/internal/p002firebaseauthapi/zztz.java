package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.drew.metadata.exif.makernotes.NikonType2MakernoteDirectory;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public abstract class zztz extends zzb implements zzua {
    public zztz() {
        super("com.google.firebase.auth.api.internal.IFirebaseAuthService");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0003. Please report as an issue. */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzb
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zztx zztxVar = null;
        switch (i) {
            case 101:
                zzme zzmeVar = (zzme) zzc.zza(parcel, zzme.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface;
                    } else {
                        zztxVar = new zztv(readStrongBinder);
                    }
                }
                zzk(zzmeVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 102:
                zznc zzncVar = (zznc) zzc.zza(parcel, zznc.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface2 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface2;
                    } else {
                        zztxVar = new zztv(readStrongBinder2);
                    }
                }
                zzw(zzncVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 103:
                zzna zznaVar = (zzna) zzc.zza(parcel, zzna.CREATOR);
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface3 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface3;
                    } else {
                        zztxVar = new zztv(readStrongBinder3);
                    }
                }
                zzv(zznaVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 104:
                zznu zznuVar = (zznu) zzc.zza(parcel, zznu.CREATOR);
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface4 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface4;
                    } else {
                        zztxVar = new zztv(readStrongBinder4);
                    }
                }
                zzF(zznuVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 105:
                zzlo zzloVar = (zzlo) zzc.zza(parcel, zzlo.CREATOR);
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface5 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface5;
                    } else {
                        zztxVar = new zztv(readStrongBinder5);
                    }
                }
                zzc(zzloVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 106:
                zzlq zzlqVar = (zzlq) zzc.zza(parcel, zzlq.CREATOR);
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface6 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface6;
                    } else {
                        zztxVar = new zztv(readStrongBinder6);
                    }
                }
                zzd(zzlqVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 107:
                zzlw zzlwVar = (zzlw) zzc.zza(parcel, zzlw.CREATOR);
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface7 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface7;
                    } else {
                        zztxVar = new zztv(readStrongBinder7);
                    }
                }
                zzg(zzlwVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 108:
                zzne zzneVar = (zzne) zzc.zza(parcel, zzne.CREATOR);
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface8 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface8;
                    } else {
                        zztxVar = new zztv(readStrongBinder8);
                    }
                }
                zzx(zzneVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 109:
                zzmg zzmgVar = (zzmg) zzc.zza(parcel, zzmg.CREATOR);
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface9 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface9;
                    } else {
                        zztxVar = new zztv(readStrongBinder9);
                    }
                }
                zzl(zzmgVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 110:
            case 118:
            case 125:
            default:
                return false;
            case 111:
                zzmi zzmiVar = (zzmi) zzc.zza(parcel, zzmi.CREATOR);
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface10 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface10;
                    } else {
                        zztxVar = new zztv(readStrongBinder10);
                    }
                }
                zzm(zzmiVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 112:
                zzmk zzmkVar = (zzmk) zzc.zza(parcel, zzmk.CREATOR);
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface11 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface11;
                    } else {
                        zztxVar = new zztv(readStrongBinder11);
                    }
                }
                zzn(zzmkVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 113:
                zznq zznqVar = (zznq) zzc.zza(parcel, zznq.CREATOR);
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface12 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface12;
                    } else {
                        zztxVar = new zztv(readStrongBinder12);
                    }
                }
                zzD(zznqVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 114:
                zzns zznsVar = (zzns) zzc.zza(parcel, zzns.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface13 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface13;
                    } else {
                        zztxVar = new zztv(readStrongBinder13);
                    }
                }
                zzE(zznsVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 115:
                zzmo zzmoVar = (zzmo) zzc.zza(parcel, zzmo.CREATOR);
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface14 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface14;
                    } else {
                        zztxVar = new zztv(readStrongBinder14);
                    }
                }
                zzp(zzmoVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 116:
                zzmy zzmyVar = (zzmy) zzc.zza(parcel, zzmy.CREATOR);
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface15 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface15;
                    } else {
                        zztxVar = new zztv(readStrongBinder15);
                    }
                }
                zzu(zzmyVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 117:
                zzly zzlyVar = (zzly) zzc.zza(parcel, zzly.CREATOR);
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface16 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface16;
                    } else {
                        zztxVar = new zztv(readStrongBinder16);
                    }
                }
                zzh(zzlyVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 119:
                zzls zzlsVar = (zzls) zzc.zza(parcel, zzls.CREATOR);
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface17 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface17;
                    } else {
                        zztxVar = new zztv(readStrongBinder17);
                    }
                }
                zze(zzlsVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 120:
                zzlm zzlmVar = (zzlm) zzc.zza(parcel, zzlm.CREATOR);
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface18 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface18;
                    } else {
                        zztxVar = new zztv(readStrongBinder18);
                    }
                }
                zzb(zzlmVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 121:
                zzlu zzluVar = (zzlu) zzc.zza(parcel, zzlu.CREATOR);
                IBinder readStrongBinder19 = parcel.readStrongBinder();
                if (readStrongBinder19 != null) {
                    IInterface queryLocalInterface19 = readStrongBinder19.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface19 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface19;
                    } else {
                        zztxVar = new zztv(readStrongBinder19);
                    }
                }
                zzf(zzluVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 122:
                zzmu zzmuVar = (zzmu) zzc.zza(parcel, zzmu.CREATOR);
                IBinder readStrongBinder20 = parcel.readStrongBinder();
                if (readStrongBinder20 != null) {
                    IInterface queryLocalInterface20 = readStrongBinder20.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface20 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface20;
                    } else {
                        zztxVar = new zztv(readStrongBinder20);
                    }
                }
                zzs(zzmuVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 123:
                zzni zzniVar = (zzni) zzc.zza(parcel, zzni.CREATOR);
                IBinder readStrongBinder21 = parcel.readStrongBinder();
                if (readStrongBinder21 != null) {
                    IInterface queryLocalInterface21 = readStrongBinder21.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface21 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface21;
                    } else {
                        zztxVar = new zztv(readStrongBinder21);
                    }
                }
                zzz(zzniVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 124:
                zzmm zzmmVar = (zzmm) zzc.zza(parcel, zzmm.CREATOR);
                IBinder readStrongBinder22 = parcel.readStrongBinder();
                if (readStrongBinder22 != null) {
                    IInterface queryLocalInterface22 = readStrongBinder22.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface22 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface22;
                    } else {
                        zztxVar = new zztv(readStrongBinder22);
                    }
                }
                zzo(zzmmVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 126:
                zzmq zzmqVar = (zzmq) zzc.zza(parcel, zzmq.CREATOR);
                IBinder readStrongBinder23 = parcel.readStrongBinder();
                if (readStrongBinder23 != null) {
                    IInterface queryLocalInterface23 = readStrongBinder23.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface23 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface23;
                    } else {
                        zztxVar = new zztv(readStrongBinder23);
                    }
                }
                zzq(zzmqVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 127:
                zzmw zzmwVar = (zzmw) zzc.zza(parcel, zzmw.CREATOR);
                IBinder readStrongBinder24 = parcel.readStrongBinder();
                if (readStrongBinder24 != null) {
                    IInterface queryLocalInterface24 = readStrongBinder24.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface24 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface24;
                    } else {
                        zztxVar = new zztv(readStrongBinder24);
                    }
                }
                zzt(zzmwVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 128:
                zzms zzmsVar = (zzms) zzc.zza(parcel, zzms.CREATOR);
                IBinder readStrongBinder25 = parcel.readStrongBinder();
                if (readStrongBinder25 != null) {
                    IInterface queryLocalInterface25 = readStrongBinder25.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface25 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface25;
                    } else {
                        zztxVar = new zztv(readStrongBinder25);
                    }
                }
                zzr(zzmsVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 129:
                zzng zzngVar = (zzng) zzc.zza(parcel, zzng.CREATOR);
                IBinder readStrongBinder26 = parcel.readStrongBinder();
                if (readStrongBinder26 != null) {
                    IInterface queryLocalInterface26 = readStrongBinder26.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface26 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface26;
                    } else {
                        zztxVar = new zztv(readStrongBinder26);
                    }
                }
                zzy(zzngVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case NikonType2MakernoteDirectory.TAG_ADAPTER /* 130 */:
                zznk zznkVar = (zznk) zzc.zza(parcel, zznk.CREATOR);
                IBinder readStrongBinder27 = parcel.readStrongBinder();
                if (readStrongBinder27 != null) {
                    IInterface queryLocalInterface27 = readStrongBinder27.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface27 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface27;
                    } else {
                        zztxVar = new zztv(readStrongBinder27);
                    }
                }
                zzA(zznkVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case 131:
                zzno zznoVar = (zzno) zzc.zza(parcel, zzno.CREATOR);
                IBinder readStrongBinder28 = parcel.readStrongBinder();
                if (readStrongBinder28 != null) {
                    IInterface queryLocalInterface28 = readStrongBinder28.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface28 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface28;
                    } else {
                        zztxVar = new zztv(readStrongBinder28);
                    }
                }
                zzC(zznoVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case NikonType2MakernoteDirectory.TAG_LENS /* 132 */:
                zzma zzmaVar = (zzma) zzc.zza(parcel, zzma.CREATOR);
                IBinder readStrongBinder29 = parcel.readStrongBinder();
                if (readStrongBinder29 != null) {
                    IInterface queryLocalInterface29 = readStrongBinder29.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface29 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface29;
                    } else {
                        zztxVar = new zztv(readStrongBinder29);
                    }
                }
                zzi(zzmaVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case NikonType2MakernoteDirectory.TAG_MANUAL_FOCUS_DISTANCE /* 133 */:
                zznm zznmVar = (zznm) zzc.zza(parcel, zznm.CREATOR);
                IBinder readStrongBinder30 = parcel.readStrongBinder();
                if (readStrongBinder30 != null) {
                    IInterface queryLocalInterface30 = readStrongBinder30.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface30 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface30;
                    } else {
                        zztxVar = new zztv(readStrongBinder30);
                    }
                }
                zzB(zznmVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case NikonType2MakernoteDirectory.TAG_DIGITAL_ZOOM /* 134 */:
                zzmc zzmcVar = (zzmc) zzc.zza(parcel, zzmc.CREATOR);
                IBinder readStrongBinder31 = parcel.readStrongBinder();
                if (readStrongBinder31 != null) {
                    IInterface queryLocalInterface31 = readStrongBinder31.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface31 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface31;
                    } else {
                        zztxVar = new zztv(readStrongBinder31);
                    }
                }
                zzj(zzmcVar, zztxVar);
                parcel2.writeNoException();
                return true;
            case NikonType2MakernoteDirectory.TAG_FLASH_USED /* 135 */:
                zznw zznwVar = (zznw) zzc.zza(parcel, zznw.CREATOR);
                IBinder readStrongBinder32 = parcel.readStrongBinder();
                if (readStrongBinder32 != null) {
                    IInterface queryLocalInterface32 = readStrongBinder32.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (queryLocalInterface32 instanceof zztx) {
                        zztxVar = (zztx) queryLocalInterface32;
                    } else {
                        zztxVar = new zztv(readStrongBinder32);
                    }
                }
                zzG(zznwVar, zztxVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
